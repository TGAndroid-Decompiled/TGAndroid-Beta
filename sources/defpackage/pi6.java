package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
public final class pi6 implements sy2, OnSuccessListener, OnFailureListener {
    public final ui6 a;

    public pi6(ui6 ui6Var) {
        this.a = ui6Var;
    }

    @Override
    public final void B(py2 py2Var) {
        ui6 ui6Var = this.a;
        ui6Var.L = true;
        String str = py2Var.c;
        ui6Var.a.setText(str);
        ui6Var.u(str, py2Var);
        ui6Var.G = py2Var;
        ui6Var.F = (byte) 0;
        ui6Var.L = false;
        SharedPreferences.Editor edit = ce7.e1().edit();
        edit.putString("phone_code_last_matched_" + py2Var.c, py2Var.d).apply();
        gl.e3(new ki6(ui6Var, (byte) 4), 300L);
        ri6 ri6Var = ui6Var.b;
        ri6Var.requestFocus();
        ri6Var.setSelection(ri6Var.length());
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        ui6 ui6Var = this.a;
        vi6 vi6Var = ui6Var.h0;
        if (!ui6Var.a0) {
            if (exc instanceof ConnectionsManager.RequestException) {
                String message = exc.getMessage();
                if (message != null) {
                    if (message.contains("SESSION_PASSWORD_NEEDED")) {
                        TL_account.getPassword getpassword = new TL_account.getPassword();
                        i = ((e) vi6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(getpassword, new oi6(ui6Var, (byte) 1), 10);
                        return;
                    }
                    boolean z = g11.a;
                    new e31(vi6Var.a0, null).f0(message, false);
                }
            } else if (!(exc instanceof CancellationException)) {
                yc4.g(exc, true);
            }
            if (ui6Var.o()) {
                ui6Var.t(false);
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        TLRPC.auth_Authorization auth_authorization = (TLRPC.auth_Authorization) obj;
        ui6 ui6Var = this.a;
        vi6 vi6Var = ui6Var.h0;
        if (ui6Var.a0) {
            return;
        }
        if (auth_authorization instanceof TLRPC.TL_auth_authorizationSignUpRequired) {
            TLRPC.TL_help_termsOfService tL_help_termsOfService = ((TLRPC.TL_auth_authorizationSignUpRequired) auth_authorization).terms_of_service;
            if (tL_help_termsOfService != null) {
                vi6Var.s0 = tL_help_termsOfService;
            }
            vi6Var.I1(5, true, ks2.l("fromFirebasePhoneNumberVerification", true), false);
        } else if (auth_authorization instanceof TLRPC.TL_auth_authorization) {
            vi6Var.B1((TLRPC.TL_auth_authorization) auth_authorization, false);
        } else {
            ui6Var.t(false);
        }
    }
}
