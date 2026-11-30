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
public final class jg6 implements Runnable {
    public final byte a = 1;
    public final ng6 b;
    public final TLRPC.TL_error c;
    public final String d;
    public final String e;
    public final TLObject f;

    public jg6(ng6 ng6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = ng6Var;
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
        ng6 ng6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    ng6Var.s = password;
                    TwoStepVerificationActivity.d0(password);
                    ng6Var.n(str2, str);
                    return;
                }
                return;
            default:
                vi6 vi6Var = ng6Var.H;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) vi6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new mg6(ng6Var, str2, str, (byte) 1), 8);
                    return;
                }
                vi6Var.x1(false, true);
                if (tLObject instanceof TLRPC.auth_Authorization) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vi6Var.getParentActivity());
                    alertDialog$Builder.j(sc6.M0(2131751728, null), new d44(ng6Var, tLObject, (byte) 23));
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    hd hdVar = alertDialog$Builder.a;
                    if (isEmpty) {
                        hdVar.U = sc6.M0(2131742422, null);
                    } else {
                        hdVar.U = sc6.M0(2131742427, null);
                    }
                    hdVar.S = sc6.M0(2131743578, null);
                    Dialog showDialog = vi6Var.showDialog(hdVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error != null) {
                    ng6Var.x = false;
                    if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error.text).intValue();
                        if (intValue < 60) {
                            G = sc6.G(intValue, "Seconds", new Object[0]);
                        } else {
                            G = sc6.G(intValue / 60, "Minutes", new Object[0]);
                        }
                        vi6Var.y1(sc6.M0(2131745790, null), sc6.a0("FloodWaitTime", null, 2131750638, G));
                        return;
                    }
                    vi6Var.y1(sc6.M0(2131745790, null), tL_error.text);
                    return;
                } else {
                    return;
                }
        }
    }

    public jg6(ng6 ng6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = ng6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
