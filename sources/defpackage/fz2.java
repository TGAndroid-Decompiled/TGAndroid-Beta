package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ContactsActivity;
public final class fz2 implements ko9, x78, we {
    public final ContactsActivity a;

    public fz2(ContactsActivity contactsActivity) {
        this.a = contactsActivity;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        b36 J0 = cn.J0(rqdVar, false);
        int i = J0.d;
        ContactsActivity contactsActivity = this.a;
        contactsActivity.o0 = i;
        zi0.i(contactsActivity.d, J0.b, i, a.getCurrentActionBarHeight(), contactsActivity.l0);
        contactsActivity.k0();
        contactsActivity.j0();
        return rqd.b;
    }

    @Override
    public final boolean d(int i, View view) {
        ContactsActivity contactsActivity = this.a;
        zo9 adapter = contactsActivity.d.getAdapter();
        hz2 hz2Var = contactsActivity.b;
        if (adapter == hz2Var) {
            int S = hz2Var.S(i);
            int Q = contactsActivity.b.Q(i);
            w51 w51Var = w51.x;
            if (w51Var != null) {
                w51Var.b();
            }
            if (Q < 0 || S < 0) {
                return false;
            }
        }
        boolean z = contactsActivity.M;
        if (!z && !contactsActivity.N && (view instanceof ewc)) {
            contactsActivity.t0((ewc) view);
            return true;
        } else if (!z && !contactsActivity.N && (view instanceof tc9)) {
            tc9 tc9Var = (tc9) view;
            if (tc9Var.getUser() != null && tc9Var.getUser().contact) {
                contactsActivity.t0(tc9Var);
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        ContactsActivity contactsActivity = this.a;
        mv6 mv6Var = contactsActivity.d0;
        ArrayList arrayList = new ArrayList(mv6Var.m());
        for (int i2 = 0; i2 < mv6Var.m(); i2++) {
            arrayList.add((TLRPC.User) mv6Var.f(mv6Var.j(i2)));
        }
        j03 contactsController = contactsActivity.getContactsController();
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
            j38 notificationCenter = contactsController.getNotificationCenter();
            int i4 = pq7.A5;
            notificationCenter.k(2, 1);
            contactsController.getNotificationCenter().k(j38.N, new Object[0]);
            o51 o51Var = new o51(parentActivity, contactsActivity.getResourceProvider());
            o51Var.setTimer();
            o51Var.b.setText(xo6.G(hashMap.size(), "ContactsDeletedUndo", new Object[0]));
            u51 u51Var = new u51(contactsActivity.getResourceProvider(), parentActivity, true, true);
            u51Var.b = new ke2(contactsController, hashMap, (byte) 28);
            u51Var.c = new yz2(contactsController, arrayList, (byte) 2);
            o51Var.setButton(u51Var);
            w51.g(contactsActivity, o51Var, 5000).j();
        }
        contactsActivity.o0();
    }
}
