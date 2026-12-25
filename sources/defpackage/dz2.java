package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ContactsActivity;
public final class dz2 implements kn9, a78, we {
    public final ContactsActivity a;

    public dz2(ContactsActivity contactsActivity) {
        this.a = contactsActivity;
    }

    @Override
    public final boolean d(int i, View view) {
        ContactsActivity contactsActivity = this.a;
        zn9 adapter = contactsActivity.d.getAdapter();
        fz2 fz2Var = contactsActivity.b;
        if (adapter == fz2Var) {
            int S = fz2Var.S(i);
            int Q = contactsActivity.b.Q(i);
            u51 u51Var = u51.x;
            if (u51Var != null) {
                u51Var.b();
            }
            if (Q < 0 || S < 0) {
                return false;
            }
        }
        boolean z = contactsActivity.M;
        if (!z && !contactsActivity.N && (view instanceof vuc)) {
            contactsActivity.t0((vuc) view);
            return true;
        } else if (!z && !contactsActivity.N && (view instanceof ub9)) {
            ub9 ub9Var = (ub9) view;
            if (ub9Var.getUser() != null && ub9Var.getUser().contact) {
                contactsActivity.t0(ub9Var);
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        ContactsActivity contactsActivity = this.a;
        jv6 jv6Var = contactsActivity.d0;
        ArrayList arrayList = new ArrayList(jv6Var.m());
        for (int i2 = 0; i2 < jv6Var.m(); i2++) {
            arrayList.add((TLRPC.User) jv6Var.f(jv6Var.j(i2)));
        }
        h03 contactsController = contactsActivity.getContactsController();
        Activity parentActivity = contactsActivity.getParentActivity();
        contactsController.getClass();
        if (!arrayList.isEmpty()) {
            HashMap hashMap = new HashMap();
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                TLRPC.User user = (TLRPC.User) arrayList.get(i3);
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) contactsController.j0.get(Long.valueOf(user.id));
                user.contact = false;
                contactsController.i0.remove(tL_contact);
                contactsController.j0.remove(Long.valueOf(user.id));
                hashMap.put(user, tL_contact);
            }
            contactsController.d(false);
            v28 notificationCenter = contactsController.getNotificationCenter();
            int i4 = cq7.A5;
            notificationCenter.k(2, 1);
            contactsController.getNotificationCenter().k(v28.N, new Object[0]);
            m51 m51Var = new m51(parentActivity, contactsActivity.getResourceProvider());
            m51Var.setTimer();
            m51Var.b.setText(uo6.G(hashMap.size(), "ContactsDeletedUndo", new Object[0]));
            s51 s51Var = new s51(contactsActivity.getResourceProvider(), parentActivity, true, true);
            s51Var.b = new je2(contactsController, hashMap, (byte) 28);
            s51Var.c = new wz2(contactsController, arrayList, (byte) 2);
            m51Var.setButton(s51Var);
            u51.g(contactsActivity, m51Var, 5000).j();
        }
        contactsActivity.o0();
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        x26 J0 = cn.J0(ipdVar, false);
        int i = J0.d;
        ContactsActivity contactsActivity = this.a;
        contactsActivity.o0 = i;
        zi0.i(contactsActivity.d, J0.b, i, a.getCurrentActionBarHeight(), contactsActivity.l0);
        contactsActivity.k0();
        contactsActivity.j0();
        return ipd.b;
    }
}
