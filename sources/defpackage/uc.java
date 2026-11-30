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
                if (view instanceof npb) {
                    npb npbVar = (npb) view;
                    if (!npbVar.a) {
                        npbVar.a = true;
                        npbVar.invalidate();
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
                kha.H(0);
                ((gpb) view).c.c(sc6.M0(2131744046, null), true, true);
                return;
            case 9:
                kha.H(1);
                ((gpb) view).c.c(sc6.M0(2131744045, null), true, true);
                return;
            default:
                kha.H(2);
                ((gpb) view).c.c(sc6.M0(2131744044, null), true, true);
                return;
        }
    }
}
