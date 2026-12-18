package defpackage;

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
public final class dz implements Runnable {
    public final byte a;
    public final mz b;

    public dz(mz mzVar, byte b) {
        this.a = b;
        this.b = mzVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mz mzVar = this.b;
        switch (b) {
            case 0:
                mzVar.b.invalidate();
                m32 m32Var = mzVar.d;
                if (m32Var != null) {
                    m32Var.invalidate();
                    return;
                }
                return;
            case 1:
                mzVar.q();
                return;
            case 2:
                mzVar.X = false;
                if (!mzVar.Q) {
                    mzVar.q();
                    return;
                }
                return;
            case 3:
                if (!mzVar.Q) {
                    if (mzVar.e0 >= 0 && mzVar.W.g > 0) {
                        mzVar.t();
                        return;
                    } else {
                        mzVar.f();
                        return;
                    }
                }
                return;
            default:
                DecelerateInterpolator decelerateInterpolator = mz.t0;
                jz jzVar = mzVar.b;
                if (mzVar.e0 >= 0 && jzVar.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) jzVar.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(jzVar.getWindowToken(), 0, new hz(mzVar, mzVar.f0)) && !mzVar.g0) {
                            dz dzVar = mzVar.h0;
                            cm.r(dzVar);
                            cm.g3(dzVar, 2500L);
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        pj4.g(e, true);
                        return;
                    }
                }
                return;
        }
    }
}
