package defpackage;

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;
public final class dr8 implements fd {
    public final byte a;
    public final PrivacySettingsActivity b;

    public dr8(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                gr8 gr8Var = privacySettingsActivity.a;
                if (gr8Var != null && (i = privacySettingsActivity.s) >= 0) {
                    gr8Var.g(i);
                    return;
                }
                return;
            default:
                privacySettingsActivity.C0();
                return;
        }
    }

    @Override
    public final void u(id idVar, int i) {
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
                    ed4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = xd6.M0(2131746515, "PrivacyPaymentsClearAlertTitle");
                id idVar2 = alertDialog$Builder.a;
                idVar2.S = M02;
                idVar2.U = xd6.M0(2131746517, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(xd6.M0(2131752056, "ClearButton"), new dr8(privacySettingsActivity, (byte) 1));
                alertDialog$Builder.g(xd6.M0(2131752562, "Cancel"), null);
                privacySettingsActivity.showDialog(idVar2);
                privacySettingsActivity.showDialog(idVar2);
                TextView textView = (TextView) idVar2.c(-1);
                if (textView != null) {
                    vsb.X(textView, xrb.q7, null);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new hf2((byte) 0));
                if (zArr[0]) {
                    if (zArr[1]) {
                        M0 = xd6.M0(2131746513, "PrivacyPaymentsPaymentShippingCleared");
                    } else {
                        M0 = xd6.M0(2131746512, "PrivacyPaymentsShippingInfoCleared");
                    }
                } else if (zArr[1]) {
                    M0 = xd6.M0(2131746514, "PrivacyPaymentsPaymentInfoCleared");
                } else {
                    return;
                }
                e31.b0(privacySettingsActivity).Q(2131623982, 36, M0).j();
                return;
            case 2:
            case 3:
            default:
                id o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.j0 = false;
                if (privacySettingsActivity.T != privacySettingsActivity.U) {
                    wec userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.U;
                    userConfig.V = z;
                    privacySettingsActivity.T = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                wv2 contactsController = privacySettingsActivity.getContactsController();
                br8 br8Var = new br8(privacySettingsActivity, (byte) 1);
                contactsController.K();
                TLRPC.TL_contacts_deleteContacts tL_contacts_deleteContacts = new TLRPC.TL_contacts_deleteContacts();
                int size = contactsController.f0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tL_contacts_deleteContacts.id.add(contactsController.getMessagesController().o1(((TLRPC.TL_contact) contactsController.f0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(tL_contacts_deleteContacts, new ql(contactsController, br8Var, (byte) 26));
                return;
            case 4:
                privacySettingsActivity.getClass();
                ak6 ak6Var = new ak6();
                br8 br8Var2 = new br8(privacySettingsActivity, (byte) 2);
                ak6Var.G = (byte) 3;
                ak6Var.a = 12;
                ak6Var.e0 = br8Var2;
                privacySettingsActivity.presentFragment(ak6Var);
                return;
        }
    }
}
