package defpackage;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
public final class fe implements Runnable {
    public final byte a;
    public final View b;

    public fe(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                if (view instanceof yte) {
                    yte yteVar = (yte) view;
                    if (!yteVar.a) {
                        yteVar.a = true;
                        yteVar.invalidate();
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
                oia.J(0);
                ((pte) view).c.c(rf6.M0(2131743814, null), true, true);
                return;
            case 8:
                oia.J(1);
                ((pte) view).c.c(rf6.M0(2131743813, null), true, true);
                return;
            default:
                oia.J(2);
                ((pte) view).c.c(rf6.M0(2131743812, null), true, true);
                return;
        }
    }
}
