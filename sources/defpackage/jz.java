package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
public final class jz implements Runnable {
    public final byte a;
    public final tz b;

    public jz(tz tzVar, byte b) {
        this.a = b;
        this.b = tzVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tz tzVar = this.b;
        switch (b) {
            case 0:
                tzVar.b.invalidate();
                c12 c12Var = tzVar.d;
                if (c12Var != null) {
                    c12Var.invalidate();
                    return;
                }
                return;
            case 1:
                tzVar.q();
                return;
            case 2:
                tzVar.X = false;
                if (!tzVar.Q) {
                    tzVar.q();
                    return;
                }
                return;
            case 3:
                if (!tzVar.Q) {
                    if (tzVar.e0 >= 0 && tzVar.W.g > 0) {
                        tzVar.t();
                        return;
                    } else {
                        tzVar.f();
                        return;
                    }
                }
                return;
            default:
                DecelerateInterpolator decelerateInterpolator = tz.t0;
                qz qzVar = tzVar.b;
                if (tzVar.e0 >= 0 && qzVar.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) qzVar.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(qzVar.getWindowToken(), 0, new oz(tzVar, tzVar.f0)) && !tzVar.g0) {
                            jz jzVar = tzVar.h0;
                            pm.r(jzVar);
                            pm.i3(jzVar, 2500L);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        qe4.g(e, true);
                        return;
                    }
                }
                return;
        }
    }
}
