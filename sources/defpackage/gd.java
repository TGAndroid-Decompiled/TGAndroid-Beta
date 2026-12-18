package defpackage;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
public final class gd implements Runnable {
    public final byte a;
    public final View b;

    public gd(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                if (view instanceof g5c) {
                    g5c g5cVar = (g5c) view;
                    if (!g5cVar.a) {
                        g5cVar.a = true;
                        g5cVar.invalidate();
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
                hwa.H(0);
                ((z4c) view).c.c(on6.M0(2131743921, null), true, true);
                return;
            case 8:
                hwa.H(1);
                ((z4c) view).c.c(on6.M0(2131743920, null), true, true);
                return;
            default:
                hwa.H(2);
                ((z4c) view).c.c(on6.M0(2131743919, null), true, true);
                return;
        }
    }
}
