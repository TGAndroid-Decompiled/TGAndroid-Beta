package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
public final class c00 implements Runnable {
    public final byte a;
    public final m00 b;

    public c00(m00 m00Var, byte b) {
        this.a = b;
        this.b = m00Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m00 m00Var = this.b;
        switch (b) {
            case 0:
                m00Var.b.invalidate();
                c42 c42Var = m00Var.d;
                if (c42Var != null) {
                    c42Var.invalidate();
                    return;
                }
                return;
            case 1:
                m00Var.q();
                return;
            case 2:
                m00Var.X = false;
                if (!m00Var.Q) {
                    m00Var.q();
                    return;
                }
                return;
            case 3:
                if (!m00Var.Q) {
                    if (m00Var.e0 >= 0 && m00Var.W.g > 0) {
                        m00Var.t();
                        return;
                    } else {
                        m00Var.f();
                        return;
                    }
                }
                return;
            default:
                DecelerateInterpolator decelerateInterpolator = m00.t0;
                j00 j00Var = m00Var.b;
                if (m00Var.e0 >= 0 && j00Var.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) j00Var.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(j00Var.getWindowToken(), 0, new h00(m00Var, m00Var.f0)) && !m00Var.g0) {
                            c00 c00Var = m00Var.h0;
                            an.r(c00Var);
                            an.i3(c00Var, 2500L);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        return;
                    }
                }
                return;
        }
    }
}
