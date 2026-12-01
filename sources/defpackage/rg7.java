package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class rg7 implements Runnable {
    public final byte a;
    public final vi7 b;

    public rg7(vi7 vi7Var, byte b) {
        this.a = b;
        this.b = vi7Var;
    }

    private final void a() {
        vi7 vi7Var;
        int i = 0;
        while (true) {
            vi7Var = this.b;
            if (i >= 2) {
                break;
            }
            vi7Var.getUserConfig().w(i, 0, 0, 0L, 0L, 0L, 0L);
            vi7Var.getUserConfig().y(i, 0);
            i++;
        }
        dgc userConfig = vi7Var.getUserConfig();
        userConfig.j().edit().remove("filtersLoaded").apply();
        userConfig.Q = false;
        dgc userConfig2 = vi7Var.getUserConfig();
        SharedPreferences.Editor edit = userConfig2.j().edit();
        for (String str : userConfig2.j().getAll().keySet()) {
            if (str.startsWith("2pinnedDialogsLoaded")) {
                edit.remove(str);
            }
        }
        edit.apply();
        vi7Var.getNotificationCenter().k(or7.O4, new Object[0]);
        vi7Var.getMediaDataController().H0(false, true, null);
        vi7Var.getNotificationCenter().k(or7.w5, new Object[0]);
        vi7Var.getMessagesController().O1().p();
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rg7.b():void");
    }

    private final void c() {
        vi7 vi7Var = this.b;
        try {
            vi7Var.b.executeFast("DELETE FROM story_pushes").stepThis().dispose();
        } catch (Exception e) {
            vi7Var.p(e, true);
        }
    }

    private final void d() {
        vi7 vi7Var = this.b;
        try {
            vi7Var.b.executeFast("DELETE FROM unread_push_messages WHERE is_reaction = 2").stepThis().dispose();
        } catch (Exception e) {
            vi7Var.p(e, true);
        }
    }

    private final void e() {
        vi7 vi7Var = this.b;
        vi7Var.q(true);
        vi7Var.t();
        vi7Var.W0(1);
        gl.d3(new rg7(vi7Var, (byte) 23));
    }

    private final void f() {
        Throwable th;
        SQLiteCursor queryFinalized;
        boolean z;
        vi7 vi7Var = this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                queryFinalized = vi7Var.b.queryFinalized("SELECT * FROM contacts WHERE 1", new Object[0]);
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
                vi7Var.m0(arrayList3, arrayList2, false);
            }
        } catch (Exception e2) {
            e = e2;
            sQLiteCursor = queryFinalized;
            arrayList.clear();
            arrayList2.clear();
            vi7Var.p(e, true);
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            pw2 contactsController = vi7Var.getContactsController();
            contactsController.getClass();
            gl.d3(new ew2(contactsController, arrayList2, 1, arrayList, (byte) 0));
        } catch (Throwable th3) {
            th = th3;
            sQLiteCursor = queryFinalized;
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
        pw2 contactsController2 = vi7Var.getContactsController();
        contactsController2.getClass();
        gl.d3(new ew2(contactsController2, arrayList2, 1, arrayList, (byte) 0));
    }

    private final void g() {
        vi7 vi7Var = this.b;
        if (vi7Var.X == null && !vi7Var.a0) {
            vi7Var.Y = 0;
            vi7Var.F1(15000L);
        }
    }

    private final void h() {
        vi7 vi7Var = this.b;
        ArrayList arrayList = vi7Var.getMessagesController().G0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((lf7) arrayList.get(i)).d = ((lf7) arrayList.get(i)).e;
        }
        vi7Var.L = vi7Var.N;
        vi7Var.M = vi7Var.O;
        or7 notificationCenter = vi7Var.getNotificationCenter();
        int i2 = fg7.s5;
        notificationCenter.k(2, 256);
    }

    private final void i() {
        vi7 vi7Var = this.b;
        vi7Var.getNotificationCenter().k(or7.w5, new Object[0]);
        vi7Var.getNotificationCenter().k(or7.O4, new Object[0]);
        vi7Var.getMessagesController().F1().a();
    }

    private final void j() {
        vi7 vi7Var = this.b;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = vi7Var.b.queryFinalized("SELECT data FROM wallpapers2 WHERE 1 ORDER BY num ASC", new Object[0]);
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
                vi7Var.p(e, true);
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
        this.b.getNotificationCenter().k(or7.w5, new Object[0]);
    }

    private final void m() {
        vi7 vi7Var = this.b;
        ArrayList arrayList = vi7Var.getMessagesController().G0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((lf7) arrayList.get(i)).d = ((lf7) arrayList.get(i)).e;
        }
        vi7Var.L = vi7Var.N;
        vi7Var.M = vi7Var.O;
        or7 notificationCenter = vi7Var.getNotificationCenter();
        int i2 = fg7.s5;
        notificationCenter.k(2, 256);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rg7.run():void");
    }
}
