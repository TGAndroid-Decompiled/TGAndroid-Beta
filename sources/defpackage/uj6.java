package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class uj6 implements uy2, OnSuccessListener, OnFailureListener {
    public final zj6 a;

    public uj6(zj6 zj6Var) {
        this.a = zj6Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        zj6 zj6Var = this.a;
        ak6 ak6Var = zj6Var.h0;
        if (!zj6Var.a0) {
            if (exc instanceof ConnectionsManager.RequestException) {
                String message = exc.getMessage();
                if (message != null) {
                    if (message.contains("SESSION_PASSWORD_NEEDED")) {
                        TL_account.getPassword getpassword = new TL_account.getPassword();
                        i = ((e) ak6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new tj6(zj6Var, (byte) 1), 10);
                        return;
                    }
                    boolean z = g11.a;
                    new e31(ak6Var.a0, null).f0(message, false);
                }
            } else if (!(exc instanceof CancellationException)) {
                ed4.g(exc, true);
            }
            if (zj6Var.o()) {
                zj6Var.t(false);
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
        zj6 zj6Var = this.a;
        ak6 ak6Var = zj6Var.h0;
        if (zj6Var.a0) {
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
            TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
            if (tL_help_termsOfService != null) {
                ak6Var.s0 = tL_help_termsOfService;
            }
            ak6Var.I1(5, true, ls2.l("fromFirebasePhoneNumberVerification", true), false);
        } else if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
            ak6Var.B1((TLRPC.TL_auth_authorization) auth_authorization, false);
        } else {
            zj6Var.t(false);
        }
    }

    @Override
    public final void v(ry2 ry2Var) {
        zj6 zj6Var = this.a;
        zj6Var.L = true;
        String str = ry2Var.c;
        zj6Var.a.setText(str);
        zj6Var.u(str, ry2Var);
        zj6Var.G = ry2Var;
        zj6Var.F = (byte) 0;
        zj6Var.L = false;
        SharedPreferences.Editor edit = ef7.e1().edit();
        edit.putString("phone_code_last_matched_" + ry2Var.c, ry2Var.d).apply();
        hl.e3(new pj6(zj6Var, (byte) 4), 300L);
        wj6 wj6Var = zj6Var.b;
        wj6Var.requestFocus();
        wj6Var.setSelection(wj6Var.length());
    }
}
