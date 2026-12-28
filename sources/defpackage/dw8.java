package defpackage;

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;
public final class dw8 implements re {
    public final byte a;
    public final PrivacySettingsActivity b;

    public dw8(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                m82 m82Var = privacySettingsActivity.a;
                if (m82Var != null && (i = privacySettingsActivity.s) >= 0) {
                    m82Var.g(i);
                    return;
                }
                return;
            default:
                privacySettingsActivity.L0();
                return;
        }
    }

    @Override
    public final void u(ze zeVar, int i) {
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
                    tg4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = ki6.M0(2131746360, "PrivacyPaymentsClearAlertTitle");
                ze zeVar2 = alertDialog$Builder.a;
                zeVar2.V = M02;
                zeVar2.X = ki6.M0(2131746362, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(ki6.M0(2131752022, "ClearButton"), new dw8(privacySettingsActivity, (byte) 1));
                alertDialog$Builder.g(ki6.M0(2131752532, "Cancel"), null);
                privacySettingsActivity.showDialog(zeVar2);
                privacySettingsActivity.showDialog(zeVar2);
                TextView textView = (TextView) zeVar2.d(-1);
                if (textView != null) {
                    cke.X(textView, aje.k7, null);
                    return;
                }
                return;
            case 1:
                privacySettingsActivity.getClass();
                ?? tLMethod = new TLMethod();
                boolean[] zArr = privacySettingsActivity.d0;
                tLMethod.credentials = zArr[1];
                tLMethod.info = zArr[0];
                privacySettingsActivity.getUserConfig().y = null;
                privacySettingsActivity.getUserConfig().u(false);
                privacySettingsActivity.getConnectionsManager().sendRequest(tLMethod, new ag1((byte) 2));
                if (zArr[0]) {
                    if (zArr[1]) {
                        M0 = ki6.M0(2131746358, "PrivacyPaymentsPaymentShippingCleared");
                    } else {
                        M0 = ki6.M0(2131746357, "PrivacyPaymentsShippingInfoCleared");
                    }
                } else if (zArr[1]) {
                    M0 = ki6.M0(2131746359, "PrivacyPaymentsPaymentInfoCleared");
                } else {
                    return;
                }
                u41.b0(privacySettingsActivity).Q(2131623982, 36, M0).j();
                return;
            case 2:
            case 3:
            default:
                ze o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.m0 = false;
                if (privacySettingsActivity.W != privacySettingsActivity.X) {
                    b6f userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.X;
                    userConfig.Y = z;
                    privacySettingsActivity.W = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                hx2 contactsController = privacySettingsActivity.getContactsController();
                cw8 cw8Var = new cw8(privacySettingsActivity, (byte) 1);
                contactsController.K();
                ctd ctdVar = new ctd();
                int size = contactsController.i0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ctdVar.id.add(contactsController.getMessagesController().s1(((rxb) contactsController.i0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(ctdVar, new wm(contactsController, cw8Var, (byte) 26));
                return;
            case 4:
                privacySettingsActivity.getClass();
                po6 po6Var = new po6();
                cw8 cw8Var2 = new cw8(privacySettingsActivity, (byte) 2);
                po6Var.J = (byte) 3;
                po6Var.a = 12;
                po6Var.j0 = cw8Var2;
                privacySettingsActivity.presentFragment(po6Var);
                return;
        }
    }
}
