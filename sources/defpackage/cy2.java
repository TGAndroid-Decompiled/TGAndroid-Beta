package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ContactsActivity;
public final class cy2 implements rm9, i68, wd {
    public final ContactsActivity a;

    public cy2(ContactsActivity contactsActivity) {
        this.a = contactsActivity;
    }

    @Override
    public final cod J0(View view, cod codVar) {
        u16 I0 = cm.I0(codVar, false);
        int i = I0.d;
        ContactsActivity contactsActivity = this.a;
        contactsActivity.o0 = i;
        zh0.i(contactsActivity.d, I0.b, i, a.getCurrentActionBarHeight(), contactsActivity.l0);
        contactsActivity.k0();
        contactsActivity.j0();
        return cod.b;
    }

    @Override
    public final boolean d(int i, View view) {
        ContactsActivity contactsActivity = this.a;
        gn9 adapter = contactsActivity.d.getAdapter();
        ey2 ey2Var = contactsActivity.b;
        if (adapter == ey2Var) {
            int S = ey2Var.S(i);
            int Q = contactsActivity.b.Q(i);
            w41 w41Var = w41.x;
            if (w41Var != null) {
                w41Var.b();
            }
            if (Q < 0 || S < 0) {
                return false;
            }
        }
        boolean z = contactsActivity.M;
        if (!z && !contactsActivity.N && (view instanceof wtc)) {
            contactsActivity.t0((wtc) view);
            return true;
        } else if (!z && !contactsActivity.N && (view instanceof cb9)) {
            cb9 cb9Var = (cb9) view;
            if (cb9Var.getUser() != null && cb9Var.getUser().contact) {
                contactsActivity.t0(cb9Var);
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        ContactsActivity contactsActivity = this.a;
        cu6 cu6Var = contactsActivity.d0;
        ArrayList arrayList = new ArrayList(cu6Var.m());
        for (int i2 = 0; i2 < cu6Var.m(); i2++) {
            arrayList.add((TLRPC.User) cu6Var.f(cu6Var.j(i2)));
        }
        gz2 contactsController = contactsActivity.getContactsController();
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
            v18 notificationCenter = contactsController.getNotificationCenter();
            int i4 = ep7.z5;
            notificationCenter.k(2, 1);
            contactsController.getNotificationCenter().k(v18.N, new Object[0]);
            o41 o41Var = new o41(parentActivity, contactsActivity.getResourceProvider());
            o41Var.setTimer();
            o41Var.b.setText(on6.G(hashMap.size(), "ContactsDeletedUndo", new Object[0]));
            u41 u41Var = new u41(contactsActivity.getResourceProvider(), parentActivity, true, true);
            u41Var.b = new nd2(contactsController, hashMap, (byte) 27);
            u41Var.c = new vy2(contactsController, arrayList, (byte) 2);
            o41Var.setButton(u41Var);
            w41.g(contactsActivity, o41Var, 5000).j();
        }
        contactsActivity.o0();
    }
}
