package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class ml6 implements g03, OnSuccessListener, OnFailureListener {
    public final rl6 a;

    public ml6(rl6 rl6Var) {
        this.a = rl6Var;
    }

    @Override
    public final void k(d03 d03Var) {
        rl6 rl6Var = this.a;
        rl6Var.L = true;
        String str = d03Var.c;
        rl6Var.a.setText(str);
        rl6Var.u(str, d03Var);
        rl6Var.G = d03Var;
        rl6Var.F = (byte) 0;
        rl6Var.L = false;
        SharedPreferences.Editor edit = zg7.e1().edit();
        edit.putString("phone_code_last_matched_" + d03Var.c, d03Var.d).apply();
        ol.e3(new gl6(rl6Var, (byte) 4), 300L);
        ol6 ol6Var = rl6Var.b;
        ol6Var.requestFocus();
        ol6Var.setSelection(ol6Var.length());
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        rl6 rl6Var = this.a;
        sl6 sl6Var = rl6Var.h0;
        if (!rl6Var.a0) {
            if (exc instanceof ConnectionsManager.RequestException) {
                String message = exc.getMessage();
                if (message != null) {
                    if (message.contains("SESSION_PASSWORD_NEEDED")) {
                        TL_account.getPassword getpassword = new TL_account.getPassword();
                        i = ((e) sl6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new ll6(rl6Var, (byte) 1), 10);
                        return;
                    }
                    boolean z = d21.a;
                    new b41(sl6Var.a0, null).f0(message, false);
                }
            } else if (!(exc instanceof CancellationException)) {
                ve4.g(exc, true);
            }
            if (rl6Var.o()) {
                rl6Var.t(false);
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
        rl6 rl6Var = this.a;
        sl6 sl6Var = rl6Var.h0;
        if (rl6Var.a0) {
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
            TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
            if (tL_help_termsOfService != null) {
                sl6Var.s0 = tL_help_termsOfService;
            }
            sl6Var.J1(5, true, wt2.l("fromFirebasePhoneNumberVerification", true), false);
        } else if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
            sl6Var.C1((TLRPC.TL_auth_authorization) auth_authorization, false);
        } else {
            rl6Var.t(false);
        }
    }
}
