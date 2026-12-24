package defpackage;

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_deleteContacts;
import org.telegram.tlgen.TLMethod_payments_clearSavedInfo;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;
public final class dy8 implements vd {
    public final byte a;
    public final PrivacySettingsActivity b;

    public dy8(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                fy8 fy8Var = privacySettingsActivity.a;
                if (fy8Var != null && (i = privacySettingsActivity.s) >= 0) {
                    fy8Var.g(i);
                    return;
                }
                return;
            default:
                privacySettingsActivity.E0();
                return;
        }
    }

    @Override
    public final void u(de deVar, int i) {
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
                String M02 = wi6.M0(2131746388, "PrivacyPaymentsClearAlertTitle");
                de deVar2 = alertDialog$Builder.a;
                deVar2.S = M02;
                deVar2.U = wi6.M0(2131746390, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(wi6.M0(2131752055, "ClearButton"), new dy8(privacySettingsActivity, (byte) 1));
                alertDialog$Builder.g(wi6.M0(2131752564, "Cancel"), null);
                privacySettingsActivity.showDialog(deVar2);
                privacySettingsActivity.showDialog(deVar2);
                TextView textView = (TextView) deVar2.d(-1);
                if (textView != null) {
                    r1c.X(textView, p0c.k7, null);
                    return;
                }
                return;
            case 1:
                privacySettingsActivity.getClass();
                TLMethod_payments_clearSavedInfo tLMethod_payments_clearSavedInfo = new TLMethod_payments_clearSavedInfo();
                boolean[] zArr = privacySettingsActivity.a0;
                tLMethod_payments_clearSavedInfo.credentials = zArr[1];
                tLMethod_payments_clearSavedInfo.info = zArr[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(tLMethod_payments_clearSavedInfo, new eh2((byte) 0));
                if (zArr[0]) {
                    if (zArr[1]) {
                        M0 = wi6.M0(2131746386, "PrivacyPaymentsPaymentShippingCleared");
                    } else {
                        M0 = wi6.M0(2131746385, "PrivacyPaymentsShippingInfoCleared");
                    }
                } else if (zArr[1]) {
                    M0 = wi6.M0(2131746387, "PrivacyPaymentsPaymentInfoCleared");
                } else {
                    return;
                }
                j41.b0(privacySettingsActivity).Q(2131623982, 36, M0).j();
                return;
            case 2:
            case 3:
            default:
                de o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.j0 = false;
                if (privacySettingsActivity.T != privacySettingsActivity.U) {
                    znc userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.U;
                    userConfig.V = z;
                    privacySettingsActivity.T = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                yx2 contactsController = privacySettingsActivity.getContactsController();
                cy8 cy8Var = new cy8(privacySettingsActivity, (byte) 1);
                contactsController.K();
                TLMethod_contacts_deleteContacts tLMethod_contacts_deleteContacts = new TLMethod_contacts_deleteContacts();
                int size = contactsController.f0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tLMethod_contacts_deleteContacts.id.add(contactsController.getMessagesController().q1(((TLRPC.TL_contact) contactsController.f0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(tLMethod_contacts_deleteContacts, new km(contactsController, cy8Var, (byte) 26));
                return;
            case 4:
                privacySettingsActivity.getClass();
                cp6 cp6Var = new cp6();
                cy8 cy8Var2 = new cy8(privacySettingsActivity, (byte) 2);
                cp6Var.G = (byte) 3;
                cp6Var.a = 12;
                cp6Var.g0 = cy8Var2;
                privacySettingsActivity.presentFragment(cp6Var);
                return;
        }
    }
}
