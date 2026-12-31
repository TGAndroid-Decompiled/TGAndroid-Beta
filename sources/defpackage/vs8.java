package defpackage;

import android.app.Dialog;
import android.widget.TextView;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PrivacySettingsActivity;
public final class vs8 implements te {
    public final byte a;
    public final PrivacySettingsActivity b;

    public vs8(PrivacySettingsActivity privacySettingsActivity, byte b) {
        this.a = b;
        this.b = privacySettingsActivity;
    }

    public final void a() {
        int i;
        byte b = this.a;
        PrivacySettingsActivity privacySettingsActivity = this.b;
        switch (b) {
            case 2:
                st stVar = privacySettingsActivity.a;
                if (stVar != null && (i = privacySettingsActivity.s) >= 0) {
                    stVar.g(i);
                    return;
                }
                return;
            default:
                privacySettingsActivity.L0();
                return;
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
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
                    qe4.g(e, true);
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(privacySettingsActivity.getParentActivity());
                String M02 = rf6.M0(2131746327, "PrivacyPaymentsClearAlertTitle");
                bf bfVar2 = alertDialog$Builder.a;
                bfVar2.V = M02;
                bfVar2.X = rf6.M0(2131746329, "PrivacyPaymentsClearAlert");
                alertDialog$Builder.j(rf6.M0(2131752022, "ClearButton"), new vs8(privacySettingsActivity, (byte) 1));
                alertDialog$Builder.g(rf6.M0(2131752532, "Cancel"), null);
                privacySettingsActivity.showDialog(bfVar2);
                privacySettingsActivity.showDialog(bfVar2);
                TextView textView = (TextView) bfVar2.d(-1);
                if (textView != null) {
                    bwe.X(textView, ave.k7, null);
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
                privacySettingsActivity.getConnectionsManager().sendRequest(tLMethod, new mf1((byte) 2));
                if (zArr[0]) {
                    if (zArr[1]) {
                        M0 = rf6.M0(2131746325, "PrivacyPaymentsPaymentShippingCleared");
                    } else {
                        M0 = rf6.M0(2131746324, "PrivacyPaymentsShippingInfoCleared");
                    }
                } else if (zArr[1]) {
                    M0 = rf6.M0(2131746326, "PrivacyPaymentsPaymentInfoCleared");
                } else {
                    return;
                }
                j41.b0(privacySettingsActivity).Q(2131623982, 36, M0).j();
                return;
            case 2:
            case 3:
            default:
                bf o = new AlertDialog$Builder(3, null, privacySettingsActivity.getParentActivity()).o();
                privacySettingsActivity.c = o;
                o.m0 = false;
                if (privacySettingsActivity.W != privacySettingsActivity.X) {
                    zhf userConfig = privacySettingsActivity.getUserConfig();
                    boolean z = privacySettingsActivity.X;
                    userConfig.Y = z;
                    privacySettingsActivity.W = z;
                    privacySettingsActivity.getUserConfig().u(false);
                }
                uv2 contactsController = privacySettingsActivity.getContactsController();
                us8 us8Var = new us8(privacySettingsActivity, (byte) 1);
                contactsController.K();
                z4e z4eVar = new z4e();
                int size = contactsController.i0.size();
                for (int i2 = 0; i2 < size; i2++) {
                    z4eVar.id.add(contactsController.getMessagesController().s1(((jub) contactsController.i0.get(i2)).user_id));
                }
                contactsController.getConnectionsManager().sendRequest(z4eVar, new ym(contactsController, us8Var, (byte) 26));
                return;
            case 4:
                privacySettingsActivity.getClass();
                tl6 tl6Var = new tl6();
                us8 us8Var2 = new us8(privacySettingsActivity, (byte) 2);
                tl6Var.J = (byte) 3;
                tl6Var.a = 12;
                tl6Var.j0 = us8Var2;
                privacySettingsActivity.presentFragment(tl6Var);
                return;
        }
    }
}
