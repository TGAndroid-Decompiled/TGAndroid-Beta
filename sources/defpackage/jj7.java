package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.TLRPC;
public final class jj7 implements Runnable {
    public final byte a;
    public final ml7 b;

    public jj7(ml7 ml7Var, byte b) {
        this.a = b;
        this.b = ml7Var;
    }

    private final void a() {
        ml7 ml7Var;
        int i = 0;
        while (true) {
            ml7Var = this.b;
            if (i >= 2) {
                break;
            }
            ml7Var.getUserConfig().w(i, 0, 0, 0L, 0L, 0L, 0L);
            ml7Var.getUserConfig().y(i, 0);
            i++;
        }
        njc userConfig = ml7Var.getUserConfig();
        userConfig.j().edit().remove("filtersLoaded").apply();
        userConfig.Q = false;
        njc userConfig2 = ml7Var.getUserConfig();
        SharedPreferences.Editor edit = userConfig2.j().edit();
        for (String str : userConfig2.j().getAll().keySet()) {
            if (str.startsWith("2pinnedDialogsLoaded")) {
                edit.remove(str);
            }
        }
        edit.apply();
        ml7Var.getNotificationCenter().k(dv7.Q4, new Object[0]);
        ml7Var.getMediaDataController().H0(false, true, null);
        ml7Var.getNotificationCenter().k(dv7.y5, new Object[0]);
        ml7Var.getMessagesController().O1().p();
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj7.b():void");
    }

    private final void c() {
        ml7 ml7Var = this.b;
        try {
            ml7Var.b.executeFast("DELETE FROM story_pushes").stepThis().dispose();
        } catch (Exception e) {
            ml7Var.p(e, true);
        }
    }

    private final void d() {
        ml7 ml7Var = this.b;
        try {
            ml7Var.b.executeFast("DELETE FROM unread_push_messages WHERE is_reaction = 2").stepThis().dispose();
        } catch (Exception e) {
            ml7Var.p(e, true);
        }
    }

    private final void e() {
        ml7 ml7Var = this.b;
        ml7Var.q(true);
        ml7Var.t();
        ml7Var.X0(1);
        bm.f3(new jj7(ml7Var, (byte) 24));
    }

    private final void f() {
        Throwable th;
        SQLiteCursor queryFinalized;
        boolean z;
        ml7 ml7Var = this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                queryFinalized = ml7Var.b.queryFinalized("SELECT * FROM contacts WHERE 1", new Object[0]);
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
                ml7Var.m0(arrayList3, arrayList2, false);
            }
        } catch (Exception e2) {
            e = e2;
            sQLiteCursor = queryFinalized;
            arrayList.clear();
            arrayList2.clear();
            ml7Var.p(e, true);
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            sx2 contactsController = ml7Var.getContactsController();
            contactsController.getClass();
            bm.f3(new hx2(contactsController, arrayList2, 1, arrayList, (byte) 0));
        } catch (Throwable th3) {
            th = th3;
            sQLiteCursor = queryFinalized;
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
        sx2 contactsController2 = ml7Var.getContactsController();
        contactsController2.getClass();
        bm.f3(new hx2(contactsController2, arrayList2, 1, arrayList, (byte) 0));
    }

    private final void g() {
        ml7 ml7Var = this.b;
        if (ml7Var.X == null && !ml7Var.a0) {
            ml7Var.Y = 0;
            ml7Var.G1(15000L);
        }
    }

    private final void h() {
        ml7 ml7Var = this.b;
        ArrayList arrayList = ml7Var.getMessagesController().I0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((di7) arrayList.get(i)).d = ((di7) arrayList.get(i)).e;
        }
        ml7Var.L = ml7Var.N;
        ml7Var.M = ml7Var.O;
        dv7 notificationCenter = ml7Var.getNotificationCenter();
        int i2 = xi7.w5;
        notificationCenter.k(2, 256);
    }

    private final void i() {
        this.b.getMessagesController().F1().a();
    }

    private final void j() {
        ml7 ml7Var = this.b;
        ml7Var.getNotificationCenter().k(dv7.y5, new Object[0]);
        ml7Var.getNotificationCenter().k(dv7.Q4, new Object[0]);
        ml7Var.getMessagesController().F1().a();
    }

    private final void k() {
        this.b.C0();
    }

    private final void l() {
        this.b.getNotificationCenter().k(dv7.y5, new Object[0]);
    }

    private final void m() {
        ml7 ml7Var = this.b;
        ArrayList arrayList = ml7Var.getMessagesController().I0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((di7) arrayList.get(i)).d = ((di7) arrayList.get(i)).e;
        }
        ml7Var.L = ml7Var.N;
        ml7Var.M = ml7Var.O;
        dv7 notificationCenter = ml7Var.getNotificationCenter();
        int i2 = xi7.w5;
        notificationCenter.k(2, 256);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj7.run():void");
    }
}
