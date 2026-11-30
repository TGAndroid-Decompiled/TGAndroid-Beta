package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class pe7 implements Runnable {
    public final byte a;
    public final rg7 b;

    public pe7(rg7 rg7Var, byte b) {
        this.a = b;
        this.b = rg7Var;
    }

    private final void a() {
        rg7 rg7Var;
        int i = 0;
        while (true) {
            rg7Var = this.b;
            if (i >= 2) {
                break;
            }
            rg7Var.getUserConfig().w(i, 0, 0, 0L, 0L, 0L, 0L);
            rg7Var.getUserConfig().y(i, 0);
            i++;
        }
        pdc userConfig = rg7Var.getUserConfig();
        userConfig.j().edit().remove("filtersLoaded").apply();
        userConfig.Q = false;
        pdc userConfig2 = rg7Var.getUserConfig();
        SharedPreferences.Editor edit = userConfig2.j().edit();
        for (String str : userConfig2.j().getAll().keySet()) {
            if (str.startsWith("2pinnedDialogsLoaded")) {
                edit.remove(str);
            }
        }
        edit.apply();
        rg7Var.getNotificationCenter().k(ep7.O4, new Object[0]);
        rg7Var.getMediaDataController().H0(false, true, null);
        rg7Var.getNotificationCenter().k(ep7.w5, new Object[0]);
        rg7Var.getMessagesController().O1().p();
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pe7.b():void");
    }

    private final void c() {
        rg7 rg7Var = this.b;
        try {
            rg7Var.b.executeFast("DELETE FROM story_pushes").stepThis().dispose();
        } catch (Exception e) {
            rg7Var.p(e, true);
        }
    }

    private final void d() {
        rg7 rg7Var = this.b;
        try {
            rg7Var.b.executeFast("DELETE FROM unread_push_messages WHERE is_reaction = 2").stepThis().dispose();
        } catch (Exception e) {
            rg7Var.p(e, true);
        }
    }

    private final void e() {
        rg7 rg7Var = this.b;
        rg7Var.q(true);
        rg7Var.t();
        rg7Var.W0(1);
        gl.d3(new pe7(rg7Var, (byte) 22));
    }

    private final void f() {
        Throwable th;
        SQLiteCursor queryFinalized;
        boolean z;
        rg7 rg7Var = this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                queryFinalized = rg7Var.b.queryFinalized("SELECT * FROM contacts WHERE 1", new Object[0]);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            ArrayList arrayList3 = new ArrayList();
            while (queryFinalized.next()) {
                TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                tL_contact.user_id = queryFinalized.intValue(0);
                if (queryFinalized.intValue(1) == 1) {
                    z = true;
                } else {
                    z = false;
                }
                tL_contact.mutual = z;
                arrayList.add(tL_contact);
                arrayList3.add(Long.valueOf(tL_contact.user_id));
            }
            queryFinalized.dispose();
            if (!arrayList3.isEmpty()) {
                rg7Var.m0(arrayList3, arrayList2, false);
            }
        } catch (Exception e2) {
            e = e2;
            sQLiteCursor = queryFinalized;
            arrayList.clear();
            arrayList2.clear();
            rg7Var.p(e, true);
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            uv2 contactsController = rg7Var.getContactsController();
            contactsController.getClass();
            gl.d3(new jv2((byte) 0, 1, arrayList, contactsController, arrayList2));
        } catch (Throwable th3) {
            th = th3;
            sQLiteCursor = queryFinalized;
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
        uv2 contactsController2 = rg7Var.getContactsController();
        contactsController2.getClass();
        gl.d3(new jv2((byte) 0, 1, arrayList, contactsController2, arrayList2));
    }

    private final void g() {
        rg7 rg7Var = this.b;
        ArrayList arrayList = rg7Var.getMessagesController().G0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((id7) arrayList.get(i)).d = ((id7) arrayList.get(i)).e;
        }
        rg7Var.L = rg7Var.N;
        rg7Var.M = rg7Var.O;
        ep7 notificationCenter = rg7Var.getNotificationCenter();
        int i2 = ce7.s5;
        notificationCenter.k(2, 256);
    }

    private final void h() {
        rg7 rg7Var = this.b;
        if (rg7Var.X == null && !rg7Var.a0) {
            rg7Var.Y = 0;
            rg7Var.F1(15000L);
        }
    }

    private final void i() {
        rg7 rg7Var = this.b;
        rg7Var.getNotificationCenter().k(ep7.w5, new Object[0]);
        rg7Var.getNotificationCenter().k(ep7.O4, new Object[0]);
        rg7Var.getMessagesController().F1().a();
    }

    private final void j() {
        rg7 rg7Var = this.b;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = rg7Var.b.queryFinalized("SELECT data FROM wallpapers2 WHERE 1 ORDER BY num ASC", new Object[0]);
                ArrayList arrayList = new ArrayList();
                while (sQLiteCursor.next()) {
                    NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                    if (byteBufferValue != null) {
                        TLRPC.WallPaper TLdeserialize = TLRPC.WallPaper.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                        if (TLdeserialize != null) {
                            arrayList.add(TLdeserialize);
                        }
                    }
                }
                gl.d3(new re(arrayList, (byte) 7));
                sQLiteCursor.dispose();
            } catch (Exception e) {
                rg7Var.p(e, true);
                if (sQLiteCursor != null) {
                    sQLiteCursor.dispose();
                }
            }
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void k() {
        this.b.C0();
    }

    private final void l() {
        this.b.getNotificationCenter().k(ep7.w5, new Object[0]);
    }

    private final void m() {
        rg7 rg7Var = this.b;
        ArrayList arrayList = rg7Var.getMessagesController().G0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((id7) arrayList.get(i)).d = ((id7) arrayList.get(i)).e;
        }
        rg7Var.L = rg7Var.N;
        rg7Var.M = rg7Var.O;
        ep7 notificationCenter = rg7Var.getNotificationCenter();
        int i2 = ce7.s5;
        notificationCenter.k(2, 256);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pe7.run():void");
    }
}
