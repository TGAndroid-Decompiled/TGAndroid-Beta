package defpackage;

import android.app.Dialog;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class om6 implements Runnable {
    public final byte a = 1;
    public final sm6 b;
    public final TLRPC.TL_error c;
    public final String d;
    public final String e;
    public final TLObject f;

    public om6(sm6 sm6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = sm6Var;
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
        sm6 sm6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    sm6Var.s = password;
                    TwoStepVerificationActivity.f0(password);
                    sm6Var.n(str2, str);
                    return;
                }
                return;
            default:
                cp6 cp6Var = sm6Var.H;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                    i = ((e) cp6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new rm6(sm6Var, str2, str, (byte) 1), 8);
                    return;
                }
                cp6Var.H1(false, true);
                if (tLObject instanceof TLRPC.auth_Authorization) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cp6Var.getParentActivity());
                    alertDialog$Builder.j(wi6.M0(2131751727, null), new t64(sm6Var, tLObject, (byte) 24));
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    de deVar = alertDialog$Builder.a;
                    if (isEmpty) {
                        deVar.U = wi6.M0(2131742173, null);
                    } else {
                        deVar.U = wi6.M0(2131742178, null);
                    }
                    deVar.S = wi6.M0(2131743408, null);
                    Dialog showDialog = cp6Var.showDialog(deVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error != null) {
                    sm6Var.x = false;
                    if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error.text).intValue();
                        if (intValue < 60) {
                            G = wi6.G(intValue, "Seconds", new Object[0]);
                        } else {
                            G = wi6.G(intValue / 60, "Minutes", new Object[0]);
                        }
                        cp6Var.I1(wi6.M0(2131745660, null), wi6.a0("FloodWaitTime", null, 2131750637, G));
                        return;
                    }
                    cp6Var.I1(wi6.M0(2131745660, null), tL_error.text);
                    return;
                } else {
                    return;
                }
        }
    }

    public om6(sm6 sm6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = sm6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
