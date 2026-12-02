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
public final class gj6 implements Runnable {
    public final byte a = 1;
    public final kj6 b;
    public final TLRPC.TL_error c;
    public final String d;
    public final String e;
    public final TLObject f;

    public gj6(kj6 kj6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = kj6Var;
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
        kj6 kj6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    kj6Var.s = password;
                    TwoStepVerificationActivity.f0(password);
                    kj6Var.n(str2, str);
                    return;
                }
                return;
            default:
                sl6 sl6Var = kj6Var.H;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) sl6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new jj6(kj6Var, str2, str, (byte) 1), 8);
                    return;
                }
                sl6Var.y1(false, true);
                if (tLObject instanceof TLRPC.auth_Authorization) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(sl6Var.getParentActivity());
                    alertDialog$Builder.j(pf6.M0(2131751728, null), new x54(kj6Var, tLObject, (byte) 23));
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    pd pdVar = alertDialog$Builder.a;
                    if (isEmpty) {
                        pdVar.U = pf6.M0(2131742343, null);
                    } else {
                        pdVar.U = pf6.M0(2131742348, null);
                    }
                    pdVar.S = pf6.M0(2131743572, null);
                    Dialog showDialog = sl6Var.showDialog(pdVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error != null) {
                    kj6Var.x = false;
                    if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error.text).intValue();
                        if (intValue < 60) {
                            G = pf6.G(intValue, "Seconds", new Object[0]);
                        } else {
                            G = pf6.G(intValue / 60, "Minutes", new Object[0]);
                        }
                        sl6Var.z1(pf6.M0(2131745785, null), pf6.a0("FloodWaitTime", null, 2131750638, G));
                        return;
                    }
                    sl6Var.z1(pf6.M0(2131745785, null), tL_error.text);
                    return;
                } else {
                    return;
                }
        }
    }

    public gj6(kj6 kj6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = kj6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
