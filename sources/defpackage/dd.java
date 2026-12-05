package defpackage;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
public final class dd implements Runnable {
    public final byte a;
    public final View b;

    public dd(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                if (view instanceof iub) {
                    iub iubVar = (iub) view;
                    if (!iubVar.a) {
                        iubVar.a = true;
                        iubVar.invalidate();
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
                pl.v1(view);
                return;
            case 6:
                view.invalidate();
                return;
            case 7:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 8:
                tla.H(0);
                ((bub) view).c.c(ag6.M0(2131743995, null), true, true);
                return;
            case 9:
                tla.H(1);
                ((bub) view).c.c(ag6.M0(2131743994, null), true, true);
                return;
            default:
                tla.H(2);
                ((bub) view).c.c(ag6.M0(2131743993, null), true, true);
                return;
        }
    }
}
