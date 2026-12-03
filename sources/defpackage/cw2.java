package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ContactsActivity;
public final class cw2 implements bc9, kw7, md {
    public final ContactsActivity a;

    public cw2(ContactsActivity contactsActivity) {
        this.a = contactsActivity;
    }

    @Override
    public final boolean c(int i, View view) {
        ContactsActivity contactsActivity = this.a;
        rc9 adapter = contactsActivity.d.getAdapter();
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
        if (!z && !contactsActivity.K && (view instanceof ugc)) {
            contactsActivity.n0((ugc) view);
            return true;
        } else if (!z && !contactsActivity.K && (view instanceof k09)) {
            k09 k09Var = (k09) view;
            if (k09Var.getUser() != null && k09Var.getUser().contact) {
                contactsActivity.n0(k09Var);
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        ContactsActivity contactsActivity = this.a;
        zl6 zl6Var = contactsActivity.a0;
        ArrayList arrayList = new ArrayList(zl6Var.m());
        for (int i2 = 0; i2 < zl6Var.m(); i2++) {
            arrayList.add((TLRPC.User) zl6Var.f(zl6Var.j(i2)));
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
            ds7 notificationCenter = contactsController.getNotificationCenter();
            int i4 = yg7.s5;
            notificationCenter.k(2, 1);
            contactsController.getNotificationCenter().k(ds7.N, new Object[0]);
            l31 l31Var = new l31(parentActivity, contactsActivity.getResourceProvider());
            l31Var.setTimer();
            l31Var.b.setText(of6.G(hashMap.size(), "ContactsDeletedUndo", new Object[0]));
            r31 r31Var = new r31(contactsActivity.getResourceProvider(), parentActivity, true, true);
            r31Var.b = new xb2(contactsController, hashMap, (byte) 27);
            r31Var.c = new ww2(contactsController, arrayList, (byte) 2);
            l31Var.setButton(r31Var);
            t31.g(contactsActivity, l31Var, 5000).j();
        }
        contactsActivity.i0();
    }

    @Override
    public final d9d p0(View view, d9d d9dVar) {
        eu5 I0 = ol.I0(d9dVar, false);
        int i = I0.d;
        ContactsActivity contactsActivity = this.a;
        contactsActivity.l0 = i;
        ch0.i(contactsActivity.d, I0.b, i, a.getCurrentActionBarHeight(), contactsActivity.i0);
        contactsActivity.e0();
        contactsActivity.d0();
        return d9d.b;
    }
}
