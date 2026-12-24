package defpackage;

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_contacts_deleteContacts;
import org.telegram.tlgen.TLMethod_payments_clearSavedInfo;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;
public final class u49 implements we {
    public final byte a;
    public final PrivacySettingsActivity b;

    public u49(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                w49 w49Var = privacySettingsActivity.a;
                if (w49Var != null && (i = privacySettingsActivity.s) >= 0) {
                    w49Var.g(i);
                    return;
                }
                return;
            default:
                privacySettingsActivity.L0();
                return;
        }
    }

    @Override
    public final void y(ef efVar, int i) {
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
                    tk4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = xo6.M0(2131746357, "PrivacyPaymentsClearAlertTitle");
                ef efVar2 = alertDialog$Builder.a;
                efVar2.V = M02;
                efVar2.X = xo6.M0(2131746359, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(xo6.M0(2131752022, "ClearButton"), new u49(privacySettingsActivity, (byte) 1));
                alertDialog$Builder.g(xo6.M0(2131752532, "Cancel"), null);
                privacySettingsActivity.showDialog(efVar2);
                privacySettingsActivity.showDialog(efVar2);
                TextView textView = (TextView) efVar2.d(-1);
                if (textView != null) {
                    n9c.X(textView, l8c.k7, null);
                    return;
                }
                return;
            case 1:
                privacySettingsActivity.getClass();
                TLMethod_payments_clearSavedInfo tLMethod_payments_clearSavedInfo = new TLMethod_payments_clearSavedInfo();
                boolean[] zArr = privacySettingsActivity.d0;
                tLMethod_payments_clearSavedInfo.credentials = zArr[1];
                tLMethod_payments_clearSavedInfo.info = zArr[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(tLMethod_payments_clearSavedInfo, new lj2((byte) 0));
                if (zArr[0]) {
                    if (zArr[1]) {
                        M0 = xo6.M0(2131746355, "PrivacyPaymentsPaymentShippingCleared");
                    } else {
                        M0 = xo6.M0(2131746354, "PrivacyPaymentsShippingInfoCleared");
                    }
                } else if (zArr[1]) {
                    M0 = xo6.M0(2131746356, "PrivacyPaymentsPaymentInfoCleared");
                } else {
                    return;
                }
                d61.b0(privacySettingsActivity).Q(2131623982, 36, M0).j();
                return;
            case 2:
            case 3:
            default:
                ef o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.m0 = false;
                if (privacySettingsActivity.W != privacySettingsActivity.X) {
                    hwc userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.X;
                    userConfig.Y = z;
                    privacySettingsActivity.W = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                j03 contactsController = privacySettingsActivity.getContactsController();
                t49 t49Var = new t49(privacySettingsActivity, (byte) 1);
                contactsController.K();
                TLMethod_contacts_deleteContacts tLMethod_contacts_deleteContacts = new TLMethod_contacts_deleteContacts();
                int size = contactsController.i0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tLMethod_contacts_deleteContacts.id.add(contactsController.getMessagesController().r1(((TLRPC.TL_contact) contactsController.i0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(tLMethod_contacts_deleteContacts, new ln(contactsController, t49Var, (byte) 26));
                return;
            case 4:
                privacySettingsActivity.getClass();
                ev6 ev6Var = new ev6();
                t49 t49Var2 = new t49(privacySettingsActivity, (byte) 2);
                ev6Var.J = (byte) 3;
                ev6Var.a = 12;
                ev6Var.j0 = t49Var2;
                privacySettingsActivity.presentFragment(ev6Var);
                return;
        }
    }
}
