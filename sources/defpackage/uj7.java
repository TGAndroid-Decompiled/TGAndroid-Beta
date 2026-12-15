package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.TLRPC;
public final class uj7 implements Runnable {
    public final byte a;
    public final wl7 b;

    public uj7(wl7 wl7Var, byte b) {
        this.a = b;
        this.b = wl7Var;
    }

    private final void a() {
        wl7 wl7Var;
        int i = 0;
        while (true) {
            wl7Var = this.b;
            if (i >= 2) {
                break;
            }
            wl7Var.getUserConfig().w(i, 0, 0, 0L, 0L, 0L, 0L);
            wl7Var.getUserConfig().y(i, 0);
            i++;
        }
        wkc userConfig = wl7Var.getUserConfig();
        userConfig.j().edit().remove("filtersLoaded").apply();
        userConfig.Q = false;
        wkc userConfig2 = wl7Var.getUserConfig();
        SharedPreferences.Editor edit = userConfig2.j().edit();
        for (String str : userConfig2.j().getAll().keySet()) {
            if (str.startsWith("2pinnedDialogsLoaded")) {
                edit.remove(str);
            }
        }
        edit.apply();
        wl7Var.getNotificationCenter().k(ov7.Q4, new Object[0]);
        wl7Var.getMediaDataController().H0(false, true, null);
        wl7Var.getNotificationCenter().k(ov7.y5, new Object[0]);
        wl7Var.getMessagesController().O1().p();
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uj7.b():void");
    }

    private final void c() {
        wl7 wl7Var = this.b;
        try {
            wl7Var.b.executeFast("DELETE FROM story_pushes").stepThis().dispose();
        } catch (Exception e) {
            wl7Var.p(e, true);
        }
    }

    private final void d() {
        wl7 wl7Var = this.b;
        try {
            wl7Var.b.executeFast("DELETE FROM unread_push_messages WHERE is_reaction = 2").stepThis().dispose();
        } catch (Exception e) {
            wl7Var.p(e, true);
        }
    }

    private final void e() {
        wl7 wl7Var = this.b;
        wl7Var.q(true);
        wl7Var.t();
        wl7Var.Y0(1);
        bm.f3(new uj7(wl7Var, (byte) 24));
    }

    private final void f() {
        Throwable th;
        SQLiteCursor queryFinalized;
        boolean z;
        wl7 wl7Var = this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                queryFinalized = wl7Var.b.queryFinalized("SELECT * FROM contacts WHERE 1", new Object[0]);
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
                wl7Var.m0(arrayList3, arrayList2, false);
            }
        } catch (Exception e2) {
            e = e2;
            sQLiteCursor = queryFinalized;
            arrayList.clear();
            arrayList2.clear();
            wl7Var.p(e, true);
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            by2 contactsController = wl7Var.getContactsController();
            contactsController.getClass();
            bm.f3(new sx2(contactsController, arrayList2, 1, arrayList, (byte) 0));
        } catch (Throwable th3) {
            th = th3;
            sQLiteCursor = queryFinalized;
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
        by2 contactsController2 = wl7Var.getContactsController();
        contactsController2.getClass();
        bm.f3(new sx2(contactsController2, arrayList2, 1, arrayList, (byte) 0));
    }

    private final void g() {
        wl7 wl7Var = this.b;
        if (wl7Var.X == null && !wl7Var.a0) {
            wl7Var.Y = 0;
            wl7Var.H1(15000L);
        }
    }

    private final void h() {
        wl7 wl7Var = this.b;
        ArrayList arrayList = wl7Var.getMessagesController().I0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ni7) arrayList.get(i)).d = ((ni7) arrayList.get(i)).e;
        }
        wl7Var.L = wl7Var.N;
        wl7Var.M = wl7Var.O;
        ov7 notificationCenter = wl7Var.getNotificationCenter();
        int i2 = ij7.w5;
        notificationCenter.k(2, 256);
    }

    private final void i() {
        this.b.getMessagesController().F1().a();
    }

    private final void j() {
        wl7 wl7Var = this.b;
        wl7Var.getNotificationCenter().k(ov7.y5, new Object[0]);
        wl7Var.getNotificationCenter().k(ov7.Q4, new Object[0]);
        wl7Var.getMessagesController().F1().a();
    }

    private final void k() {
        this.b.D0();
    }

    private final void l() {
        this.b.getNotificationCenter().k(ov7.y5, new Object[0]);
    }

    private final void m() {
        wl7 wl7Var = this.b;
        ArrayList arrayList = wl7Var.getMessagesController().I0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ni7) arrayList.get(i)).d = ((ni7) arrayList.get(i)).e;
        }
        wl7Var.L = wl7Var.N;
        wl7Var.M = wl7Var.O;
        ov7 notificationCenter = wl7Var.getNotificationCenter();
        int i2 = ij7.w5;
        notificationCenter.k(2, 256);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uj7.run():void");
    }
}
