package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ContactsActivity;
public final class qu2 implements ha9, qu7, fd {
    public final ContactsActivity a;

    public qu2(ContactsActivity contactsActivity) {
        this.a = contactsActivity;
    }

    @Override
    public final a7d O(View view, a7d a7dVar) {
        os5 I0 = hl.I0(a7dVar, false);
        int i = I0.d;
        ContactsActivity contactsActivity = this.a;
        contactsActivity.l0 = i;
        eg0.g(contactsActivity.d, I0.b, i, a.getCurrentActionBarHeight(), contactsActivity.i0);
        contactsActivity.d0();
        contactsActivity.c0();
        return a7d.b;
    }

    @Override
    public final boolean d(int i, View view) {
        ContactsActivity contactsActivity = this.a;
        xa9 adapter = contactsActivity.d.getAdapter();
        tu2 tu2Var = contactsActivity.b;
        if (adapter == tu2Var) {
            int S = tu2Var.S(i);
            int Q = contactsActivity.b.Q(i);
            w21 w21Var = w21.x;
            if (w21Var != null) {
                w21Var.b();
            }
            if (Q < 0 || S < 0) {
                return false;
            }
        }
        boolean z = contactsActivity.J;
        if (!z && !contactsActivity.K && (view instanceof tec)) {
            contactsActivity.m0((tec) view);
            return true;
        } else if (!z && !contactsActivity.K && (view instanceof qy8)) {
            qy8 qy8Var = (qy8) view;
            if (qy8Var.getUser() != null && qy8Var.getUser().contact) {
                contactsActivity.m0(qy8Var);
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void u(id idVar, int i) {
        ContactsActivity contactsActivity = this.a;
        ik6 ik6Var = contactsActivity.a0;
        ArrayList arrayList = new ArrayList(ik6Var.m());
        for (int i2 = 0; i2 < ik6Var.m(); i2++) {
            arrayList.add((TLRPC.User) ik6Var.f(ik6Var.j(i2)));
        }
        wv2 contactsController = contactsActivity.getContactsController();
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
            lq7 notificationCenter = contactsController.getNotificationCenter();
            int i4 = ef7.s5;
            notificationCenter.k(2, 1);
            contactsController.getNotificationCenter().k(lq7.N, new Object[0]);
            o21 o21Var = new o21(parentActivity, contactsActivity.getResourceProvider());
            o21Var.setTimer();
            o21Var.b.setText(xd6.G(hashMap.size(), "ContactsDeletedUndo", new Object[0]));
            u21 u21Var = new u21(contactsActivity.getResourceProvider(), parentActivity, true, true);
            u21Var.b = new ma2(contactsController, hashMap, (byte) 28);
            u21Var.c = new kv2(contactsController, arrayList, (byte) 2);
            o21Var.setButton(u21Var);
            w21.g(contactsActivity, o21Var, 5000).j();
        }
        contactsActivity.h0();
    }
}
