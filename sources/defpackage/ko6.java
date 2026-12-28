package defpackage;

import android.content.SharedPreferences;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.concurrent.CancellationException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class ko6 implements e03, OnSuccessListener, OnFailureListener {
    public final oo6 a;

    public ko6(oo6 oo6Var) {
        this.a = oo6Var;
    }

    @Override
    public final void B0(b03 b03Var) {
        oo6 oo6Var = this.a;
        oo6Var.O = true;
        String str = b03Var.c;
        oo6Var.a.setText(str);
        oo6Var.v(str, b03Var);
        oo6Var.J = b03Var;
        oo6Var.I = (byte) 0;
        oo6Var.O = false;
        SharedPreferences.Editor edit = gj7.g1().edit();
        edit.putString("phone_code_last_matched_" + b03Var.c, b03Var.d).apply();
        nm.i3(new fo6(oo6Var, (byte) 3), 300L);
        mo6 mo6Var = oo6Var.b;
        mo6Var.requestFocus();
        mo6Var.setSelection(mo6Var.length());
    }

    @Override
    public final void onFailure(Exception exc) {
        int i;
        oo6 oo6Var = this.a;
        po6 po6Var = oo6Var.m0;
        if (!oo6Var.f0) {
            if (exc instanceof ConnectionsManager.RequestException) {
                String message = exc.getMessage();
                if (message != null) {
                    if (message.contains("SESSION_PASSWORD_NEEDED")) {
                        TLMethod<?> tLMethod = new TLMethod<>();
                        i = ((e) po6Var).currentAccount;
                        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new jo6(oo6Var, (byte) 1), 10);
                        return;
                    }
                    boolean z = y21.a;
                    new u41(po6Var.d0, null).f0(message, false);
                }
            } else if (!(exc instanceof CancellationException)) {
                tg4.g(exc, true);
            }
            if (oo6Var.o()) {
                oo6Var.u(false);
            }
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        i5d i5dVar = (i5d) obj;
        oo6 oo6Var = this.a;
        po6 po6Var = oo6Var.m0;
        if (oo6Var.f0) {
            return;
        }
        if (i5dVar instanceof k5d) {
            k5d k5dVar = (k5d) i5dVar;
            po6Var.v0 = k5dVar.sim_check_required;
            o9d o9dVar = k5dVar.terms_of_service;
            if (o9dVar != null) {
                po6Var.y0 = o9dVar;
            }
            po6Var.a2(5, true, du2.m("fromFirebasePhoneNumberVerification", true), false);
        } else if (i5dVar instanceof j5d) {
            po6Var.S1((j5d) i5dVar, false);
        } else {
            oo6Var.u(false);
        }
    }
}
