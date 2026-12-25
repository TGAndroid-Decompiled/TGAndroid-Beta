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
public final class os6 implements Runnable {
    public final byte a = 1;
    public final ss6 b;
    public final TLRPC.TL_error c;
    public final String d;
    public final String e;
    public final TLObject f;

    public os6(ss6 ss6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = ss6Var;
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
        ss6 ss6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    ss6Var.s = password;
                    TwoStepVerificationActivity.m0(password);
                    ss6Var.n(str2, str);
                    return;
                }
                return;
            default:
                bv6 bv6Var = ss6Var.K;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    TLMethod_account_getPassword tLMethod_account_getPassword = new TLMethod_account_getPassword();
                    i = ((e) bv6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_account_getPassword, new rs6(ss6Var, str2, str, (byte) 1), 8);
                    return;
                }
                bv6Var.O1(false, true);
                if (tLObject instanceof TLRPC.auth_Authorization) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bv6Var.getParentActivity());
                    alertDialog$Builder.j(uo6.M0(2131751694, null), new v44(ss6Var, tLObject, (byte) 26));
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    ef efVar = alertDialog$Builder.a;
                    if (isEmpty) {
                        efVar.X = uo6.M0(2131742145, null);
                    } else {
                        efVar.X = uo6.M0(2131742150, null);
                    }
                    efVar.V = uo6.M0(2131743380, null);
                    Dialog showDialog = bv6Var.showDialog(efVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error != null) {
                    ss6Var.x = false;
                    if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error.text).intValue();
                        if (intValue < 60) {
                            G = uo6.G(intValue, "Seconds", new Object[0]);
                        } else {
                            G = uo6.G(intValue / 60, "Minutes", new Object[0]);
                        }
                        bv6Var.P1(uo6.M0(2131745632, null), uo6.a0("FloodWaitTime", null, 2131750604, G));
                        return;
                    }
                    bv6Var.P1(uo6.M0(2131745632, null), tL_error.text);
                    return;
                } else {
                    return;
                }
        }
    }

    public os6(ss6 ss6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = ss6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
