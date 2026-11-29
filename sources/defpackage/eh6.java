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
public final class eh6 implements Runnable {
    public final byte a = 1;
    public final ih6 b;
    public final TLRPC.TL_error c;
    public final String d;
    public final String e;
    public final TLObject f;

    public eh6(ih6 ih6Var, TLRPC.TL_error tL_error, String str, String str2, TLObject tLObject) {
        this.b = ih6Var;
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
        ih6 ih6Var = this.b;
        switch (b) {
            case 0:
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    ih6Var.s = password;
                    TwoStepVerificationActivity.f0(password);
                    ih6Var.n(str2, str);
                    return;
                }
                return;
            default:
                rj6 rj6Var = ih6Var.H;
                if (tL_error != null && ("SRP_ID_INVALID".equals(tL_error.text) || "NEW_SALT_INVALID".equals(tL_error.text))) {
                    TL_account.getPassword getpassword = new TL_account.getPassword();
                    i = ((e) rj6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(getpassword, new hh6(ih6Var, str2, str, (byte) 1), 8);
                    return;
                }
                rj6Var.y1(false, true);
                if (tLObject instanceof TLRPC.auth_Authorization) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rj6Var.getParentActivity());
                    alertDialog$Builder.j(nd6.M0(2131751704, null), new z44(ih6Var, tLObject, (byte) 23));
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    ie ieVar = alertDialog$Builder.a;
                    if (isEmpty) {
                        ieVar.U = nd6.M0(2131742398, null);
                    } else {
                        ieVar.U = nd6.M0(2131742403, null);
                    }
                    ieVar.S = nd6.M0(2131743554, null);
                    Dialog showDialog = rj6Var.showDialog(ieVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (tL_error != null) {
                    ih6Var.x = false;
                    if (tL_error.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error.text).intValue();
                        if (intValue < 60) {
                            G = nd6.G(intValue, "Seconds", new Object[0]);
                        } else {
                            G = nd6.G(intValue / 60, "Minutes", new Object[0]);
                        }
                        rj6Var.z1(nd6.M0(2131745766, null), nd6.a0("FloodWaitTime", null, 2131750614, G));
                        return;
                    }
                    rj6Var.z1(nd6.M0(2131745766, null), tL_error.text);
                    return;
                } else {
                    return;
                }
        }
    }

    public eh6(ih6 ih6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, String str2) {
        this.b = ih6Var;
        this.c = tL_error;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
