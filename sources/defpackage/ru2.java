package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ContactsActivity;
public final class ru2 implements hb9, lx7, te {
    public final ContactsActivity a;

    public ru2(ContactsActivity contactsActivity) {
        this.a = contactsActivity;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        ut5 J0 = pm.J0(qbgVar, false);
        int i = J0.d;
        ContactsActivity contactsActivity = this.a;
        contactsActivity.o0 = i;
        xh0.i(contactsActivity.d, J0.b, i, a.getCurrentActionBarHeight(), contactsActivity.l0);
        contactsActivity.k0();
        contactsActivity.j0();
        return qbg.b;
    }

    @Override
    public final boolean f(int i, View view) {
        ContactsActivity contactsActivity = this.a;
        vb9 adapter = contactsActivity.d.getAdapter();
        tu2 tu2Var = contactsActivity.b;
        if (adapter == tu2Var) {
            int S = tu2Var.S(i);
            int Q = contactsActivity.b.Q(i);
            c41 c41Var = c41.x;
            if (c41Var != null) {
                c41Var.b();
            }
            if (Q < 0 || S < 0) {
                return false;
            }
        }
        boolean z = contactsActivity.M;
        if (!z && !contactsActivity.N && (view instanceof whf)) {
            contactsActivity.t0((whf) view);
            return true;
        } else if (!z && !contactsActivity.N && (view instanceof f09)) {
            f09 f09Var = (f09) view;
            if (f09Var.getUser() != null && f09Var.getUser().contact) {
                contactsActivity.t0(f09Var);
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        ContactsActivity contactsActivity = this.a;
        bm6 bm6Var = contactsActivity.d0;
        ArrayList arrayList = new ArrayList(bm6Var.m());
        for (int i2 = 0; i2 < bm6Var.m(); i2++) {
            arrayList.add((s8d) bm6Var.f(bm6Var.j(i2)));
        }
        uv2 contactsController = contactsActivity.getContactsController();
        Activity parentActivity = contactsActivity.getParentActivity();
        contactsController.getClass();
        if (!arrayList.isEmpty()) {
            HashMap hashMap = new HashMap();
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                s8d s8dVar = (s8d) arrayList.get(i3);
                jub jubVar = (jub) contactsController.j0.get(Long.valueOf(s8dVar.id));
                s8dVar.contact = false;
                contactsController.i0.remove(jubVar);
                contactsController.j0.remove(Long.valueOf(s8dVar.id));
                hashMap.put(s8dVar, jubVar);
            }
            contactsController.d(false);
            ws7 notificationCenter = contactsController.getNotificationCenter();
            int i4 = gg7.A5;
            notificationCenter.k(2, 1);
            contactsController.getNotificationCenter().k(ws7.N, new Object[0]);
            u31 u31Var = new u31(parentActivity, contactsActivity.getResourceProvider());
            u31Var.setTimer();
            u31Var.b.setText(rf6.G(hashMap.size(), "ContactsDeletedUndo", new Object[0]));
            a41 a41Var = new a41(contactsActivity.getResourceProvider(), parentActivity, true, true);
            a41Var.b = new sa2(contactsController, hashMap, (byte) 28);
            a41Var.c = new iv2(contactsController, arrayList, (byte) 2);
            u31Var.setButton(a41Var);
            c41.g(contactsActivity, u31Var, 5000).j();
        }
        contactsActivity.o0();
    }
}
