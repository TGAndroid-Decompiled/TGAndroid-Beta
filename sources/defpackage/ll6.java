package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class ll6 implements g03, OnSuccessListener, OnFailureListener {
    public final ql6 a;

    public ll6(ql6 ql6Var) {
        this.a = ql6Var;
    }

    @Override
    public final void k(d03 d03Var) {
        ql6 ql6Var = this.a;
        ql6Var.L = true;
        String str = d03Var.c;
        ql6Var.a.setText(str);
        ql6Var.u(str, d03Var);
        ql6Var.G = d03Var;
        ql6Var.F = (byte) 0;
        ql6Var.L = false;
        SharedPreferences.Editor edit = yg7.e1().edit();
        edit.putString("phone_code_last_matched_" + d03Var.c, d03Var.d).apply();
        ol.e3(new fl6(ql6Var, (byte) 4), 300L);
        nl6 nl6Var = ql6Var.b;
        nl6Var.requestFocus();
        nl6Var.setSelection(nl6Var.length());
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        ql6 ql6Var = this.a;
        rl6 rl6Var = ql6Var.h0;
        if (!ql6Var.a0) {
            if (exc instanceof ConnectionsManager.RequestException) {
                String message = exc.getMessage();
                if (message != null) {
                    if (message.contains("SESSION_PASSWORD_NEEDED")) {
                        TL_account.getPassword getpassword = new TL_account.getPassword();
                        i = ((e) rl6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new kl6(ql6Var, (byte) 1), 10);
                        return;
                    }
                    boolean z = d21.a;
                    new b41(rl6Var.a0, null).f0(message, false);
                }
            } else if (!(exc instanceof CancellationException)) {
                ue4.g(exc, true);
            }
            if (ql6Var.o()) {
                ql6Var.t(false);
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
        ql6 ql6Var = this.a;
        rl6 rl6Var = ql6Var.h0;
        if (ql6Var.a0) {
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
            TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
            if (tL_help_termsOfService != null) {
                rl6Var.s0 = tL_help_termsOfService;
            }
            rl6Var.J1(5, true, wt2.l("fromFirebasePhoneNumberVerification", true), false);
        } else if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
            rl6Var.C1((TLRPC.TL_auth_authorization) auth_authorization, false);
        } else {
            ql6Var.t(false);
        }
    }
}
