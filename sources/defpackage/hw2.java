package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ContactsActivity;
public final class hw2 implements sd9, by7, td {
    public final ContactsActivity a;

    public hw2(ContactsActivity contactsActivity) {
        this.a = contactsActivity;
    }

    @Override
    public final boolean d(int i, View view) {
        ContactsActivity contactsActivity = this.a;
        ie9 adapter = contactsActivity.d.getAdapter();
        kw2 kw2Var = contactsActivity.b;
        if (adapter == kw2Var) {
            int S = kw2Var.S(i);
            int Q = contactsActivity.b.Q(i);
            z31 z31Var = z31.x;
            if (z31Var != null) {
                z31Var.b();
            }
            if (Q < 0 || S < 0) {
                return false;
            }
        }
        boolean z = contactsActivity.J;
        if (!z && !contactsActivity.K && (view instanceof ric)) {
            contactsActivity.m0((ric) view);
            return true;
        } else if (!z && !contactsActivity.K && (view instanceof c29)) {
            c29 c29Var = (c29) view;
            if (c29Var.getUser() != null && c29Var.getUser().contact) {
                contactsActivity.m0(c29Var);
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        ContactsActivity contactsActivity = this.a;
        qm6 qm6Var = contactsActivity.a0;
        ArrayList arrayList = new ArrayList(qm6Var.m());
        for (int i2 = 0; i2 < qm6Var.m(); i2++) {
            arrayList.add((TLRPC.User) qm6Var.f(qm6Var.j(i2)));
        }
        nx2 contactsController = contactsActivity.getContactsController();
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
            yt7 notificationCenter = contactsController.getNotificationCenter();
            int i4 = qh7.w5;
            notificationCenter.k(2, 1);
            contactsController.getNotificationCenter().k(yt7.N, new Object[0]);
            r31 r31Var = new r31(parentActivity, contactsActivity.getResourceProvider());
            r31Var.setTimer();
            r31Var.b.setText(fg6.G(hashMap.size(), "ContactsDeletedUndo", new Object[0]));
            x31 x31Var = new x31(contactsActivity.getResourceProvider(), parentActivity, true, true);
            x31Var.b = new cc2(contactsController, hashMap, (byte) 27);
            x31Var.c = new bx2(contactsController, arrayList, (byte) 2);
            r31Var.setButton(x31Var);
            z31.g(contactsActivity, r31Var, 5000).j();
        }
        contactsActivity.h0();
    }

    @Override
    public final zad w0(View view, zad zadVar) {
        uu5 I0 = ul.I0(zadVar, false);
        int i = I0.d;
        ContactsActivity contactsActivity = this.a;
        contactsActivity.l0 = i;
        hh0.i(contactsActivity.d, I0.b, i, a.getCurrentActionBarHeight(), contactsActivity.i0);
        contactsActivity.d0();
        contactsActivity.c0();
        return zad.b;
    }
}
