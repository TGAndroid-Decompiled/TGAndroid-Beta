package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ContactsActivity;
public final class fw2 implements af9, c08, re {
    public final ContactsActivity a;

    public fw2(ContactsActivity contactsActivity) {
        this.a = contactsActivity;
    }

    @Override
    public final boolean f(int i, View view) {
        ContactsActivity contactsActivity = this.a;
        of9 adapter = contactsActivity.d.getAdapter();
        hw2 hw2Var = contactsActivity.b;
        if (adapter == hw2Var) {
            int S = hw2Var.S(i);
            int Q = contactsActivity.b.Q(i);
            n41 n41Var = n41.x;
            if (n41Var != null) {
                n41Var.b();
            }
            if (Q < 0 || S < 0) {
                return false;
            }
        }
        boolean z = contactsActivity.M;
        if (!z && !contactsActivity.N && (view instanceof y5f)) {
            contactsActivity.u0((y5f) view);
            return true;
        } else if (!z && !contactsActivity.N && (view instanceof t39)) {
            t39 t39Var = (t39) view;
            if (t39Var.getUser() != null && t39Var.getUser().contact) {
                contactsActivity.u0(t39Var);
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final g0g q1(View view, g0g g0gVar) {
        dx5 J0 = nm.J0(g0gVar, false);
        int i = J0.d;
        ContactsActivity contactsActivity = this.a;
        contactsActivity.o0 = i;
        di0.i(contactsActivity.d, J0.b, i, a.getCurrentActionBarHeight(), contactsActivity.l0);
        contactsActivity.l0();
        contactsActivity.k0();
        return g0g.b;
    }

    @Override
    public final void u(ze zeVar, int i) {
        ContactsActivity contactsActivity = this.a;
        xo6 xo6Var = contactsActivity.d0;
        ArrayList arrayList = new ArrayList(xo6Var.m());
        for (int i2 = 0; i2 < xo6Var.m(); i2++) {
            arrayList.add((qzc) xo6Var.f(xo6Var.j(i2)));
        }
        hx2 contactsController = contactsActivity.getContactsController();
        Activity parentActivity = contactsActivity.getParentActivity();
        contactsController.getClass();
        if (!arrayList.isEmpty()) {
            HashMap hashMap = new HashMap();
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                qzc qzcVar = (qzc) arrayList.get(i3);
                rxb rxbVar = (rxb) contactsController.j0.get(Long.valueOf(qzcVar.id));
                qzcVar.contact = false;
                contactsController.i0.remove(rxbVar);
                contactsController.j0.remove(Long.valueOf(qzcVar.id));
                hashMap.put(qzcVar, rxbVar);
            }
            contactsController.d(false);
            yv7 notificationCenter = contactsController.getNotificationCenter();
            int i4 = gj7.A5;
            notificationCenter.k(2, 1);
            contactsController.getNotificationCenter().k(yv7.N, new Object[0]);
            f41 f41Var = new f41(parentActivity, contactsActivity.getResourceProvider());
            f41Var.setTimer();
            f41Var.b.setText(ki6.G(hashMap.size(), "ContactsDeletedUndo", new Object[0]));
            l41 l41Var = new l41(contactsActivity.getResourceProvider(), parentActivity, true, true);
            l41Var.b = new zb2(contactsController, hashMap, (byte) 28);
            l41Var.c = new ww2(contactsController, arrayList, (byte) 2);
            f41Var.setButton(l41Var);
            n41.g(contactsActivity, f41Var, 5000).j();
        }
        contactsActivity.p0();
    }
}
