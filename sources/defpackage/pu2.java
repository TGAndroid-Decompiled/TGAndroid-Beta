package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ContactsActivity;
public final class pu2 implements b99, it7, ed {
    public final ContactsActivity a;

    public pu2(ContactsActivity contactsActivity) {
        this.a = contactsActivity;
    }

    @Override
    public final i5d S(View view, i5d i5dVar) {
        lr5 I0 = gl.I0(i5dVar, false);
        int i = I0.d;
        ContactsActivity contactsActivity = this.a;
        contactsActivity.l0 = i;
        eg0.g(contactsActivity.d, I0.b, i, a.getCurrentActionBarHeight(), contactsActivity.i0);
        contactsActivity.c0();
        contactsActivity.b0();
        return i5d.b;
    }

    @Override
    public final boolean e(int i, View view) {
        ContactsActivity contactsActivity = this.a;
        r99 adapter = contactsActivity.d.getAdapter();
        ru2 ru2Var = contactsActivity.b;
        if (adapter == ru2Var) {
            int S = ru2Var.S(i);
            int Q = contactsActivity.b.Q(i);
            w21 w21Var = w21.x;
            if (w21Var != null) {
                w21Var.b();
            }
            if (Q < 0 || S < 0) {
                return false;
            }
        }
        boolean z = contactsActivity.J;
        if (!z && !contactsActivity.K && (view instanceof mdc)) {
            contactsActivity.l0((mdc) view);
            return true;
        } else if (!z && !contactsActivity.K && (view instanceof hx8)) {
            hx8 hx8Var = (hx8) view;
            if (hx8Var.getUser() != null && hx8Var.getUser().contact) {
                contactsActivity.l0(hx8Var);
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
        ContactsActivity contactsActivity = this.a;
        ej6 ej6Var = contactsActivity.a0;
        ArrayList arrayList = new ArrayList(ej6Var.m());
        for (int i2 = 0; i2 < ej6Var.m(); i2++) {
            arrayList.add((TLRPC.User) ej6Var.f(ej6Var.j(i2)));
        }
        uv2 contactsController = contactsActivity.getContactsController();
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
            ep7 notificationCenter = contactsController.getNotificationCenter();
            int i4 = ce7.s5;
            notificationCenter.k(2, 1);
            contactsController.getNotificationCenter().k(ep7.N, new Object[0]);
            o21 o21Var = new o21(parentActivity, contactsActivity.getResourceProvider());
            o21Var.setTimer();
            o21Var.b.setText(sc6.G(hashMap.size(), "ContactsDeletedUndo", new Object[0]));
            u21 u21Var = new u21(contactsActivity.getResourceProvider(), parentActivity, true, true);
            u21Var.b = new la2(contactsController, hashMap, (byte) 28);
            u21Var.c = new iv2(contactsController, arrayList, (byte) 2);
            o21Var.setButton(u21Var);
            w21.g(contactsActivity, o21Var, 5000).j();
        }
        contactsActivity.g0();
    }
}
