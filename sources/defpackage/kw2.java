package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ContactsActivity;
public final class kw2 implements oe9, ty7, ud {
    public final ContactsActivity a;

    public kw2(ContactsActivity contactsActivity) {
        this.a = contactsActivity;
    }

    @Override
    public final kbd F0(View view, kbd kbdVar) {
        xv5 I0 = am.I0(kbdVar, false);
        int i = I0.d;
        ContactsActivity contactsActivity = this.a;
        contactsActivity.l0 = i;
        oh0.i(contactsActivity.d, I0.b, i, a.getCurrentActionBarHeight(), contactsActivity.i0);
        contactsActivity.e0();
        contactsActivity.d0();
        return kbd.b;
    }

    @Override
    public final boolean d(int i, View view) {
        ContactsActivity contactsActivity = this.a;
        df9 adapter = contactsActivity.d.getAdapter();
        nw2 nw2Var = contactsActivity.b;
        if (adapter == nw2Var) {
            int S = nw2Var.S(i);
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
        if (!z && !contactsActivity.K && (view instanceof ajc)) {
            contactsActivity.n0((ajc) view);
            return true;
        } else if (!z && !contactsActivity.K && (view instanceof b39)) {
            b39 b39Var = (b39) view;
            if (b39Var.getUser() != null && b39Var.getUser().contact) {
                contactsActivity.n0(b39Var);
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        ContactsActivity contactsActivity = this.a;
        vn6 vn6Var = contactsActivity.a0;
        ArrayList arrayList = new ArrayList(vn6Var.m());
        for (int i2 = 0; i2 < vn6Var.m(); i2++) {
            arrayList.add((TLRPC.User) vn6Var.f(vn6Var.j(i2)));
        }
        px2 contactsController = contactsActivity.getContactsController();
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
            ru7 notificationCenter = contactsController.getNotificationCenter();
            int i4 = li7.w5;
            notificationCenter.k(2, 1);
            contactsController.getNotificationCenter().k(ru7.N, new Object[0]);
            w31 w31Var = new w31(parentActivity, contactsActivity.getResourceProvider());
            w31Var.setTimer();
            w31Var.b.setText(jh6.G(hashMap.size(), "ContactsDeletedUndo", new Object[0]));
            c41 c41Var = new c41(contactsActivity.getResourceProvider(), parentActivity, true, true);
            c41Var.b = new bc2(contactsController, hashMap, (byte) 28);
            c41Var.c = new ex2(contactsController, arrayList, (byte) 2);
            w31Var.setButton(c41Var);
            e41.g(contactsActivity, w31Var, 5000).j();
        }
        contactsActivity.i0();
    }
}
