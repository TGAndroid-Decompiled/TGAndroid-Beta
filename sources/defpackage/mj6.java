package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class mj6 implements pz2, OnSuccessListener, OnFailureListener {
    public final qj6 a;

    public mj6(qj6 qj6Var) {
        this.a = qj6Var;
    }

    @Override
    public final void E(mz2 mz2Var) {
        qj6 qj6Var = this.a;
        qj6Var.L = true;
        String str = mz2Var.c;
        qj6Var.a.setText(str);
        qj6Var.u(str, mz2Var);
        qj6Var.G = mz2Var;
        qj6Var.F = (byte) 0;
        qj6Var.L = false;
        SharedPreferences.Editor edit = ye7.f1().edit();
        edit.putString("phone_code_last_matched_" + mz2Var.c, mz2Var.d).apply();
        hm.d3(new hj6(qj6Var, (byte) 4), 300L);
        oj6 oj6Var = qj6Var.b;
        oj6Var.requestFocus();
        oj6Var.setSelection(oj6Var.length());
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        qj6 qj6Var = this.a;
        rj6 rj6Var = qj6Var.h0;
        if (!qj6Var.a0) {
            if (exc instanceof ConnectionsManager.RequestException) {
                String message = exc.getMessage();
                if (message != null) {
                    if (message.contains("SESSION_PASSWORD_NEEDED")) {
                        TL_account.getPassword getpassword = new TL_account.getPassword();
                        i = ((e) rj6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new lj6(qj6Var, (byte) 1), 10);
                        return;
                    }
                    boolean z = f21.a;
                    new d41(rj6Var.a0, null).f0(message, false);
                }
            } else if (!(exc instanceof CancellationException)) {
                fd4.g(exc, true);
            }
            if (qj6Var.o()) {
                qj6Var.t(false);
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
        qj6 qj6Var = this.a;
        rj6 rj6Var = qj6Var.h0;
        if (qj6Var.a0) {
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
            TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
            if (tL_help_termsOfService != null) {
                rj6Var.s0 = tL_help_termsOfService;
            }
            rj6Var.J1(5, true, ht2.l("fromFirebasePhoneNumberVerification", true), false);
        } else if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
            rj6Var.C1((TLRPC.TL_auth_authorization) auth_authorization, false);
        } else {
            qj6Var.t(false);
        }
    }
}
