package defpackage;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
public final class de implements Runnable {
    public final byte a;
    public final View b;

    public de(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                if (view instanceof wke) {
                    wke wkeVar = (wke) view;
                    if (!wkeVar.a) {
                        wkeVar.a = true;
                        wkeVar.invalidate();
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
                apa.J(0);
                ((nke) view).c.c(fj6.M0(2131743816, null), true, true);
                return;
            case 8:
                apa.J(1);
                ((nke) view).c.c(fj6.M0(2131743815, null), true, true);
                return;
            default:
                apa.J(2);
                ((nke) view).c.c(fj6.M0(2131743814, null), true, true);
                return;
        }
    }
}
