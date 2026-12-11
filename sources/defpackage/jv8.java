package defpackage;

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;
public final class jv8 implements ud {
    public final byte a;
    public final PrivacySettingsActivity b;

    public jv8(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                kv8 kv8Var = privacySettingsActivity.a;
                if (kv8Var != null && (i = privacySettingsActivity.s) >= 0) {
                    kv8Var.g(i);
                    return;
                }
                return;
            default:
                privacySettingsActivity.E0();
                return;
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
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
                    lf4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = jh6.M0(2131746454, "PrivacyPaymentsClearAlertTitle");
                ce ceVar2 = alertDialog$Builder.a;
                ceVar2.S = M02;
                ceVar2.U = jh6.M0(2131746456, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(jh6.M0(2131752058, "ClearButton"), new jv8(privacySettingsActivity, (byte) 1));
                alertDialog$Builder.g(jh6.M0(2131752564, "Cancel"), null);
                privacySettingsActivity.showDialog(ceVar2);
                privacySettingsActivity.showDialog(ceVar2);
                TextView textView = (TextView) ceVar2.d(-1);
                if (textView != null) {
                    hxb.X(textView, jwb.q7, null);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new vg2((byte) 0));
                if (zArr[0]) {
                    if (zArr[1]) {
                        M0 = jh6.M0(2131746452, "PrivacyPaymentsPaymentShippingCleared");
                    } else {
                        M0 = jh6.M0(2131746451, "PrivacyPaymentsShippingInfoCleared");
                    }
                } else if (zArr[1]) {
                    M0 = jh6.M0(2131746453, "PrivacyPaymentsPaymentInfoCleared");
                } else {
                    return;
                }
                m41.b0(privacySettingsActivity).Q(2131623982, 36, M0).j();
                return;
            case 2:
            case 3:
            default:
                ce o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.j0 = false;
                if (privacySettingsActivity.T != privacySettingsActivity.U) {
                    djc userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.U;
                    userConfig.V = z;
                    privacySettingsActivity.T = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                px2 contactsController = privacySettingsActivity.getContactsController();
                iv8 iv8Var = new iv8(privacySettingsActivity, (byte) 1);
                contactsController.K();
                TLRPC.TL_contacts_deleteContacts tL_contacts_deleteContacts = new TLRPC.TL_contacts_deleteContacts();
                int size = contactsController.f0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tL_contacts_deleteContacts.id.add(contactsController.getMessagesController().o1(((TLRPC.TL_contact) contactsController.f0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(tL_contacts_deleteContacts, new jm(contactsController, iv8Var, (byte) 26));
                return;
            case 4:
                privacySettingsActivity.getClass();
                nn6 nn6Var = new nn6();
                iv8 iv8Var2 = new iv8(privacySettingsActivity, (byte) 2);
                nn6Var.G = (byte) 3;
                nn6Var.a = 12;
                nn6Var.g0 = iv8Var2;
                privacySettingsActivity.presentFragment(nn6Var);
                return;
        }
    }
}
