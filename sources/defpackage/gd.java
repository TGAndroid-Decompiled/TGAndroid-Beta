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
                if (view instanceof bxb) {
                    bxb bxbVar = (bxb) view;
                    if (!bxbVar.a) {
                        bxbVar.a = true;
                        bxbVar.invalidate();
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
                goa.H(0);
                ((uwb) view).c.c(hi6.M0(2131743957, null), true, true);
                return;
            case 8:
                goa.H(1);
                ((uwb) view).c.c(hi6.M0(2131743956, null), true, true);
                return;
            default:
                goa.H(2);
                ((uwb) view).c.c(hi6.M0(2131743955, null), true, true);
                return;
        }
    }
}
