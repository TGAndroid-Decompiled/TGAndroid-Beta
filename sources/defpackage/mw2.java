package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ContactsActivity;
public final class mw2 implements xe9, gz7, vd {
    public final ContactsActivity a;

    public mw2(ContactsActivity contactsActivity) {
        this.a = contactsActivity;
    }

    @Override
    public final boolean d(int i, View view) {
        ContactsActivity contactsActivity = this.a;
        mf9 adapter = contactsActivity.d.getAdapter();
        pw2 pw2Var = contactsActivity.b;
        if (adapter == pw2Var) {
            int S = pw2Var.S(i);
            int Q = contactsActivity.b.Q(i);
            e41 e41Var = e41.x;
            if (e41Var != null) {
                e41Var.b();
            }
            if (Q < 0 || S < 0) {
                return false;
            }
        }
        boolean z = contactsActivity.J;
        if (!z && !contactsActivity.K && (view instanceof kjc)) {
            contactsActivity.m0((kjc) view);
            return true;
        } else if (!z && !contactsActivity.K && (view instanceof m39)) {
            m39 m39Var = (m39) view;
            if (m39Var.getUser() != null && m39Var.getUser().contact) {
                contactsActivity.m0(m39Var);
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final sbd f0(View view, sbd sbdVar) {
        yv5 I0 = bm.I0(sbdVar, false);
        int i = I0.d;
        ContactsActivity contactsActivity = this.a;
        contactsActivity.l0 = i;
        nh0.i(contactsActivity.d, I0.b, i, a.getCurrentActionBarHeight(), contactsActivity.i0);
        contactsActivity.d0();
        contactsActivity.c0();
        return sbd.b;
    }

    @Override
    public final void m(de deVar, int i) {
        ContactsActivity contactsActivity = this.a;
        wn6 wn6Var = contactsActivity.a0;
        ArrayList arrayList = new ArrayList(wn6Var.m());
        for (int i2 = 0; i2 < wn6Var.m(); i2++) {
            arrayList.add((TLRPC.User) wn6Var.f(wn6Var.j(i2)));
        }
        sx2 contactsController = contactsActivity.getContactsController();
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
            dv7 notificationCenter = contactsController.getNotificationCenter();
            int i4 = xi7.w5;
            notificationCenter.k(2, 1);
            contactsController.getNotificationCenter().k(dv7.N, new Object[0]);
            w31 w31Var = new w31(parentActivity, contactsActivity.getResourceProvider());
            w31Var.setTimer();
            w31Var.b.setText(kh6.G(hashMap.size(), "ContactsDeletedUndo", new Object[0]));
            c41 c41Var = new c41(contactsActivity.getResourceProvider(), parentActivity, true, true);
            c41Var.b = new dc2(contactsController, hashMap, (byte) 28);
            c41Var.c = new gx2(contactsController, arrayList, (byte) 2);
            w31Var.setButton(c41Var);
            e41.g(contactsActivity, w31Var, 5000).j();
        }
        contactsActivity.h0();
    }
}
