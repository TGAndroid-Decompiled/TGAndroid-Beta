package defpackage;

import android.app.Dialog;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class gr6 implements Runnable {
    public final byte a = 1;
    public final kr6 b;
    public final TLRPC.TL_error c;
    public final String d;
    public final String e;
    public final TLObject f;

    public gr6(kr6 kr6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = kr6Var;
        this.c = tL_error;
        this.d = str;
        this.e = str2;
        this.f = tLObject;
    }

    @Override
    public final void run() {
        String G;
        int i;
        byte b = this.a;
        TLObject tLObject = this.f;
        String str = this.e;
        String str2 = this.d;
        TLRPC.TL_error tL_error = this.c;
        kr6 kr6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    kr6Var.s = password;
                    TwoStepVerificationActivity.m0(password);
                    kr6Var.n(str2, str);
                    return;
                }
                return;
            default:
                ut6 ut6Var = kr6Var.K;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) ut6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new jr6(kr6Var, str2, str, (byte) 1), 8);
                    return;
                }
                ut6Var.G1(false, true);
                if (tLObject instanceof TLRPC.auth_Authorization) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ut6Var.getParentActivity());
                    alertDialog$Builder.j(on6.M0(2131751730, null), new p34(kr6Var, tLObject, (byte) 26));
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    ee eeVar = alertDialog$Builder.a;
                    if (isEmpty) {
                        eeVar.X = on6.M0(2131742218, null);
                    } else {
                        eeVar.X = on6.M0(2131742223, null);
                    }
                    eeVar.V = on6.M0(2131743453, null);
                    Dialog showDialog = ut6Var.showDialog(eeVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error != null) {
                    kr6Var.x = false;
                    if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error.text).intValue();
                        if (intValue < 60) {
                            G = on6.G(intValue, "Seconds", new Object[0]);
                        } else {
                            G = on6.G(intValue / 60, "Minutes", new Object[0]);
                        }
                        ut6Var.H1(on6.M0(2131745674, null), on6.a0("FloodWaitTime", null, 2131750640, G));
                        return;
                    }
                    ut6Var.H1(on6.M0(2131745674, null), tL_error.text);
                    return;
                } else {
                    return;
                }
        }
    }

    public gr6(kr6 kr6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = kr6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
