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
                if (view instanceof lvb) {
                    lvb lvbVar = (lvb) view;
                    if (!lvbVar.a) {
                        lvbVar.a = true;
                        lvbVar.invalidate();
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
                bna.H(0);
                ((evb) view).c.c(kh6.M0(2131743987, null), true, true);
                return;
            case 8:
                bna.H(1);
                ((evb) view).c.c(kh6.M0(2131743986, null), true, true);
                return;
            default:
                bna.H(2);
                ((evb) view).c.c(kh6.M0(2131743985, null), true, true);
                return;
        }
    }
}
