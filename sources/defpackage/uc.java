package defpackage;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
public final class uc implements Runnable {
    public final byte a;
    public final View b;

    public uc(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                if (view instanceof xrb) {
                    xrb xrbVar = (xrb) view;
                    if (!xrbVar.a) {
                        xrbVar.a = true;
                        xrbVar.invalidate();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                view.setBackgroundDrawable(null);
                return;
            case 2:
            case 4:
                view.callOnClick();
                return;
            case 3:
                view.performClick();
                return;
            case 5:
                gl.u1(view);
                return;
            case 6:
                view.invalidate();
                return;
            case 7:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 8:
                sja.H(0);
                ((qrb) view).c.c(ue6.M0(2131744046, null), true, true);
                return;
            case 9:
                sja.H(1);
                ((qrb) view).c.c(ue6.M0(2131744045, null), true, true);
                return;
            default:
                sja.H(2);
                ((qrb) view).c.c(ue6.M0(2131744044, null), true, true);
                return;
        }
    }
}
