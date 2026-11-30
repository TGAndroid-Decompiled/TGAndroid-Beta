package defpackage;

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;
public final class vp8 implements ed {
    public final byte a;
    public final PrivacySettingsActivity b;

    public vp8(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                yp8 yp8Var = privacySettingsActivity.a;
                if (yp8Var != null && (i = privacySettingsActivity.s) >= 0) {
                    yp8Var.g(i);
                    return;
                }
                return;
            default:
                privacySettingsActivity.C0();
                return;
        }
    }

    @Override
    public final void w(hd hdVar, int i) {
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
                    yc4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = sc6.M0(2131746515, "PrivacyPaymentsClearAlertTitle");
                hd hdVar2 = alertDialog$Builder.a;
                hdVar2.S = M02;
                hdVar2.U = sc6.M0(2131746517, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(sc6.M0(2131752056, "ClearButton"), new vp8(privacySettingsActivity, (byte) 1));
                alertDialog$Builder.g(sc6.M0(2131752562, "Cancel"), null);
                privacySettingsActivity.showDialog(hdVar2);
                privacySettingsActivity.showDialog(hdVar2);
                TextView textView = (TextView) hdVar2.c(-1);
                if (textView != null) {
                    nrb.X(textView, pqb.q7, null);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tL_payments_clearSavedInfo, new gf2((byte) 0));
                if (zArr[0]) {
                    if (zArr[1]) {
                        M0 = sc6.M0(2131746513, "PrivacyPaymentsPaymentShippingCleared");
                    } else {
                        M0 = sc6.M0(2131746512, "PrivacyPaymentsShippingInfoCleared");
                    }
                } else if (zArr[1]) {
                    M0 = sc6.M0(2131746514, "PrivacyPaymentsPaymentInfoCleared");
                } else {
                    return;
                }
                e31.b0(privacySettingsActivity).Q(2131623982, 36, M0).j();
                return;
            case 2:
            case 3:
            default:
                hd o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.j0 = false;
                if (privacySettingsActivity.T != privacySettingsActivity.U) {
                    pdc userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.U;
                    userConfig.V = z;
                    privacySettingsActivity.T = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                uv2 contactsController = privacySettingsActivity.getContactsController();
                tp8 tp8Var = new tp8(privacySettingsActivity, (byte) 1);
                contactsController.K();
                TLRPC.TL_contacts_deleteContacts tL_contacts_deleteContacts = new TLRPC.TL_contacts_deleteContacts();
                int size = contactsController.f0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tL_contacts_deleteContacts.id.add(contactsController.getMessagesController().o1(((TLRPC.TL_contact) contactsController.f0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(tL_contacts_deleteContacts, new pl(contactsController, tp8Var, (byte) 26));
                return;
            case 4:
                privacySettingsActivity.getClass();
                vi6 vi6Var = new vi6();
                tp8 tp8Var2 = new tp8(privacySettingsActivity, (byte) 2);
                vi6Var.G = (byte) 3;
                vi6Var.a = 12;
                vi6Var.e0 = tp8Var2;
                privacySettingsActivity.presentFragment(vi6Var);
                return;
        }
    }
}
