package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ContactsActivity;
public final class dw2 implements cc9, lw7, nd {
    public final ContactsActivity a;

    public dw2(ContactsActivity contactsActivity) {
        this.a = contactsActivity;
    }

    @Override
    public final boolean c(int i, View view) {
        ContactsActivity contactsActivity = this.a;
        sc9 adapter = contactsActivity.d.getAdapter();
        gw2 gw2Var = contactsActivity.b;
        if (adapter == gw2Var) {
            int S = gw2Var.S(i);
            int Q = contactsActivity.b.Q(i);
            u31 u31Var = u31.x;
            if (u31Var != null) {
                u31Var.b();
            }
            if (Q < 0 || S < 0) {
                return false;
            }
        }
        boolean z = contactsActivity.J;
        if (!z && !contactsActivity.K && (view instanceof vgc)) {
            contactsActivity.m0((vgc) view);
            return true;
        } else if (!z && !contactsActivity.K && (view instanceof m09)) {
            m09 m09Var = (m09) view;
            if (m09Var.getUser() != null && m09Var.getUser().contact) {
                contactsActivity.m0(m09Var);
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        ContactsActivity contactsActivity = this.a;
        bm6 bm6Var = contactsActivity.a0;
        ArrayList arrayList = new ArrayList(bm6Var.m());
        for (int i2 = 0; i2 < bm6Var.m(); i2++) {
            arrayList.add((TLRPC.User) bm6Var.f(bm6Var.j(i2)));
        }
        jx2 contactsController = contactsActivity.getContactsController();
        Activity parentActivity = contactsActivity.getParentActivity();
        contactsController.getClass();
        if (!arrayList.isEmpty()) {
            HashMap hashMap = new HashMap();
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                TLRPC.User user = (TLRPC.User) arrayList.get(i3);
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) contactsController.g0.get(Long.valueOf(user.id));
                user.contact = false;
                contactsController.f0.remove(tL_contact);
                contactsController.g0.remove(Long.valueOf(user.id));
                hashMap.put(user, tL_contact);
            }
            contactsController.d(false);
            es7 notificationCenter = contactsController.getNotificationCenter();
            int i4 = ah7.u5;
            notificationCenter.k(2, 1);
            contactsController.getNotificationCenter().k(es7.N, new Object[0]);
            m31 m31Var = new m31(parentActivity, contactsActivity.getResourceProvider());
            m31Var.setTimer();
            m31Var.b.setText(qf6.G(hashMap.size(), "ContactsDeletedUndo", new Object[0]));
            s31 s31Var = new s31(contactsActivity.getResourceProvider(), parentActivity, true, true);
            s31Var.b = new yb2(contactsController, hashMap, (byte) 27);
            s31Var.c = new xw2(contactsController, arrayList, (byte) 2);
            m31Var.setButton(s31Var);
            u31.g(contactsActivity, m31Var, 5000).j();
        }
        contactsActivity.h0();
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        gu5 I0 = pl.I0(d9dVar, false);
        int i = I0.d;
        ContactsActivity contactsActivity = this.a;
        contactsActivity.l0 = i;
        dh0.i(contactsActivity.d, I0.b, i, a.getCurrentActionBarHeight(), contactsActivity.i0);
        contactsActivity.d0();
        contactsActivity.c0();
        return d9d.b;
    }
}
