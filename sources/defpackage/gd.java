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
                if (view instanceof pub) {
                    pub pubVar = (pub) view;
                    if (!pubVar.a) {
                        pubVar.a = true;
                        pubVar.invalidate();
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
                ul.v1(view);
                return;
            case 6:
                view.invalidate();
                return;
            case 7:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 8:
                fma.H(0);
                ((iub) view).c.c(fg6.M0(2131743996, null), true, true);
                return;
            case 9:
                fma.H(1);
                ((iub) view).c.c(fg6.M0(2131743995, null), true, true);
                return;
            default:
                fma.H(2);
                ((iub) view).c.c(fg6.M0(2131743994, null), true, true);
                return;
        }
    }
}
