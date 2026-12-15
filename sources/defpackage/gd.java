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
                if (view instanceof uwb) {
                    uwb uwbVar = (uwb) view;
                    if (!uwbVar.a) {
                        uwbVar.a = true;
                        uwbVar.invalidate();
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
                doa.H(0);
                ((nwb) view).c.c(fi6.M0(2131743957, null), true, true);
                return;
            case 8:
                doa.H(1);
                ((nwb) view).c.c(fi6.M0(2131743956, null), true, true);
                return;
            default:
                doa.H(2);
                ((nwb) view).c.c(fi6.M0(2131743955, null), true, true);
                return;
        }
    }
}
