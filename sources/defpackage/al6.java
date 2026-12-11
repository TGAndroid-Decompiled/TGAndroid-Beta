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
public final class al6 implements Runnable {
    public final byte a = 1;
    public final el6 b;
    public final TLRPC.TL_error c;
    public final String d;
    public final String e;
    public final TLObject f;

    public al6(el6 el6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = el6Var;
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
        el6 el6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    el6Var.s = password;
                    TwoStepVerificationActivity.g0(password);
                    el6Var.n(str2, str);
                    return;
                }
                return;
            default:
                nn6 nn6Var = el6Var.H;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) nn6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new dl6(el6Var, str2, str, (byte) 1), 8);
                    return;
                }
                nn6Var.z1(false, true);
                if (tLObject instanceof TLRPC.auth_Authorization) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(nn6Var.getParentActivity());
                    alertDialog$Builder.j(jh6.M0(2131751730, null), new e64(el6Var, tLObject, (byte) 23));
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    ce ceVar = alertDialog$Builder.a;
                    if (isEmpty) {
                        ceVar.U = jh6.M0(2131742276, null);
                    } else {
                        ceVar.U = jh6.M0(2131742281, null);
                    }
                    ceVar.S = jh6.M0(2131743505, null);
                    Dialog showDialog = nn6Var.showDialog(ceVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error != null) {
                    el6Var.x = false;
                    if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error.text).intValue();
                        if (intValue < 60) {
                            G = jh6.G(intValue, "Seconds", new Object[0]);
                        } else {
                            G = jh6.G(intValue / 60, "Minutes", new Object[0]);
                        }
                        nn6Var.A1(jh6.M0(2131745726, null), jh6.a0("FloodWaitTime", null, 2131750640, G));
                        return;
                    }
                    nn6Var.A1(jh6.M0(2131745726, null), tL_error.text);
                    return;
                } else {
                    return;
                }
        }
    }

    public al6(el6 el6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = el6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
