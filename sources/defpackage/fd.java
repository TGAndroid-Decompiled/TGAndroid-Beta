package defpackage;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
public final class fd implements Runnable {
    public final byte a;
    public final View b;

    public fd(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                if (view instanceof hvb) {
                    hvb hvbVar = (hvb) view;
                    if (!hvbVar.a) {
                        hvbVar.a = true;
                        hvbVar.invalidate();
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
                view.invalidate();
                return;
            case 6:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 7:
                uma.H(0);
                ((avb) view).c.c(jh6.M0(2131743973, null), true, true);
                return;
            case 8:
                uma.H(1);
                ((avb) view).c.c(jh6.M0(2131743972, null), true, true);
                return;
            default:
                uma.H(2);
                ((avb) view).c.c(jh6.M0(2131743971, null), true, true);
                return;
        }
    }
}
