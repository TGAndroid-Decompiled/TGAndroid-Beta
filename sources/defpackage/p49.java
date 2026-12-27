package defpackage;

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;
public final class p49 implements ve {
    public final byte a;
    public final PrivacySettingsActivity b;

    public p49(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                r49 r49Var = privacySettingsActivity.a;
                if (r49Var != null && (i = privacySettingsActivity.s) >= 0) {
                    r49Var.g(i);
                    return;
                }
                return;
            default:
                privacySettingsActivity.L0();
                return;
        }
    }

    @Override
    public final void o(df dfVar, int i) {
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
                    mk4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = qo6.M0(2131746360, "PrivacyPaymentsClearAlertTitle");
                df dfVar2 = alertDialog$Builder.a;
                dfVar2.V = M02;
                dfVar2.X = qo6.M0(2131746362, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(qo6.M0(2131752022, "ClearButton"), new p49(privacySettingsActivity, (byte) 1));
                alertDialog$Builder.g(qo6.M0(2131752532, "Cancel"), null);
                privacySettingsActivity.showDialog(dfVar2);
                privacySettingsActivity.showDialog(dfVar2);
                TextView textView = (TextView) dfVar2.d(-1);
                if (textView != null) {
                    qsd.X(textView, ord.k7, null);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tLMethod, new cj2((byte) 0));
                if (zArr[0]) {
                    if (zArr[1]) {
                        M0 = qo6.M0(2131746358, "PrivacyPaymentsPaymentShippingCleared");
                    } else {
                        M0 = qo6.M0(2131746357, "PrivacyPaymentsShippingInfoCleared");
                    }
                } else if (zArr[1]) {
                    M0 = qo6.M0(2131746359, "PrivacyPaymentsPaymentInfoCleared");
                } else {
                    return;
                }
                x51.b0(privacySettingsActivity).Q(2131623982, 36, M0).j();
                return;
            case 2:
            case 3:
            default:
                df o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.m0 = false;
                if (privacySettingsActivity.W != privacySettingsActivity.X) {
                    mfe userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.X;
                    userConfig.Y = z;
                    privacySettingsActivity.W = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                b03 contactsController = privacySettingsActivity.getContactsController();
                o49 o49Var = new o49(privacySettingsActivity, (byte) 1);
                contactsController.K();
                z0d z0dVar = new z0d();
                int size = contactsController.i0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    z0dVar.id.add(contactsController.getMessagesController().s1(((TLRPC.TL_contact) contactsController.i0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(z0dVar, new jn(contactsController, o49Var, (byte) 26));
                return;
            case 4:
                privacySettingsActivity.getClass();
                xu6 xu6Var = new xu6();
                o49 o49Var2 = new o49(privacySettingsActivity, (byte) 2);
                xu6Var.J = (byte) 3;
                xu6Var.a = 12;
                xu6Var.j0 = o49Var2;
                privacySettingsActivity.presentFragment(xu6Var);
                return;
        }
    }
}
