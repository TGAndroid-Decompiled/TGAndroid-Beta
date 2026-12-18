package defpackage;

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;
public final class g39 implements wd {
    public final byte a;
    public final PrivacySettingsActivity b;

    public g39(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                i39 i39Var = privacySettingsActivity.a;
                if (i39Var != null && (i = privacySettingsActivity.s) >= 0) {
                    i39Var.g(i);
                    return;
                }
                return;
            default:
                privacySettingsActivity.L0();
                return;
        }
    }

    @Override
    public final void p(ee eeVar, int i) {
        String M0;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 0:
                privacySettingsActivity.getClass();
                try {
                    Dialog dialog = privacySettingsActivity.visibleDialog;
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = on6.M0(2131746402, "PrivacyPaymentsClearAlertTitle");
                ee eeVar2 = alertDialog$Builder.a;
                eeVar2.V = M02;
                eeVar2.X = on6.M0(2131746404, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(on6.M0(2131752058, "ClearButton"), new g39(privacySettingsActivity, (byte) 1));
                alertDialog$Builder.g(on6.M0(2131752564, "Cancel"), null);
                privacySettingsActivity.showDialog(eeVar2);
                privacySettingsActivity.showDialog(eeVar2);
                TextView textView = (TextView) eeVar2.d(-1);
                if (textView != null) {
                    m7c.X(textView, j6c.k7, null);
                    return;
                }
                return;
            case 1:
                privacySettingsActivity.getClass();
                TLRPC.TL_payments_clearSavedInfo tL_payments_clearSavedInfo = new TLRPC.TL_payments_clearSavedInfo();
                boolean[] zArr = privacySettingsActivity.d0;
                tL_payments_clearSavedInfo.credentials = zArr[1];
                tL_payments_clearSavedInfo.info = zArr[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new hi2((byte) 0));
                if (zArr[0]) {
                    if (zArr[1]) {
                        M0 = on6.M0(2131746400, "PrivacyPaymentsPaymentShippingCleared");
                    } else {
                        M0 = on6.M0(2131746399, "PrivacyPaymentsShippingInfoCleared");
                    }
                } else if (zArr[1]) {
                    M0 = on6.M0(2131746401, "PrivacyPaymentsPaymentInfoCleared");
                } else {
                    return;
                }
                d51.b0(privacySettingsActivity).Q(2131623982, 36, M0).j();
                return;
            case 2:
            case 3:
            default:
                ee o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.m0 = false;
                if (privacySettingsActivity.W != privacySettingsActivity.X) {
                    ztc userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.X;
                    userConfig.Y = z;
                    privacySettingsActivity.W = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                gz2 contactsController = privacySettingsActivity.getContactsController();
                f39 f39Var = new f39(privacySettingsActivity, (byte) 1);
                contactsController.K();
                TLRPC.TL_contacts_deleteContacts tL_contacts_deleteContacts = new TLRPC.TL_contacts_deleteContacts();
                int size = contactsController.i0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tL_contacts_deleteContacts.id.add(contactsController.getMessagesController().o1(((TLRPC.TL_contact) contactsController.i0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(tL_contacts_deleteContacts, new lm(contactsController, f39Var, (byte) 26));
                return;
            case 4:
                privacySettingsActivity.getClass();
                ut6 ut6Var = new ut6();
                f39 f39Var2 = new f39(privacySettingsActivity, (byte) 2);
                ut6Var.J = (byte) 3;
                ut6Var.a = 12;
                ut6Var.j0 = f39Var2;
                privacySettingsActivity.presentFragment(ut6Var);
                return;
        }
    }
}
