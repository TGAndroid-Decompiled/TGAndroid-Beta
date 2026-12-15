package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class fo6 implements a13, OnSuccessListener, OnFailureListener {
    public final jo6 a;

    public fo6(jo6 jo6Var) {
        this.a = jo6Var;
    }

    @Override
    public final void m(x03 x03Var) {
        jo6 jo6Var = this.a;
        jo6Var.L = true;
        String str = x03Var.c;
        jo6Var.a.setText(str);
        jo6Var.u(str, x03Var);
        jo6Var.G = x03Var;
        jo6Var.F = (byte) 0;
        jo6Var.L = false;
        SharedPreferences.Editor edit = lj7.e1().edit();
        edit.putString("phone_code_last_matched_" + x03Var.c, x03Var.d).apply();
        bm.g3(new ao6(jo6Var, (byte) 4), 300L);
        ho6 ho6Var = jo6Var.b;
        ho6Var.requestFocus();
        ho6Var.setSelection(ho6Var.length());
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        jo6 jo6Var = this.a;
        ko6 ko6Var = jo6Var.h0;
        if (!jo6Var.a0) {
            if (exc instanceof ConnectionsManager.RequestException) {
                String message = exc.getMessage();
                if (message != null) {
                    if (message.contains("SESSION_PASSWORD_NEEDED")) {
                        TL_account.getPassword getpassword = new TL_account.getPassword();
                        i = ((e) ko6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new eo6(jo6Var, (byte) 1), 10);
                        return;
                    }
                    boolean z = o21.a;
                    new m41(ko6Var.a0, null).f0(message, false);
                }
            } else if (!(exc instanceof CancellationException)) {
                bg4.g(exc, true);
            }
            if (jo6Var.o()) {
                jo6Var.t(false);
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
        jo6 jo6Var = this.a;
        ko6 ko6Var = jo6Var.h0;
        if (jo6Var.a0) {
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
            TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
            if (tL_help_termsOfService != null) {
                ko6Var.u0 = tL_help_termsOfService;
            }
            ko6Var.L1(5, true, zu2.j("fromFirebasePhoneNumberVerification", true), false);
        } else if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
            ko6Var.D1((TLRPC.TL_auth_authorization) auth_authorization, false);
        } else {
            jo6Var.t(false);
        }
    }
}
