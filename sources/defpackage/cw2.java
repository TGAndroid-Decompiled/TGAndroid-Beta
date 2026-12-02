package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ContactsActivity;
public final class cw2 implements cc9, lw7, md {
    public final ContactsActivity a;

    public cw2(ContactsActivity contactsActivity) {
        this.a = contactsActivity;
    }

    @Override
    public final boolean c(int i, View view) {
        ContactsActivity contactsActivity = this.a;
        sc9 adapter = contactsActivity.d.getAdapter();
        fw2 fw2Var = contactsActivity.b;
        if (adapter == fw2Var) {
            int S = fw2Var.S(i);
            int Q = contactsActivity.b.Q(i);
            t31 t31Var = t31.x;
            if (t31Var != null) {
                t31Var.b();
            }
            if (Q < 0 || S < 0) {
                return false;
            }
        }
        boolean z = contactsActivity.J;
        if (!z && !contactsActivity.K && (view instanceof vgc)) {
            contactsActivity.n0((vgc) view);
            return true;
        } else if (!z && !contactsActivity.K && (view instanceof l09)) {
            l09 l09Var = (l09) view;
            if (l09Var.getUser() != null && l09Var.getUser().contact) {
                contactsActivity.n0(l09Var);
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        ContactsActivity contactsActivity = this.a;
        am6 am6Var = contactsActivity.a0;
        ArrayList arrayList = new ArrayList(am6Var.m());
        for (int i2 = 0; i2 < am6Var.m(); i2++) {
            arrayList.add((TLRPC.User) am6Var.f(am6Var.j(i2)));
        }
        ix2 contactsController = contactsActivity.getContactsController();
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
            int i4 = zg7.s5;
            notificationCenter.k(2, 1);
            contactsController.getNotificationCenter().k(es7.N, new Object[0]);
            l31 l31Var = new l31(parentActivity, contactsActivity.getResourceProvider());
            l31Var.setTimer();
            l31Var.b.setText(pf6.G(hashMap.size(), "ContactsDeletedUndo", new Object[0]));
            r31 r31Var = new r31(contactsActivity.getResourceProvider(), parentActivity, true, true);
            r31Var.b = new xb2(contactsController, hashMap, (byte) 27);
            r31Var.c = new ww2(contactsController, arrayList, (byte) 2);
            l31Var.setButton(r31Var);
            t31.g(contactsActivity, l31Var, 5000).j();
        }
        contactsActivity.i0();
    }

    @Override
    public final e9d p0(View view, e9d e9dVar) {
        fu5 I0 = ol.I0(e9dVar, false);
        int i = I0.d;
        ContactsActivity contactsActivity = this.a;
        contactsActivity.l0 = i;
        ch0.i(contactsActivity.d, I0.b, i, a.getCurrentActionBarHeight(), contactsActivity.i0);
        contactsActivity.e0();
        contactsActivity.d0();
        return e9d.b;
    }
}
