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
                if (view instanceof mzb) {
                    mzb mzbVar = (mzb) view;
                    if (!mzbVar.a) {
                        mzbVar.a = true;
                        mzbVar.invalidate();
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
                hqa.J(0);
                ((fzb) view).c.c(wi6.M0(2131743878, null), true, true);
                return;
            case 8:
                hqa.J(1);
                ((fzb) view).c.c(wi6.M0(2131743877, null), true, true);
                return;
            default:
                hqa.J(2);
                ((fzb) view).c.c(wi6.M0(2131743876, null), true, true);
                return;
        }
    }
}
