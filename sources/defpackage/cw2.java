package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ContactsActivity;
public final class cw2 implements jd9, ux7, nd {
    public final ContactsActivity a;

    public cw2(ContactsActivity contactsActivity) {
        this.a = contactsActivity;
    }

    @Override
    public final tad A0(View view, tad tadVar) {
        nu5 I0 = pl.I0(tadVar, false);
        int i = I0.d;
        ContactsActivity contactsActivity = this.a;
        contactsActivity.l0 = i;
        dh0.i(contactsActivity.d, I0.b, i, a.getCurrentActionBarHeight(), contactsActivity.i0);
        contactsActivity.d0();
        contactsActivity.c0();
        return tad.b;
    }

    @Override
    public final boolean c(int i, View view) {
        ContactsActivity contactsActivity = this.a;
        yd9 adapter = contactsActivity.d.getAdapter();
        fw2 fw2Var = contactsActivity.b;
        if (adapter == fw2Var) {
            int S = fw2Var.S(i);
            int Q = contactsActivity.b.Q(i);
            u31 u31Var = u31.x;
            if (u31Var != null) {
                u31Var.b();
            }
            if (Q < 0 || S < 0) {
                return false;
            }
        }
        boolean z = contactsActivity.J;
        if (!z && !contactsActivity.K && (view instanceof kic)) {
            contactsActivity.m0((kic) view);
            return true;
        } else if (!z && !contactsActivity.K && (view instanceof t19)) {
            t19 t19Var = (t19) view;
            if (t19Var.getUser() != null && t19Var.getUser().contact) {
                contactsActivity.m0(t19Var);
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        ContactsActivity contactsActivity = this.a;
        lm6 lm6Var = contactsActivity.a0;
        ArrayList arrayList = new ArrayList(lm6Var.m());
        for (int i2 = 0; i2 < lm6Var.m(); i2++) {
            arrayList.add((TLRPC.User) lm6Var.f(lm6Var.j(i2)));
        }
        ix2 contactsController = contactsActivity.getContactsController();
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
            rt7 notificationCenter = contactsController.getNotificationCenter();
            int i4 = kh7.u5;
            notificationCenter.k(2, 1);
            contactsController.getNotificationCenter().k(rt7.N, new Object[0]);
            m31 m31Var = new m31(parentActivity, contactsActivity.getResourceProvider());
            m31Var.setTimer();
            m31Var.b.setText(ag6.G(hashMap.size(), "ContactsDeletedUndo", new Object[0]));
            s31 s31Var = new s31(contactsActivity.getResourceProvider(), parentActivity, true, true);
            s31Var.b = new xb2(contactsController, hashMap, (byte) 27);
            s31Var.c = new ww2(contactsController, arrayList, (byte) 2);
            m31Var.setButton(s31Var);
            u31.g(contactsActivity, m31Var, 5000).j();
        }
        contactsActivity.h0();
    }
}
