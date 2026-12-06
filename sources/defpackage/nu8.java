package defpackage;

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;
public final class nu8 implements td {
    public final byte a;
    public final PrivacySettingsActivity b;

    public nu8(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                ou8 ou8Var = privacySettingsActivity.a;
                if (ou8Var != null && (i = privacySettingsActivity.s) >= 0) {
                    ou8Var.g(i);
                    return;
                }
                return;
            default:
                privacySettingsActivity.D0();
                return;
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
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
                    if4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = fg6.M0(2131746471, "PrivacyPaymentsClearAlertTitle");
                wd wdVar2 = alertDialog$Builder.a;
                wdVar2.S = M02;
                wdVar2.U = fg6.M0(2131746473, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(fg6.M0(2131752057, "ClearButton"), new nu8(privacySettingsActivity, (byte) 1));
                alertDialog$Builder.g(fg6.M0(2131752563, "Cancel"), null);
                privacySettingsActivity.showDialog(wdVar2);
                privacySettingsActivity.showDialog(wdVar2);
                TextView textView = (TextView) wdVar2.f(-1);
                if (textView != null) {
                    qwb.X(textView, svb.q7, null);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new sg2((byte) 0));
                if (zArr[0]) {
                    if (zArr[1]) {
                        M0 = fg6.M0(2131746469, "PrivacyPaymentsPaymentShippingCleared");
                    } else {
                        M0 = fg6.M0(2131746468, "PrivacyPaymentsShippingInfoCleared");
                    }
                } else if (zArr[1]) {
                    M0 = fg6.M0(2131746470, "PrivacyPaymentsPaymentInfoCleared");
                } else {
                    return;
                }
                h41.b0(privacySettingsActivity).Q(2131623982, 36, M0).j();
                return;
            case 2:
            case 3:
            default:
                wd o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.j0 = false;
                if (privacySettingsActivity.T != privacySettingsActivity.U) {
                    uic userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.U;
                    userConfig.V = z;
                    privacySettingsActivity.T = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                nx2 contactsController = privacySettingsActivity.getContactsController();
                mu8 mu8Var = new mu8(privacySettingsActivity, (byte) 1);
                contactsController.K();
                TLRPC.TL_contacts_deleteContacts tL_contacts_deleteContacts = new TLRPC.TL_contacts_deleteContacts();
                int size = contactsController.f0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tL_contacts_deleteContacts.id.add(contactsController.getMessagesController().o1(((TLRPC.TL_contact) contactsController.f0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(tL_contacts_deleteContacts, new dm(contactsController, mu8Var, (byte) 26));
                return;
            case 4:
                privacySettingsActivity.getClass();
                im6 im6Var = new im6();
                mu8 mu8Var2 = new mu8(privacySettingsActivity, (byte) 2);
                im6Var.G = (byte) 3;
                im6Var.a = 12;
                im6Var.e0 = mu8Var2;
                privacySettingsActivity.presentFragment(im6Var);
                return;
        }
    }
}
