package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class lf7 implements Runnable {
    public final byte a;
    public final nh7 b;

    public lf7(nh7 nh7Var, byte b) {
        this.a = b;
        this.b = nh7Var;
    }

    private final void a() {
        nh7 nh7Var;
        int i = 0;
        while (true) {
            nh7Var = this.b;
            if (i >= 2) {
                break;
            }
            nh7Var.getUserConfig().w(i, 0, 0, 0L, 0L, 0L, 0L);
            nh7Var.getUserConfig().y(i, 0);
            i++;
        }
        aec userConfig = nh7Var.getUserConfig();
        userConfig.j().edit().remove("filtersLoaded").apply();
        userConfig.Q = false;
        aec userConfig2 = nh7Var.getUserConfig();
        SharedPreferences.Editor edit = userConfig2.j().edit();
        for (String str : userConfig2.j().getAll().keySet()) {
            if (str.startsWith("2pinnedDialogsLoaded")) {
                edit.remove(str);
            }
        }
        edit.apply();
        nh7Var.getNotificationCenter().k(op7.O4, new Object[0]);
        nh7Var.getMediaDataController().H0(false, true, null);
        nh7Var.getNotificationCenter().k(op7.w5, new Object[0]);
        nh7Var.getMessagesController().P1().p();
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lf7.b():void");
    }

    private final void c() {
        nh7 nh7Var = this.b;
        try {
            nh7Var.b.executeFast("DELETE FROM story_pushes").stepThis().dispose();
        } catch (Exception e) {
            nh7Var.p(e, true);
        }
    }

    private final void d() {
        nh7 nh7Var = this.b;
        try {
            nh7Var.b.executeFast("DELETE FROM unread_push_messages WHERE is_reaction = 2").stepThis().dispose();
        } catch (Exception e) {
            nh7Var.p(e, true);
        }
    }

    private final void e() {
        nh7 nh7Var = this.b;
        nh7Var.q(true);
        nh7Var.t();
        nh7Var.W0(1);
        hm.c3(new lf7(nh7Var, (byte) 22));
    }

    private final void f() {
        Throwable th;
        SQLiteCursor queryFinalized;
        boolean z;
        nh7 nh7Var = this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                queryFinalized = nh7Var.b.queryFinalized("SELECT * FROM contacts WHERE 1", new Object[0]);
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
                nh7Var.m0(arrayList3, arrayList2, false);
            }
        } catch (Exception e2) {
            e = e2;
            sQLiteCursor = queryFinalized;
            arrayList.clear();
            arrayList2.clear();
            nh7Var.p(e, true);
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            rw2 contactsController = nh7Var.getContactsController();
            contactsController.getClass();
            hm.c3(new gw2(contactsController, arrayList2, 1, arrayList, (byte) 0));
        } catch (Throwable th3) {
            th = th3;
            sQLiteCursor = queryFinalized;
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
        rw2 contactsController2 = nh7Var.getContactsController();
        contactsController2.getClass();
        hm.c3(new gw2(contactsController2, arrayList2, 1, arrayList, (byte) 0));
    }

    private final void g() {
        nh7 nh7Var = this.b;
        ArrayList arrayList = nh7Var.getMessagesController().G0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ee7) arrayList.get(i)).d = ((ee7) arrayList.get(i)).e;
        }
        nh7Var.L = nh7Var.N;
        nh7Var.M = nh7Var.O;
        op7 notificationCenter = nh7Var.getNotificationCenter();
        int i2 = ye7.t5;
        notificationCenter.k(2, 256);
    }

    private final void h() {
        nh7 nh7Var = this.b;
        if (nh7Var.X == null && !nh7Var.a0) {
            nh7Var.Y = 0;
            nh7Var.F1(15000L);
        }
    }

    private final void i() {
        nh7 nh7Var = this.b;
        nh7Var.getNotificationCenter().k(op7.w5, new Object[0]);
        nh7Var.getNotificationCenter().k(op7.O4, new Object[0]);
        nh7Var.getMessagesController().G1().a();
    }

    private final void j() {
        nh7 nh7Var = this.b;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = nh7Var.b.queryFinalized("SELECT data FROM wallpapers2 WHERE 1 ORDER BY num ASC", new Object[0]);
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
                hm.c3(new tf(arrayList, (byte) 7));
                sQLiteCursor.dispose();
            } catch (Exception e) {
                nh7Var.p(e, true);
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
        this.b.getNotificationCenter().k(op7.w5, new Object[0]);
    }

    private final void m() {
        nh7 nh7Var = this.b;
        ArrayList arrayList = nh7Var.getMessagesController().G0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ee7) arrayList.get(i)).d = ((ee7) arrayList.get(i)).e;
        }
        nh7Var.L = nh7Var.N;
        nh7Var.M = nh7Var.O;
        op7 notificationCenter = nh7Var.getNotificationCenter();
        int i2 = ye7.t5;
        notificationCenter.k(2, 256);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lf7.run():void");
    }
}
