package defpackage;

import android.app.Dialog;
import android.text.TextUtils;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;
public final class fj6 implements Runnable {
    public final byte a = 1;
    public final jj6 b;
    public final jxb c;
    public final String d;
    public final String e;
    public final TLObject f;

    public fj6(jj6 jj6Var, jxb jxbVar, String str, String str2, TLObject tLObject) {
        this.b = jj6Var;
        this.c = jxbVar;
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
        jxb jxbVar = this.c;
        jj6 jj6Var = this.b;
        switch (b) {
            case 0:
                if (jxbVar == null) {
                    led ledVar = (led) tLObject;
                    jj6Var.s = ledVar;
                    TwoStepVerificationActivity.m0(ledVar);
                    jj6Var.n(str2, str);
                    return;
                }
                return;
            default:
                tl6 tl6Var = jj6Var.K;
                if (jxbVar != null && ("SRP_ID_INVALID".equals(jxbVar.text) || "NEW_SALT_INVALID".equals(jxbVar.text))) {
                    TLMethod<?> tLMethod = new TLMethod<>();
                    i = ((e) tl6Var).currentAccount;
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ij6(jj6Var, str2, str, (byte) 1), 8);
                    return;
                }
                tl6Var.O1(false, true);
                if (tLObject instanceof egd) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(tl6Var.getParentActivity());
                    alertDialog$Builder.j(rf6.M0(2131751694, null), new sv3(jj6Var, tLObject, (byte) 28));
                    boolean isEmpty = TextUtils.isEmpty(str2);
                    bf bfVar = alertDialog$Builder.a;
                    if (isEmpty) {
                        bfVar.X = rf6.M0(2131742108, null);
                    } else {
                        bfVar.X = rf6.M0(2131742113, null);
                    }
                    bfVar.V = rf6.M0(2131743344, null);
                    Dialog showDialog = tl6Var.showDialog(bfVar);
                    if (showDialog != null) {
                        showDialog.setCanceledOnTouchOutside(false);
                        showDialog.setCancelable(false);
                        return;
                    }
                    return;
                } else if (jxbVar != null) {
                    jj6Var.x = false;
                    if (jxbVar.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.A(jxbVar.text).intValue();
                        if (intValue < 60) {
                            G = rf6.G(intValue, "Seconds", new Object[0]);
                        } else {
                            G = rf6.G(intValue / 60, "Minutes", new Object[0]);
                        }
                        tl6Var.P1(rf6.M0(2131745599, null), rf6.a0("FloodWaitTime", null, 2131750604, G));
                        return;
                    }
                    tl6Var.P1(rf6.M0(2131745599, null), jxbVar.text);
                    return;
                } else {
                    return;
                }
        }
    }

    public fj6(jj6 jj6Var, jxb jxbVar, TLObject tLObject, String str, String str2) {
        this.b = jj6Var;
        this.c = jxbVar;
        this.f = tLObject;
        this.d = str;
        this.e = str2;
    }
}
