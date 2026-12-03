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
                if (view instanceof vsb) {
                    vsb vsbVar = (vsb) view;
                    if (!vsbVar.a) {
                        vsbVar.a = true;
                        vsbVar.invalidate();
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
                mka.H(0);
                ((osb) view).c.c(qf6.M0(2131744037, null), true, true);
                return;
            case 9:
                mka.H(1);
                ((osb) view).c.c(qf6.M0(2131744036, null), true, true);
                return;
            default:
                mka.H(2);
                ((osb) view).c.c(qf6.M0(2131744035, null), true, true);
                return;
        }
    }
}
