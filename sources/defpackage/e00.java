package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
public final class e00 implements Runnable {
    public final byte a;
    public final o00 b;

    public e00(o00 o00Var, byte b) {
        this.a = b;
        this.b = o00Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o00 o00Var = this.b;
        switch (b) {
            case 0:
                o00Var.b.invalidate();
                j42 j42Var = o00Var.d;
                if (j42Var != null) {
                    j42Var.invalidate();
                    return;
                }
                return;
            case 1:
                o00Var.q();
                return;
            case 2:
                o00Var.X = false;
                if (!o00Var.Q) {
                    o00Var.q();
                    return;
                }
                return;
            case 3:
                if (!o00Var.Q) {
                    if (o00Var.e0 >= 0 && o00Var.W.g > 0) {
                        o00Var.t();
                        return;
                    } else {
                        o00Var.f();
                        return;
                    }
                }
                return;
            default:
                DecelerateInterpolator decelerateInterpolator = o00.t0;
                l00 l00Var = o00Var.b;
                if (o00Var.e0 >= 0 && l00Var.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) l00Var.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(l00Var.getWindowToken(), 0, new j00(o00Var, o00Var.f0)) && !o00Var.g0) {
                            e00 e00Var = o00Var.h0;
                            cn.r(e00Var);
                            cn.h3(e00Var, 2500L);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        tk4.g(e, true);
                        return;
                    }
                }
                return;
        }
    }
}
