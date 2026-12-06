package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.TLRPC;
public final class di7 implements Runnable {
    public final byte a;
    public final gk7 b;

    public di7(gk7 gk7Var, byte b) {
        this.a = b;
        this.b = gk7Var;
    }

    private final void a() {
        gk7 gk7Var;
        int i = 0;
        while (true) {
            gk7Var = this.b;
            if (i >= 2) {
                break;
            }
            gk7Var.getUserConfig().w(i, 0, 0, 0L, 0L, 0L, 0L);
            gk7Var.getUserConfig().y(i, 0);
            i++;
        }
        uic userConfig = gk7Var.getUserConfig();
        userConfig.j().edit().remove("filtersLoaded").apply();
        userConfig.Q = false;
        uic userConfig2 = gk7Var.getUserConfig();
        SharedPreferences.Editor edit = userConfig2.j().edit();
        for (String str : userConfig2.j().getAll().keySet()) {
            if (str.startsWith("2pinnedDialogsLoaded")) {
                edit.remove(str);
            }
        }
        edit.apply();
        gk7Var.getNotificationCenter().k(yt7.Q4, new Object[0]);
        gk7Var.getMediaDataController().H0(false, true, null);
        gk7Var.getNotificationCenter().k(yt7.y5, new Object[0]);
        gk7Var.getMessagesController().O1().p();
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.di7.b():void");
    }

    private final void c() {
        gk7 gk7Var = this.b;
        try {
            gk7Var.b.executeFast("DELETE FROM story_pushes").stepThis().dispose();
        } catch (Exception e) {
            gk7Var.p(e, true);
        }
    }

    private final void d() {
        gk7 gk7Var = this.b;
        try {
            gk7Var.b.executeFast("DELETE FROM unread_push_messages WHERE is_reaction = 2").stepThis().dispose();
        } catch (Exception e) {
            gk7Var.p(e, true);
        }
    }

    private final void e() {
        gk7 gk7Var = this.b;
        gk7Var.q(true);
        gk7Var.t();
        gk7Var.X0(1);
        ul.e3(new di7(gk7Var, (byte) 24));
    }

    private final void f() {
        Throwable th;
        SQLiteCursor queryFinalized;
        boolean z;
        gk7 gk7Var = this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                queryFinalized = gk7Var.b.queryFinalized("SELECT * FROM contacts WHERE 1", new Object[0]);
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
                gk7Var.m0(arrayList3, arrayList2, false);
            }
        } catch (Exception e2) {
            e = e2;
            sQLiteCursor = queryFinalized;
            arrayList.clear();
            arrayList2.clear();
            gk7Var.p(e, true);
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            nx2 contactsController = gk7Var.getContactsController();
            contactsController.getClass();
            ul.e3(new cx2(contactsController, arrayList2, 1, arrayList, (byte) 0));
        } catch (Throwable th3) {
            th = th3;
            sQLiteCursor = queryFinalized;
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
        nx2 contactsController2 = gk7Var.getContactsController();
        contactsController2.getClass();
        ul.e3(new cx2(contactsController2, arrayList2, 1, arrayList, (byte) 0));
    }

    private final void g() {
        gk7 gk7Var = this.b;
        if (gk7Var.X == null && !gk7Var.a0) {
            gk7Var.Y = 0;
            gk7Var.G1(15000L);
        }
    }

    private final void h() {
        gk7 gk7Var = this.b;
        ArrayList arrayList = gk7Var.getMessagesController().I0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((wg7) arrayList.get(i)).d = ((wg7) arrayList.get(i)).e;
        }
        gk7Var.L = gk7Var.N;
        gk7Var.M = gk7Var.O;
        yt7 notificationCenter = gk7Var.getNotificationCenter();
        int i2 = qh7.w5;
        notificationCenter.k(2, 256);
    }

    private final void i() {
        this.b.getMessagesController().F1().a();
    }

    private final void j() {
        gk7 gk7Var = this.b;
        gk7Var.getNotificationCenter().k(yt7.y5, new Object[0]);
        gk7Var.getNotificationCenter().k(yt7.Q4, new Object[0]);
        gk7Var.getMessagesController().F1().a();
    }

    private final void k() {
        this.b.C0();
    }

    private final void l() {
        this.b.getNotificationCenter().k(yt7.y5, new Object[0]);
    }

    private final void m() {
        gk7 gk7Var = this.b;
        ArrayList arrayList = gk7Var.getMessagesController().I0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((wg7) arrayList.get(i)).d = ((wg7) arrayList.get(i)).e;
        }
        gk7Var.L = gk7Var.N;
        gk7Var.M = gk7Var.O;
        yt7 notificationCenter = gk7Var.getNotificationCenter();
        int i2 = qh7.w5;
        notificationCenter.k(2, 256);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.di7.run():void");
    }
}
