package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class cm6 implements l03, OnSuccessListener, OnFailureListener {
    public final hm6 a;

    public cm6(hm6 hm6Var) {
        this.a = hm6Var;
    }

    @Override
    public final void C(i03 i03Var) {
        hm6 hm6Var = this.a;
        hm6Var.L = true;
        String str = i03Var.c;
        hm6Var.a.setText(str);
        hm6Var.u(str, i03Var);
        hm6Var.G = i03Var;
        hm6Var.F = (byte) 0;
        hm6Var.L = false;
        SharedPreferences.Editor edit = qh7.e1().edit();
        edit.putString("phone_code_last_matched_" + i03Var.c, i03Var.d).apply();
        ul.f3(new xl6(hm6Var, (byte) 4), 300L);
        em6 em6Var = hm6Var.b;
        em6Var.requestFocus();
        em6Var.setSelection(em6Var.length());
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        hm6 hm6Var = this.a;
        im6 im6Var = hm6Var.h0;
        if (!hm6Var.a0) {
            if (exc instanceof ConnectionsManager.RequestException) {
                String message = exc.getMessage();
                if (message != null) {
                    if (message.contains("SESSION_PASSWORD_NEEDED")) {
                        TL_account.getPassword getpassword = new TL_account.getPassword();
                        i = ((e) im6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new bm6(hm6Var, (byte) 1), 10);
                        return;
                    }
                    boolean z = j21.a;
                    new h41(im6Var.a0, null).f0(message, false);
                }
            } else if (!(exc instanceof CancellationException)) {
                if4.g(exc, true);
            }
            if (hm6Var.o()) {
                hm6Var.t(false);
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
        hm6 hm6Var = this.a;
        im6 im6Var = hm6Var.h0;
        if (hm6Var.a0) {
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
            TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
            if (tL_help_termsOfService != null) {
                im6Var.s0 = tL_help_termsOfService;
            }
            im6Var.J1(5, true, gu2.k("fromFirebasePhoneNumberVerification", true), false);
        } else if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
            im6Var.C1((TLRPC.TL_auth_authorization) auth_authorization, false);
        } else {
            hm6Var.t(false);
        }
    }
}
