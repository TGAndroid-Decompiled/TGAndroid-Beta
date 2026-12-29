package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class fp6 implements g03, OnSuccessListener, OnFailureListener {
    public final jp6 a;

    public fp6(jp6 jp6Var) {
        this.a = jp6Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        jp6 jp6Var = this.a;
        kp6 kp6Var = jp6Var.m0;
        if (!jp6Var.f0) {
            if (exc instanceof ConnectionsManager.RequestException) {
                String message = exc.getMessage();
                if (message != null) {
                    if (message.contains("SESSION_PASSWORD_NEEDED")) {
                        TLMethod<?> tLMethod = new TLMethod<>();
                        i = ((e) kp6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ep6(jp6Var, (byte) 1), 10);
                        return;
                    }
                    boolean z = z21.a;
                    new v41(kp6Var.d0, null).f0(message, false);
                }
            } else if (!(exc instanceof CancellationException)) {
                ug4.g(exc, true);
            }
            if (jp6Var.o()) {
                jp6Var.u(false);
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        c8d c8dVar = (c8d) obj;
        jp6 jp6Var = this.a;
        kp6 kp6Var = jp6Var.m0;
        if (jp6Var.f0) {
            return;
        }
        if (c8dVar instanceof e8d) {
            e8d e8dVar = (e8d) c8dVar;
            kp6Var.v0 = e8dVar.sim_check_required;
            icd icdVar = e8dVar.terms_of_service;
            if (icdVar != null) {
                kp6Var.y0 = icdVar;
            }
            kp6Var.a2(5, true, eu2.m("fromFirebasePhoneNumberVerification", true), false);
        } else if (c8dVar instanceof d8d) {
            kp6Var.S1((d8d) c8dVar, false);
        } else {
            jp6Var.u(false);
        }
    }

    @Override
    public final void z0(d03 d03Var) {
        jp6 jp6Var = this.a;
        jp6Var.O = true;
        String str = d03Var.c;
        jp6Var.a.setText(str);
        jp6Var.v(str, d03Var);
        jp6Var.J = d03Var;
        jp6Var.I = (byte) 0;
        jp6Var.O = false;
        SharedPreferences.Editor edit = mk7.g1().edit();
        edit.putString("phone_code_last_matched_" + d03Var.c, d03Var.d).apply();
        nm.i3(new ap6(jp6Var, (byte) 3), 300L);
        hp6 hp6Var = jp6Var.b;
        hp6Var.requestFocus();
        hp6Var.setSelection(hp6Var.length());
    }
}
