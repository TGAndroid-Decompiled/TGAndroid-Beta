package defpackage;

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;
public final class iw8 implements vd {
    public final byte a;
    public final PrivacySettingsActivity b;

    public iw8(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                jw8 jw8Var = privacySettingsActivity.a;
                if (jw8Var != null && (i = privacySettingsActivity.s) >= 0) {
                    jw8Var.g(i);
                    return;
                }
                return;
            default:
                privacySettingsActivity.E0();
                return;
        }
    }

    @Override
    public final void o(de deVar, int i) {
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
                    zf4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = fi6.M0(2131746438, "PrivacyPaymentsClearAlertTitle");
                de deVar2 = alertDialog$Builder.a;
                deVar2.S = M02;
                deVar2.U = fi6.M0(2131746440, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(fi6.M0(2131752058, "ClearButton"), new iw8(privacySettingsActivity, (byte) 1));
                alertDialog$Builder.g(fi6.M0(2131752564, "Cancel"), null);
                privacySettingsActivity.showDialog(deVar2);
                privacySettingsActivity.showDialog(deVar2);
                TextView textView = (TextView) deVar2.d(-1);
                if (textView != null) {
                    xyb.X(textView, vxb.k7, null);
                    return;
                }
                return;
            case 1:
                privacySettingsActivity.getClass();
                TLRPC.TL_payments_clearSavedInfo tL_payments_clearSavedInfo = new TLRPC.TL_payments_clearSavedInfo();
                boolean[] zArr = privacySettingsActivity.a0;
                tL_payments_clearSavedInfo.credentials = zArr[1];
                tL_payments_clearSavedInfo.info = zArr[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new eh2((byte) 0));
                if (zArr[0]) {
                    if (zArr[1]) {
                        M0 = fi6.M0(2131746436, "PrivacyPaymentsPaymentShippingCleared");
                    } else {
                        M0 = fi6.M0(2131746435, "PrivacyPaymentsShippingInfoCleared");
                    }
                } else if (zArr[1]) {
                    M0 = fi6.M0(2131746437, "PrivacyPaymentsPaymentInfoCleared");
                } else {
                    return;
                }
                m41.b0(privacySettingsActivity).Q(2131623982, 36, M0).j();
                return;
            case 2:
            case 3:
            default:
                de o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.j0 = false;
                if (privacySettingsActivity.T != privacySettingsActivity.U) {
                    wkc userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.U;
                    userConfig.V = z;
                    privacySettingsActivity.T = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                by2 contactsController = privacySettingsActivity.getContactsController();
                hw8 hw8Var = new hw8(privacySettingsActivity, (byte) 1);
                contactsController.K();
                TLRPC.TL_contacts_deleteContacts tL_contacts_deleteContacts = new TLRPC.TL_contacts_deleteContacts();
                int size = contactsController.f0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tL_contacts_deleteContacts.id.add(contactsController.getMessagesController().o1(((TLRPC.TL_contact) contactsController.f0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(tL_contacts_deleteContacts, new km(contactsController, hw8Var, (byte) 26));
                return;
            case 4:
                privacySettingsActivity.getClass();
                io6 io6Var = new io6();
                hw8 hw8Var2 = new hw8(privacySettingsActivity, (byte) 2);
                io6Var.G = (byte) 3;
                io6Var.a = 12;
                io6Var.g0 = hw8Var2;
                privacySettingsActivity.presentFragment(io6Var);
                return;
        }
    }
}
