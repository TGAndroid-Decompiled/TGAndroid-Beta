package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class rk6 implements nz2, OnSuccessListener, OnFailureListener {
    public final wk6 a;

    public rk6(wk6 wk6Var) {
        this.a = wk6Var;
    }

    @Override
    public final void l(kz2 kz2Var) {
        wk6 wk6Var = this.a;
        wk6Var.L = true;
        String str = kz2Var.c;
        wk6Var.a.setText(str);
        wk6Var.u(str, kz2Var);
        wk6Var.G = kz2Var;
        wk6Var.F = (byte) 0;
        wk6Var.L = false;
        SharedPreferences.Editor edit = fg7.e1().edit();
        edit.putString("phone_code_last_matched_" + kz2Var.c, kz2Var.d).apply();
        gl.e3(new lk6(wk6Var, (byte) 4), 300L);
        tk6 tk6Var = wk6Var.b;
        tk6Var.requestFocus();
        tk6Var.setSelection(tk6Var.length());
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        wk6 wk6Var = this.a;
        xk6 xk6Var = wk6Var.h0;
        if (!wk6Var.a0) {
            if (exc instanceof ConnectionsManager.RequestException) {
                String message = exc.getMessage();
                if (message != null) {
                    if (message.contains("SESSION_PASSWORD_NEEDED")) {
                        TL_account.getPassword getpassword = new TL_account.getPassword();
                        i = ((e) xk6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new qk6(wk6Var, (byte) 1), 10);
                        return;
                    }
                    boolean z = r11.a;
                    new p31(xk6Var.a0, null).f0(message, false);
                }
            } else if (!(exc instanceof CancellationException)) {
                zd4.g(exc, true);
            }
            if (wk6Var.o()) {
                wk6Var.t(false);
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
        wk6 wk6Var = this.a;
        xk6 xk6Var = wk6Var.h0;
        if (wk6Var.a0) {
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
            TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
            if (tL_help_termsOfService != null) {
                xk6Var.s0 = tL_help_termsOfService;
            }
            xk6Var.J1(5, true, et2.l("fromFirebasePhoneNumberVerification", true), false);
        } else if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
            xk6Var.C1((TLRPC.TL_auth_authorization) auth_authorization, false);
        } else {
            wk6Var.t(false);
        }
    }
}
