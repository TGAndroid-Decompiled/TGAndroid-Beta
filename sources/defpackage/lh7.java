package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
public final class lh7 implements Runnable {
    public final byte a;
    public final pj7 b;

    public lh7(pj7 pj7Var, byte b) {
        this.a = b;
        this.b = pj7Var;
    }

    private final void a() {
        pj7 pj7Var;
        int i = 0;
        while (true) {
            pj7Var = this.b;
            if (i >= 2) {
                break;
            }
            pj7Var.getUserConfig().w(i, 0, 0, 0L, 0L, 0L, 0L);
            pj7Var.getUserConfig().y(i, 0);
            i++;
        }
        ygc userConfig = pj7Var.getUserConfig();
        userConfig.j().edit().remove("filtersLoaded").apply();
        userConfig.Q = false;
        ygc userConfig2 = pj7Var.getUserConfig();
        SharedPreferences.Editor edit = userConfig2.j().edit();
        for (String str : userConfig2.j().getAll().keySet()) {
            if (str.startsWith("2pinnedDialogsLoaded")) {
                edit.remove(str);
            }
        }
        edit.apply();
        pj7Var.getNotificationCenter().k(es7.O4, new Object[0]);
        pj7Var.getMediaDataController().H0(false, true, null);
        pj7Var.getNotificationCenter().k(es7.w5, new Object[0]);
        pj7Var.getMessagesController().O1().p();
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lh7.b():void");
    }

    private final void c() {
        pj7 pj7Var = this.b;
        try {
            pj7Var.b.executeFast("DELETE FROM story_pushes").stepThis().dispose();
        } catch (Exception e) {
            pj7Var.p(e, true);
        }
    }

    private final void d() {
        pj7 pj7Var = this.b;
        try {
            pj7Var.b.executeFast("DELETE FROM unread_push_messages WHERE is_reaction = 2").stepThis().dispose();
        } catch (Exception e) {
            pj7Var.p(e, true);
        }
    }

    private final void e() {
        pj7 pj7Var = this.b;
        pj7Var.q(true);
        pj7Var.t();
        pj7Var.W0(1);
        ol.d3(new lh7(pj7Var, (byte) 23));
    }

    private final void f() {
        Throwable th;
        SQLiteCursor queryFinalized;
        boolean z;
        pj7 pj7Var = this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                queryFinalized = pj7Var.b.queryFinalized("SELECT * FROM contacts WHERE 1", new Object[0]);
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
                pj7Var.m0(arrayList3, arrayList2, false);
            }
        } catch (Exception e2) {
            e = e2;
            sQLiteCursor = queryFinalized;
            arrayList.clear();
            arrayList2.clear();
            pj7Var.p(e, true);
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            ix2 contactsController = pj7Var.getContactsController();
            contactsController.getClass();
            ol.d3(new xw2(contactsController, arrayList2, 1, arrayList, (byte) 0));
        } catch (Throwable th3) {
            th = th3;
            sQLiteCursor = queryFinalized;
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
        ix2 contactsController2 = pj7Var.getContactsController();
        contactsController2.getClass();
        ol.d3(new xw2(contactsController2, arrayList2, 1, arrayList, (byte) 0));
    }

    private final void g() {
        pj7 pj7Var = this.b;
        if (pj7Var.X == null && !pj7Var.a0) {
            pj7Var.Y = 0;
            pj7Var.F1(15000L);
        }
    }

    private final void h() {
        pj7 pj7Var = this.b;
        ArrayList arrayList = pj7Var.getMessagesController().G0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((fg7) arrayList.get(i)).d = ((fg7) arrayList.get(i)).e;
        }
        pj7Var.L = pj7Var.N;
        pj7Var.M = pj7Var.O;
        es7 notificationCenter = pj7Var.getNotificationCenter();
        int i2 = zg7.s5;
        notificationCenter.k(2, 256);
    }

    private final void i() {
        pj7 pj7Var = this.b;
        pj7Var.getNotificationCenter().k(es7.w5, new Object[0]);
        pj7Var.getNotificationCenter().k(es7.O4, new Object[0]);
        pj7Var.getMessagesController().F1().a();
    }

    private final void j() {
        pj7 pj7Var = this.b;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = pj7Var.b.queryFinalized("SELECT data FROM wallpapers2 WHERE 1 ORDER BY num ASC", new Object[0]);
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
                ol.d3(new ze(arrayList, (byte) 7));
                sQLiteCursor.dispose();
            } catch (Exception e) {
                pj7Var.p(e, true);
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
        this.b.getNotificationCenter().k(es7.w5, new Object[0]);
    }

    private final void m() {
        pj7 pj7Var = this.b;
        ArrayList arrayList = pj7Var.getMessagesController().G0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((fg7) arrayList.get(i)).d = ((fg7) arrayList.get(i)).e;
        }
        pj7Var.L = pj7Var.N;
        pj7Var.M = pj7Var.O;
        es7 notificationCenter = pj7Var.getNotificationCenter();
        int i2 = zg7.s5;
        notificationCenter.k(2, 256);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lh7.run():void");
    }
}
