package defpackage;

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;
public final class hs8 implements ed {
    public final byte a;
    public final PrivacySettingsActivity b;

    public hs8(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                js8 js8Var = privacySettingsActivity.a;
                if (js8Var != null && (i = privacySettingsActivity.s) >= 0) {
                    js8Var.g(i);
                    return;
                }
                return;
            default:
                privacySettingsActivity.C0();
                return;
        }
    }

    @Override
    public final void r(hd hdVar, int i) {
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
                    ae4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = ve6.M0(2131746515, "PrivacyPaymentsClearAlertTitle");
                hd hdVar2 = alertDialog$Builder.a;
                hdVar2.S = M02;
                hdVar2.U = ve6.M0(2131746517, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(ve6.M0(2131752056, "ClearButton"), new hs8(privacySettingsActivity, (byte) 1));
                alertDialog$Builder.g(ve6.M0(2131752562, "Cancel"), null);
                privacySettingsActivity.showDialog(hdVar2);
                privacySettingsActivity.showDialog(hdVar2);
                TextView textView = (TextView) hdVar2.c(-1);
                if (textView != null) {
                    aub.X(textView, ctb.q7, null);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new ag2((byte) 0));
                if (zArr[0]) {
                    if (zArr[1]) {
                        M0 = ve6.M0(2131746513, "PrivacyPaymentsPaymentShippingCleared");
                    } else {
                        M0 = ve6.M0(2131746512, "PrivacyPaymentsShippingInfoCleared");
                    }
                } else if (zArr[1]) {
                    M0 = ve6.M0(2131746514, "PrivacyPaymentsPaymentInfoCleared");
                } else {
                    return;
                }
                p31.b0(privacySettingsActivity).Q(2131623982, 36, M0).j();
                return;
            case 2:
            case 3:
            default:
                hd o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.j0 = false;
                if (privacySettingsActivity.T != privacySettingsActivity.U) {
                    bgc userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.U;
                    userConfig.V = z;
                    privacySettingsActivity.T = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                pw2 contactsController = privacySettingsActivity.getContactsController();
                fs8 fs8Var = new fs8(privacySettingsActivity, (byte) 1);
                contactsController.K();
                TLRPC.TL_contacts_deleteContacts tL_contacts_deleteContacts = new TLRPC.TL_contacts_deleteContacts();
                int size = contactsController.f0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tL_contacts_deleteContacts.id.add(contactsController.getMessagesController().o1(((TLRPC.TL_contact) contactsController.f0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(tL_contacts_deleteContacts, new pl(contactsController, fs8Var, (byte) 26));
                return;
            case 4:
                privacySettingsActivity.getClass();
                yk6 yk6Var = new yk6();
                fs8 fs8Var2 = new fs8(privacySettingsActivity, (byte) 2);
                yk6Var.G = (byte) 3;
                yk6Var.a = 12;
                yk6Var.e0 = fs8Var2;
                privacySettingsActivity.presentFragment(yk6Var);
                return;
        }
    }
}
