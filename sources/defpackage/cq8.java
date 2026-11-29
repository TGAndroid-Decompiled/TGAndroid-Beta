package defpackage;

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;
public final class cq8 implements fe {
    public final byte a;
    public final PrivacySettingsActivity b;

    public cq8(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                fq8 fq8Var = privacySettingsActivity.a;
                if (fq8Var != null && (i = privacySettingsActivity.s) >= 0) {
                    fq8Var.g(i);
                    return;
                }
                return;
            default:
                privacySettingsActivity.D0();
                return;
        }
    }

    @Override
    public final void v(ie ieVar, int i) {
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
                    fd4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = nd6.M0(2131746491, "PrivacyPaymentsClearAlertTitle");
                ie ieVar2 = alertDialog$Builder.a;
                ieVar2.S = M02;
                ieVar2.U = nd6.M0(2131746493, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(nd6.M0(2131752032, "ClearButton"), new cq8(privacySettingsActivity, (byte) 1));
                alertDialog$Builder.g(nd6.M0(2131752538, "Cancel"), null);
                privacySettingsActivity.showDialog(ieVar2);
                privacySettingsActivity.showDialog(ieVar2);
                TextView textView = (TextView) ieVar2.c(-1);
                if (textView != null) {
                    asb.X(textView, brb.q7, null);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new dg2((byte) 0));
                if (zArr[0]) {
                    if (zArr[1]) {
                        M0 = nd6.M0(2131746489, "PrivacyPaymentsPaymentShippingCleared");
                    } else {
                        M0 = nd6.M0(2131746488, "PrivacyPaymentsShippingInfoCleared");
                    }
                } else if (zArr[1]) {
                    M0 = nd6.M0(2131746490, "PrivacyPaymentsPaymentInfoCleared");
                } else {
                    return;
                }
                d41.b0(privacySettingsActivity).Q(2131623982, 36, M0).j();
                return;
            case 2:
            case 3:
            default:
                ie o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.j0 = false;
                if (privacySettingsActivity.T != privacySettingsActivity.U) {
                    aec userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.U;
                    userConfig.V = z;
                    privacySettingsActivity.T = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                rw2 contactsController = privacySettingsActivity.getContactsController();
                bq8 bq8Var = new bq8(privacySettingsActivity, (byte) 1);
                contactsController.K();
                TLRPC.TL_contacts_deleteContacts tL_contacts_deleteContacts = new TLRPC.TL_contacts_deleteContacts();
                int size = contactsController.f0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tL_contacts_deleteContacts.id.add(contactsController.getMessagesController().p1(((TLRPC.TL_contact) contactsController.f0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(tL_contacts_deleteContacts, new qm(contactsController, bq8Var, (byte) 26));
                return;
            case 4:
                privacySettingsActivity.getClass();
                rj6 rj6Var = new rj6();
                bq8 bq8Var2 = new bq8(privacySettingsActivity, (byte) 2);
                rj6Var.G = (byte) 3;
                rj6Var.a = 12;
                rj6Var.e0 = bq8Var2;
                privacySettingsActivity.presentFragment(rj6Var);
                return;
        }
    }
}
