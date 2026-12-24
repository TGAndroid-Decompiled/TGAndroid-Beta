package defpackage;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
public final class he implements Runnable {
    public final byte a;
    public final View b;

    public he(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                if (view instanceof i7c) {
                    i7c i7cVar = (i7c) view;
                    if (!i7cVar.a) {
                        i7cVar.a = true;
                        i7cVar.invalidate();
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
                yxa.J(0);
                ((b7c) view).c.c(xo6.M0(2131743847, null), true, true);
                return;
            case 8:
                yxa.J(1);
                ((b7c) view).c.c(xo6.M0(2131743846, null), true, true);
                return;
            default:
                yxa.J(2);
                ((b7c) view).c.c(xo6.M0(2131743845, null), true, true);
                return;
        }
    }
}
