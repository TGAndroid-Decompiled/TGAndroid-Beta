package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ContactsActivity;
public final class uw2 implements rh9, l18, vd {
    public final ContactsActivity a;

    public uw2(ContactsActivity contactsActivity) {
        this.a = contactsActivity;
    }

    @Override
    public final bhd N1(View view, bhd bhdVar) {
        hx5 J0 = bm.J0(bhdVar, false);
        int i = J0.d;
        ContactsActivity contactsActivity = this.a;
        contactsActivity.l0 = i;
        oh0.i(contactsActivity.d, J0.b, i, a.getCurrentActionBarHeight(), contactsActivity.i0);
        contactsActivity.d0();
        contactsActivity.c0();
        return bhd.b;
    }

    @Override
    public final boolean e(int i, View view) {
        ContactsActivity contactsActivity = this.a;
        gi9 adapter = contactsActivity.d.getAdapter();
        xw2 xw2Var = contactsActivity.b;
        if (adapter == xw2Var) {
            int S = xw2Var.S(i);
            int Q = contactsActivity.b.Q(i);
            b41 b41Var = b41.x;
            if (b41Var != null) {
                b41Var.b();
            }
            if (Q < 0 || S < 0) {
                return false;
            }
        }
        boolean z = contactsActivity.J;
        if (!z && !contactsActivity.K && (view instanceof wnc)) {
            contactsActivity.m0((wnc) view);
            return true;
        } else if (!z && !contactsActivity.K && (view instanceof d69)) {
            d69 d69Var = (d69) view;
            if (d69Var.getUser() != null && d69Var.getUser().contact) {
                contactsActivity.m0(d69Var);
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void u(de deVar, int i) {
        ContactsActivity contactsActivity = this.a;
        kp6 kp6Var = contactsActivity.a0;
        ArrayList arrayList = new ArrayList(kp6Var.m());
        for (int i2 = 0; i2 < kp6Var.m(); i2++) {
            arrayList.add((TLRPC.User) kp6Var.f(kp6Var.j(i2)));
        }
        yx2 contactsController = contactsActivity.getContactsController();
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
            xw7 notificationCenter = contactsController.getNotificationCenter();
            int i4 = pk7.w5;
            notificationCenter.k(2, 1);
            contactsController.getNotificationCenter().k(xw7.N, new Object[0]);
            t31 t31Var = new t31(parentActivity, contactsActivity.getResourceProvider());
            t31Var.setTimer();
            t31Var.b.setText(wi6.G(hashMap.size(), "ContactsDeletedUndo", new Object[0]));
            z31 z31Var = new z31(contactsActivity.getResourceProvider(), parentActivity, true, true);
            z31Var.b = new jc2(contactsController, hashMap, (byte) 26);
            z31Var.c = new ox2(contactsController, arrayList, (byte) 2);
            t31Var.setButton(z31Var);
            b41.g(contactsActivity, t31Var, 5000).j();
        }
        contactsActivity.h0();
    }
}
