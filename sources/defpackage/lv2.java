package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ContactsActivity;
public final class lv2 implements k99, st7, fe {
    public final ContactsActivity a;

    public lv2(ContactsActivity contactsActivity) {
        this.a = contactsActivity;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        gs5 H0 = hm.H0(t5dVar, false);
        int i = H0.d;
        ContactsActivity contactsActivity = this.a;
        contactsActivity.l0 = i;
        fh0.g(contactsActivity.d, H0.b, i, a.getCurrentActionBarHeight(), contactsActivity.i0);
        contactsActivity.e0();
        contactsActivity.d0();
        return t5d.b;
    }

    @Override
    public final boolean d(int i, View view) {
        ContactsActivity contactsActivity = this.a;
        aa9 adapter = contactsActivity.d.getAdapter();
        ov2 ov2Var = contactsActivity.b;
        if (adapter == ov2Var) {
            int S = ov2Var.S(i);
            int Q = contactsActivity.b.Q(i);
            v31 v31Var = v31.x;
            if (v31Var != null) {
                v31Var.b();
            }
            if (Q < 0 || S < 0) {
                return false;
            }
        }
        boolean z = contactsActivity.J;
        if (!z && !contactsActivity.K && (view instanceof xdc)) {
            contactsActivity.n0((xdc) view);
            return true;
        } else if (!z && !contactsActivity.K && (view instanceof rx8)) {
            rx8 rx8Var = (rx8) view;
            if (rx8Var.getUser() != null && rx8Var.getUser().contact) {
                contactsActivity.n0(rx8Var);
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
        ContactsActivity contactsActivity = this.a;
        zj6 zj6Var = contactsActivity.a0;
        ArrayList arrayList = new ArrayList(zj6Var.m());
        for (int i2 = 0; i2 < zj6Var.m(); i2++) {
            arrayList.add((TLRPC.User) zj6Var.f(zj6Var.j(i2)));
        }
        rw2 contactsController = contactsActivity.getContactsController();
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
            op7 notificationCenter = contactsController.getNotificationCenter();
            int i4 = ye7.t5;
            notificationCenter.k(2, 1);
            contactsController.getNotificationCenter().k(op7.N, new Object[0]);
            n31 n31Var = new n31(parentActivity, contactsActivity.getResourceProvider());
            n31Var.setTimer();
            n31Var.b.setText(nd6.G(hashMap.size(), "ContactsDeletedUndo", new Object[0]));
            t31 t31Var = new t31(contactsActivity.getResourceProvider(), parentActivity, true, true);
            t31Var.b = new hb2(contactsController, hashMap, (byte) 29);
            t31Var.c = new fw2(contactsController, arrayList, (byte) 2);
            n31Var.setButton(t31Var);
            v31.g(contactsActivity, n31Var, 5000).j();
        }
        contactsActivity.i0();
    }
}
