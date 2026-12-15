package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class io6 implements a13, OnSuccessListener, OnFailureListener {
    public final mo6 a;

    public io6(mo6 mo6Var) {
        this.a = mo6Var;
    }

    @Override
    public final void m(x03 x03Var) {
        mo6 mo6Var = this.a;
        mo6Var.L = true;
        String str = x03Var.c;
        mo6Var.a.setText(str);
        mo6Var.u(str, x03Var);
        mo6Var.G = x03Var;
        mo6Var.F = (byte) 0;
        mo6Var.L = false;
        SharedPreferences.Editor edit = oj7.e1().edit();
        edit.putString("phone_code_last_matched_" + x03Var.c, x03Var.d).apply();
        bm.g3(new do6(mo6Var, (byte) 4), 300L);
        ko6 ko6Var = mo6Var.b;
        ko6Var.requestFocus();
        ko6Var.setSelection(ko6Var.length());
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        mo6 mo6Var = this.a;
        no6 no6Var = mo6Var.h0;
        if (!mo6Var.a0) {
            if (exc instanceof ConnectionsManager.RequestException) {
                String message = exc.getMessage();
                if (message != null) {
                    if (message.contains("SESSION_PASSWORD_NEEDED")) {
                        TL_account.getPassword getpassword = new TL_account.getPassword();
                        i = ((e) no6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new ho6(mo6Var, (byte) 1), 10);
                        return;
                    }
                    boolean z = o21.a;
                    new m41(no6Var.a0, null).f0(message, false);
                }
            } else if (!(exc instanceof CancellationException)) {
                cg4.g(exc, true);
            }
            if (mo6Var.o()) {
                mo6Var.t(false);
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
        mo6 mo6Var = this.a;
        no6 no6Var = mo6Var.h0;
        if (mo6Var.a0) {
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
            TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
            if (tL_help_termsOfService != null) {
                no6Var.u0 = tL_help_termsOfService;
            }
            no6Var.L1(5, true, zu2.j("fromFirebasePhoneNumberVerification", true), false);
        } else if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
            no6Var.D1((TLRPC.TL_auth_authorization) auth_authorization, false);
        } else {
            mo6Var.t(false);
        }
    }
}
