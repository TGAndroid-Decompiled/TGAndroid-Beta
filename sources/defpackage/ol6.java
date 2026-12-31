package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class ol6 implements ry2, OnSuccessListener, OnFailureListener {
    public final sl6 a;

    public ol6(sl6 sl6Var) {
        this.a = sl6Var;
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        sl6 sl6Var = this.a;
        tl6 tl6Var = sl6Var.n0;
        if (!sl6Var.g0) {
            if (exc instanceof ConnectionsManager.RequestException) {
                String message = exc.getMessage();
                if (message != null) {
                    if (message.contains("SESSION_PASSWORD_NEEDED")) {
                        TLMethod<?> tLMethod = new TLMethod<>();
                        i = ((e) tl6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new nl6(sl6Var, (byte) 1), 10);
                        return;
                    }
                    boolean z = n21.a;
                    new j41(tl6Var.d0, null).g0(message, false);
                }
            } else if (!(exc instanceof CancellationException)) {
                qe4.g(exc, true);
            }
            if (sl6Var.o()) {
                sl6Var.t(false);
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        egd egdVar = (egd) obj;
        sl6 sl6Var = this.a;
        tl6 tl6Var = sl6Var.n0;
        if (sl6Var.g0) {
            return;
        }
        if (egdVar instanceof ggd) {
            ggd ggdVar = (ggd) egdVar;
            tl6Var.v0 = ggdVar.sim_check_required;
            okd okdVar = ggdVar.terms_of_service;
            if (okdVar != null) {
                tl6Var.y0 = okdVar;
            }
            tl6Var.a2(5, true, os2.m("fromFirebasePhoneNumberVerification", true), false);
        } else if (egdVar instanceof fgd) {
            tl6Var.S1((fgd) egdVar, false);
        } else {
            sl6Var.t(false);
        }
    }

    @Override
    public final void v(oy2 oy2Var) {
        sl6 sl6Var = this.a;
        sl6Var.O = true;
        String str = oy2Var.c;
        sl6Var.a.setText(str);
        sl6Var.u(str, oy2Var);
        sl6Var.J = oy2Var;
        sl6Var.I = (byte) 0;
        sl6Var.O = false;
        SharedPreferences.Editor edit = gg7.g1().edit();
        edit.putString("phone_code_last_matched_" + oy2Var.c, oy2Var.d).apply();
        pm.i3(new jl6(sl6Var, (byte) 4), 300L);
        ql6 ql6Var = sl6Var.b;
        ql6Var.requestFocus();
        ql6Var.setSelection(ql6Var.length());
    }
}
