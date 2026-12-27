package defpackage;

import android.app.Dialog;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ks6 implements Runnable {
    public final byte a = 1;
    public final os6 b;
    public final TLRPC.TL_error c;
    public final String d;
    public final String e;
    public final TLObject f;

    public ks6(os6 os6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = os6Var;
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
        os6 os6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    os6Var.s = password;
                    TwoStepVerificationActivity.n0(password);
                    os6Var.n(str2, str);
                    return;
                }
                return;
            default:
                xu6 xu6Var = os6Var.K;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    TLMethod<?> tLMethod = new TLMethod<>();
                    i = ((e) xu6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ns6(os6Var, str2, str, (byte) 1), 8);
                    return;
                }
                xu6Var.O1(false, true);
                if (tLObject instanceof TLRPC.auth_Authorization) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xu6Var.getParentActivity());
                    alertDialog$Builder.j(qo6.M0(2131751694, null), new j04(os6Var, tLObject, (byte) 27));
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    df dfVar = alertDialog$Builder.a;
                    if (isEmpty) {
                        dfVar.X = qo6.M0(2131742145, null);
                    } else {
                        dfVar.X = qo6.M0(2131742150, null);
                    }
                    dfVar.V = qo6.M0(2131743380, null);
                    Dialog showDialog = xu6Var.showDialog(dfVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error != null) {
                    os6Var.x = false;
                    if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error.text).intValue();
                        if (intValue < 60) {
                            G = qo6.G(intValue, "Seconds", new Object[0]);
                        } else {
                            G = qo6.G(intValue / 60, "Minutes", new Object[0]);
                        }
                        xu6Var.P1(qo6.M0(2131745632, null), qo6.a0("FloodWaitTime", null, 2131750604, G));
                        return;
                    }
                    xu6Var.P1(qo6.M0(2131745632, null), tL_error.text);
                    return;
                } else {
                    return;
                }
        }
    }

    public ks6(os6 os6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = os6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
