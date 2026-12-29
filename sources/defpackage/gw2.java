package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ContactsActivity;
public final class gw2 implements sg9, t18, re {
    public final ContactsActivity a;

    public gw2(ContactsActivity contactsActivity) {
        this.a = contactsActivity;
    }

    @Override
    public final boolean f(int i, View view) {
        ContactsActivity contactsActivity = this.a;
        gh9 adapter = contactsActivity.d.getAdapter();
        iw2 iw2Var = contactsActivity.b;
        if (adapter == iw2Var) {
            int S = iw2Var.S(i);
            int Q = contactsActivity.b.Q(i);
            o41 o41Var = o41.x;
            if (o41Var != null) {
                o41Var.b();
            }
            if (Q < 0 || S < 0) {
                return false;
            }
        }
        boolean z = contactsActivity.M;
        if (!z && !contactsActivity.N && (view instanceof q9f)) {
            contactsActivity.u0((q9f) view);
            return true;
        } else if (!z && !contactsActivity.N && (view instanceof l59)) {
            l59 l59Var = (l59) view;
            if (l59Var.getUser() != null && l59Var.getUser().contact) {
                contactsActivity.u0(l59Var);
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
        ContactsActivity contactsActivity = this.a;
        sp6 sp6Var = contactsActivity.d0;
        ArrayList arrayList = new ArrayList(sp6Var.m());
        for (int i2 = 0; i2 < sp6Var.m(); i2++) {
            arrayList.add((k2d) sp6Var.f(sp6Var.j(i2)));
        }
        jx2 contactsController = contactsActivity.getContactsController();
        Activity parentActivity = contactsActivity.getParentActivity();
        contactsController.getClass();
        if (!arrayList.isEmpty()) {
            HashMap hashMap = new HashMap();
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                k2d k2dVar = (k2d) arrayList.get(i3);
                zzb zzbVar = (zzb) contactsController.j0.get(Long.valueOf(k2dVar.id));
                k2dVar.contact = false;
                contactsController.i0.remove(zzbVar);
                contactsController.j0.remove(Long.valueOf(k2dVar.id));
                hashMap.put(k2dVar, zzbVar);
            }
            contactsController.d(false);
            ex7 notificationCenter = contactsController.getNotificationCenter();
            int i4 = mk7.A5;
            notificationCenter.k(2, 1);
            contactsController.getNotificationCenter().k(ex7.N, new Object[0]);
            g41 g41Var = new g41(parentActivity, contactsActivity.getResourceProvider());
            g41Var.setTimer();
            g41Var.b.setText(fj6.G(hashMap.size(), "ContactsDeletedUndo", new Object[0]));
            m41 m41Var = new m41(contactsActivity.getResourceProvider(), parentActivity, true, true);
            m41Var.b = new ac2(contactsController, hashMap, (byte) 28);
            m41Var.c = new xw2(contactsController, arrayList, (byte) 2);
            g41Var.setButton(m41Var);
            o41.g(contactsActivity, g41Var, 5000).j();
        }
        contactsActivity.p0();
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        ex5 J0 = nm.J0(b4gVar, false);
        int i = J0.d;
        ContactsActivity contactsActivity = this.a;
        contactsActivity.o0 = i;
        di0.i(contactsActivity.d, J0.b, i, a.getCurrentActionBarHeight(), contactsActivity.l0);
        contactsActivity.l0();
        contactsActivity.k0();
        return b4g.b;
    }
}
