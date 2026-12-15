package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class go6 implements a13, OnSuccessListener, OnFailureListener {
    public final ko6 a;

    public go6(ko6 ko6Var) {
        this.a = ko6Var;
    }

    @Override
    public final void m(x03 x03Var) {
        ko6 ko6Var = this.a;
        ko6Var.L = true;
        String str = x03Var.c;
        ko6Var.a.setText(str);
        ko6Var.u(str, x03Var);
        ko6Var.G = x03Var;
        ko6Var.F = (byte) 0;
        ko6Var.L = false;
        SharedPreferences.Editor edit = mj7.e1().edit();
        edit.putString("phone_code_last_matched_" + x03Var.c, x03Var.d).apply();
        bm.g3(new bo6(ko6Var, (byte) 4), 300L);
        io6 io6Var = ko6Var.b;
        io6Var.requestFocus();
        io6Var.setSelection(io6Var.length());
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        ko6 ko6Var = this.a;
        lo6 lo6Var = ko6Var.h0;
        if (!ko6Var.a0) {
            if (exc instanceof ConnectionsManager.RequestException) {
                String message = exc.getMessage();
                if (message != null) {
                    if (message.contains("SESSION_PASSWORD_NEEDED")) {
                        TL_account.getPassword getpassword = new TL_account.getPassword();
                        i = ((e) lo6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new fo6(ko6Var, (byte) 1), 10);
                        return;
                    }
                    boolean z = o21.a;
                    new m41(lo6Var.a0, null).f0(message, false);
                }
            } else if (!(exc instanceof CancellationException)) {
                cg4.g(exc, true);
            }
            if (ko6Var.o()) {
                ko6Var.t(false);
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
        ko6 ko6Var = this.a;
        lo6 lo6Var = ko6Var.h0;
        if (ko6Var.a0) {
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
            TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
            if (tL_help_termsOfService != null) {
                lo6Var.u0 = tL_help_termsOfService;
            }
            lo6Var.L1(5, true, zu2.j("fromFirebasePhoneNumberVerification", true), false);
        } else if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
            lo6Var.D1((TLRPC.TL_auth_authorization) auth_authorization, false);
        } else {
            ko6Var.t(false);
        }
    }
}
