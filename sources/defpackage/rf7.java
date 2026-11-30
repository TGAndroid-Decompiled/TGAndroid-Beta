package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class rf7 implements Runnable {
    public final byte a;
    public final uh7 b;

    public rf7(uh7 uh7Var, byte b) {
        this.a = b;
        this.b = uh7Var;
    }

    private final void a() {
        uh7 uh7Var;
        int i = 0;
        while (true) {
            uh7Var = this.b;
            if (i >= 2) {
                break;
            }
            uh7Var.getUserConfig().w(i, 0, 0, 0L, 0L, 0L, 0L);
            uh7Var.getUserConfig().y(i, 0);
            i++;
        }
        wec userConfig = uh7Var.getUserConfig();
        userConfig.j().edit().remove("filtersLoaded").apply();
        userConfig.Q = false;
        wec userConfig2 = uh7Var.getUserConfig();
        SharedPreferences.Editor edit = userConfig2.j().edit();
        for (String str : userConfig2.j().getAll().keySet()) {
            if (str.startsWith("2pinnedDialogsLoaded")) {
                edit.remove(str);
            }
        }
        edit.apply();
        uh7Var.getNotificationCenter().k(lq7.O4, new Object[0]);
        uh7Var.getMediaDataController().H0(false, true, null);
        uh7Var.getNotificationCenter().k(lq7.w5, new Object[0]);
        uh7Var.getMessagesController().O1().p();
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf7.b():void");
    }

    private final void c() {
        uh7 uh7Var = this.b;
        try {
            uh7Var.b.executeFast("DELETE FROM story_pushes").stepThis().dispose();
        } catch (Exception e) {
            uh7Var.p(e, true);
        }
    }

    private final void d() {
        uh7 uh7Var = this.b;
        try {
            uh7Var.b.executeFast("DELETE FROM unread_push_messages WHERE is_reaction = 2").stepThis().dispose();
        } catch (Exception e) {
            uh7Var.p(e, true);
        }
    }

    private final void e() {
        uh7 uh7Var = this.b;
        uh7Var.q(true);
        uh7Var.t();
        uh7Var.W0(1);
        hl.d3(new rf7(uh7Var, (byte) 22));
    }

    private final void f() {
        Throwable th;
        SQLiteCursor queryFinalized;
        boolean z;
        uh7 uh7Var = this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                queryFinalized = uh7Var.b.queryFinalized("SELECT * FROM contacts WHERE 1", new Object[0]);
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
                uh7Var.m0(arrayList3, arrayList2, false);
            }
        } catch (Exception e2) {
            e = e2;
            sQLiteCursor = queryFinalized;
            arrayList.clear();
            arrayList2.clear();
            uh7Var.p(e, true);
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            wv2 contactsController = uh7Var.getContactsController();
            contactsController.getClass();
            hl.d3(new lv2((byte) 0, 1, arrayList, contactsController, arrayList2));
        } catch (Throwable th3) {
            th = th3;
            sQLiteCursor = queryFinalized;
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
        wv2 contactsController2 = uh7Var.getContactsController();
        contactsController2.getClass();
        hl.d3(new lv2((byte) 0, 1, arrayList, contactsController2, arrayList2));
    }

    private final void g() {
        uh7 uh7Var = this.b;
        ArrayList arrayList = uh7Var.getMessagesController().G0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ke7) arrayList.get(i)).d = ((ke7) arrayList.get(i)).e;
        }
        uh7Var.L = uh7Var.N;
        uh7Var.M = uh7Var.O;
        lq7 notificationCenter = uh7Var.getNotificationCenter();
        int i2 = ef7.s5;
        notificationCenter.k(2, 256);
    }

    private final void h() {
        uh7 uh7Var = this.b;
        if (uh7Var.X == null && !uh7Var.a0) {
            uh7Var.Y = 0;
            uh7Var.F1(15000L);
        }
    }

    private final void i() {
        uh7 uh7Var = this.b;
        uh7Var.getNotificationCenter().k(lq7.w5, new Object[0]);
        uh7Var.getNotificationCenter().k(lq7.O4, new Object[0]);
        uh7Var.getMessagesController().F1().a();
    }

    private final void j() {
        uh7 uh7Var = this.b;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = uh7Var.b.queryFinalized("SELECT data FROM wallpapers2 WHERE 1 ORDER BY num ASC", new Object[0]);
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
                hl.d3(new se(arrayList, (byte) 7));
                sQLiteCursor.dispose();
            } catch (Exception e) {
                uh7Var.p(e, true);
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
        this.b.getNotificationCenter().k(lq7.w5, new Object[0]);
    }

    private final void m() {
        uh7 uh7Var = this.b;
        ArrayList arrayList = uh7Var.getMessagesController().G0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ke7) arrayList.get(i)).d = ((ke7) arrayList.get(i)).e;
        }
        uh7Var.L = uh7Var.N;
        uh7Var.M = uh7Var.O;
        lq7 notificationCenter = uh7Var.getNotificationCenter();
        int i2 = ef7.s5;
        notificationCenter.k(2, 256);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rf7.run():void");
    }
}
