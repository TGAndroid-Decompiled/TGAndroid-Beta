package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ContactsActivity;
public final class jv2 implements gb9, rv7, ed {
    public final ContactsActivity a;

    public jv2(ContactsActivity contactsActivity) {
        this.a = contactsActivity;
    }

    @Override
    public final boolean c(int i, View view) {
        ContactsActivity contactsActivity = this.a;
        yb9 adapter = contactsActivity.d.getAdapter();
        mv2 mv2Var = contactsActivity.b;
        if (adapter == mv2Var) {
            int S = mv2Var.S(i);
            int Q = contactsActivity.b.Q(i);
            h31 h31Var = h31.x;
            if (h31Var != null) {
                h31Var.b();
            }
            if (Q < 0 || S < 0) {
                return false;
            }
        }
        boolean z = contactsActivity.J;
        if (!z && !contactsActivity.K && (view instanceof vfc)) {
            contactsActivity.m0((vfc) view);
            return true;
        } else if (!z && !contactsActivity.K && (view instanceof qz8)) {
            qz8 qz8Var = (qz8) view;
            if (qz8Var.getUser() != null && qz8Var.getUser().contact) {
                contactsActivity.m0(qz8Var);
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final b8d q0(View view, b8d b8dVar) {
        kt5 I0 = gl.I0(b8dVar, false);
        int i = I0.d;
        ContactsActivity contactsActivity = this.a;
        contactsActivity.l0 = i;
        pg0.i(contactsActivity.d, I0.b, i, a.getCurrentActionBarHeight(), contactsActivity.i0);
        contactsActivity.d0();
        contactsActivity.c0();
        return b8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        ContactsActivity contactsActivity = this.a;
        fl6 fl6Var = contactsActivity.a0;
        ArrayList arrayList = new ArrayList(fl6Var.m());
        for (int i2 = 0; i2 < fl6Var.m(); i2++) {
            arrayList.add((TLRPC.User) fl6Var.f(fl6Var.j(i2)));
        }
        pw2 contactsController = contactsActivity.getContactsController();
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
            kr7 notificationCenter = contactsController.getNotificationCenter();
            int i4 = fg7.s5;
            notificationCenter.k(2, 1);
            contactsController.getNotificationCenter().k(kr7.N, new Object[0]);
            z21 z21Var = new z21(parentActivity, contactsActivity.getResourceProvider());
            z21Var.setTimer();
            z21Var.b.setText(ue6.G(hashMap.size(), "ContactsDeletedUndo", new Object[0]));
            f31 f31Var = new f31(contactsActivity.getResourceProvider(), parentActivity, true, true);
            f31Var.b = new kb2(contactsController, hashMap, (byte) 27);
            f31Var.c = new dw2(contactsController, arrayList, (byte) 2);
            z21Var.setButton(f31Var);
            h31.g(contactsActivity, z21Var, 5000).j();
        }
        contactsActivity.h0();
    }
}
