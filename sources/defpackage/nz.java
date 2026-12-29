package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
public final class nz implements Runnable {
    public final byte a;
    public final xz b;

    public nz(xz xzVar, byte b) {
        this.a = b;
        this.b = xzVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xz xzVar = this.b;
        switch (b) {
            case 0:
                xzVar.b.invalidate();
                g22 g22Var = xzVar.d;
                if (g22Var != null) {
                    g22Var.invalidate();
                    return;
                }
                return;
            case 1:
                xzVar.q();
                return;
            case 2:
                xzVar.X = false;
                if (!xzVar.Q) {
                    xzVar.q();
                    return;
                }
                return;
            case 3:
                if (!xzVar.Q) {
                    if (xzVar.e0 >= 0 && xzVar.W.g > 0) {
                        xzVar.t();
                        return;
                    } else {
                        xzVar.f();
                        return;
                    }
                }
                return;
            default:
                DecelerateInterpolator decelerateInterpolator = xz.t0;
                uz uzVar = xzVar.b;
                if (xzVar.e0 >= 0 && uzVar.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) uzVar.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(uzVar.getWindowToken(), 0, new sz(xzVar, xzVar.f0)) && !xzVar.g0) {
                            nz nzVar = xzVar.h0;
                            nm.r(nzVar);
                            nm.i3(nzVar, 2500L);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        return;
                    }
                }
                return;
        }
    }
}
