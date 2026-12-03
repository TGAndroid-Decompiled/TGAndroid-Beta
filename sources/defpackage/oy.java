package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
public final class oy implements Runnable {
    public final byte a;
    public final xy b;

    public oy(xy xyVar, byte b) {
        this.a = b;
        this.b = xyVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xy xyVar = this.b;
        switch (b) {
            case 0:
                xyVar.b.invalidate();
                g22 g22Var = xyVar.d;
                if (g22Var != null) {
                    g22Var.invalidate();
                    return;
                }
                return;
            case 1:
                xyVar.q();
                return;
            case 2:
                xyVar.U = false;
                if (!xyVar.N) {
                    xyVar.q();
                    return;
                }
                return;
            case 3:
                if (!xyVar.N) {
                    if (xyVar.b0 >= 0 && xyVar.T.g > 0) {
                        xyVar.t();
                        return;
                    } else {
                        xyVar.f();
                        return;
                    }
                }
                return;
            default:
                DecelerateInterpolator decelerateInterpolator = xy.q0;
                uy uyVar = xyVar.b;
                if (xyVar.b0 >= 0 && uyVar.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) uyVar.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(uyVar.getWindowToken(), 0, new sy(xyVar, xyVar.c0)) && !xyVar.d0) {
                            oy oyVar = xyVar.e0;
                            pl.r(oyVar);
                            pl.f3(oyVar, 2500L);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        return;
                    }
                }
                return;
        }
    }
}
