package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
public final class ny implements Runnable {
    public final byte a;
    public final wy b;

    public ny(wy wyVar, byte b) {
        this.a = b;
        this.b = wyVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wy wyVar = this.b;
        switch (b) {
            case 0:
                wyVar.b.invalidate();
                f22 f22Var = wyVar.d;
                if (f22Var != null) {
                    f22Var.invalidate();
                    return;
                }
                return;
            case 1:
                wyVar.q();
                return;
            case 2:
                wyVar.U = false;
                if (!wyVar.N) {
                    wyVar.q();
                    return;
                }
                return;
            case 3:
                if (!wyVar.N) {
                    if (wyVar.b0 >= 0 && wyVar.T.g > 0) {
                        wyVar.t();
                        return;
                    } else {
                        wyVar.f();
                        return;
                    }
                }
                return;
            default:
                DecelerateInterpolator decelerateInterpolator = wy.q0;
                ty tyVar = wyVar.b;
                if (wyVar.b0 >= 0 && tyVar.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) tyVar.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(tyVar.getWindowToken(), 0, new ry(wyVar, wyVar.c0)) && !wyVar.d0) {
                            ny nyVar = wyVar.e0;
                            ol.r(nyVar);
                            ol.e3(nyVar, 2500L);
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
