package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class pt6 implements f23, OnSuccessListener, OnFailureListener {
    public final tt6 a;

    public pt6(tt6 tt6Var) {
        this.a = tt6Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        tt6 tt6Var = this.a;
        ut6 ut6Var = tt6Var.k0;
        if (!tt6Var.d0) {
            if (exc instanceof ConnectionsManager.RequestException) {
                String message = exc.getMessage();
                if (message != null) {
                    if (message.contains("SESSION_PASSWORD_NEEDED")) {
                        TL_account.getPassword getpassword = new TL_account.getPassword();
                        i = ((e) ut6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new ot6(tt6Var, (byte) 1), 10);
                        return;
                    }
                    boolean z = g31.a;
                    new d51(ut6Var.d0, null).f0(message, false);
                }
            } else if (!(exc instanceof CancellationException)) {
                pj4.g(exc, true);
            }
            if (tt6Var.o()) {
                tt6Var.t(false);
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
        tt6 tt6Var = this.a;
        ut6 ut6Var = tt6Var.k0;
        if (tt6Var.d0) {
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
            TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
            if (tL_help_termsOfService != null) {
                ut6Var.x0 = tL_help_termsOfService;
            }
            ut6Var.S1(5, true, xv2.m("fromFirebasePhoneNumberVerification", true), false);
        } else if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
            ut6Var.K1((TLRPC.TL_auth_authorization) auth_authorization, false);
        } else {
            tt6Var.t(false);
        }
    }

    @Override
    public final void q0(c23 c23Var) {
        tt6 tt6Var = this.a;
        tt6Var.O = true;
        String str = c23Var.c;
        tt6Var.a.setText(str);
        tt6Var.u(str, c23Var);
        tt6Var.J = c23Var;
        tt6Var.I = (byte) 0;
        tt6Var.O = false;
        SharedPreferences.Editor edit = ep7.e1().edit();
        edit.putString("phone_code_last_matched_" + c23Var.c, c23Var.d).apply();
        cm.g3(new jt6(tt6Var, (byte) 4), 300L);
        rt6 rt6Var = tt6Var.b;
        rt6Var.requestFocus();
        rt6Var.setSelection(rt6Var.length());
    }
}
