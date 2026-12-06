package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
public final class ty implements Runnable {
    public final byte a;
    public final cz b;

    public ty(cz czVar, byte b) {
        this.a = b;
        this.b = czVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cz czVar = this.b;
        switch (b) {
            case 0:
                czVar.b.invalidate();
                k22 k22Var = czVar.d;
                if (k22Var != null) {
                    k22Var.invalidate();
                    return;
                }
                return;
            case 1:
                czVar.r();
                return;
            case 2:
                czVar.U = false;
                if (!czVar.N) {
                    czVar.r();
                    return;
                }
                return;
            case 3:
                if (!czVar.N) {
                    if (czVar.b0 >= 0 && czVar.T.g > 0) {
                        czVar.u();
                        return;
                    } else {
                        czVar.f();
                        return;
                    }
                }
                return;
            default:
                DecelerateInterpolator decelerateInterpolator = cz.q0;
                zy zyVar = czVar.b;
                if (czVar.b0 >= 0 && zyVar.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) zyVar.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(zyVar.getWindowToken(), 0, new xy(czVar, czVar.c0)) && !czVar.d0) {
                            ty tyVar = czVar.e0;
                            ul.r(tyVar);
                            ul.f3(tyVar, 2500L);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        if4.g(e, true);
                        return;
                    }
                }
                return;
        }
    }
}
