package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class hn6 implements n03, OnSuccessListener, OnFailureListener {
    public final mn6 a;

    public hn6(mn6 mn6Var) {
        this.a = mn6Var;
    }

    @Override
    public final void D(k03 k03Var) {
        mn6 mn6Var = this.a;
        mn6Var.L = true;
        String str = k03Var.c;
        mn6Var.a.setText(str);
        mn6Var.u(str, k03Var);
        mn6Var.G = k03Var;
        mn6Var.F = (byte) 0;
        mn6Var.L = false;
        SharedPreferences.Editor edit = li7.e1().edit();
        edit.putString("phone_code_last_matched_" + k03Var.c, k03Var.d).apply();
        am.g3(new cn6(mn6Var, (byte) 4), 300L);
        kn6 kn6Var = mn6Var.b;
        kn6Var.requestFocus();
        kn6Var.setSelection(kn6Var.length());
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        mn6 mn6Var = this.a;
        nn6 nn6Var = mn6Var.h0;
        if (!mn6Var.a0) {
            if (exc instanceof ConnectionsManager.RequestException) {
                String message = exc.getMessage();
                if (message != null) {
                    if (message.contains("SESSION_PASSWORD_NEEDED")) {
                        TL_account.getPassword getpassword = new TL_account.getPassword();
                        i = ((e) nn6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new gn6(mn6Var, (byte) 1), 10);
                        return;
                    }
                    boolean z = o21.a;
                    new m41(nn6Var.a0, null).f0(message, false);
                }
            } else if (!(exc instanceof CancellationException)) {
                lf4.g(exc, true);
            }
            if (mn6Var.o()) {
                mn6Var.t(false);
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
        mn6 mn6Var = this.a;
        nn6 nn6Var = mn6Var.h0;
        if (mn6Var.a0) {
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
            TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
            if (tL_help_termsOfService != null) {
                nn6Var.u0 = tL_help_termsOfService;
            }
            nn6Var.L1(5, true, ku2.k("fromFirebasePhoneNumberVerification", true), false);
        } else if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
            nn6Var.D1((TLRPC.TL_auth_authorization) auth_authorization, false);
        } else {
            mn6Var.t(false);
        }
    }
}
