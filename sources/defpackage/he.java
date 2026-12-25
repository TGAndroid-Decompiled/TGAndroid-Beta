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
                if (view instanceof b6c) {
                    b6c b6cVar = (b6c) view;
                    if (!b6cVar.a) {
                        b6cVar.a = true;
                        b6cVar.invalidate();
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
                xwa.J(0);
                ((u5c) view).c.c(uo6.M0(2131743850, null), true, true);
                return;
            case 8:
                xwa.J(1);
                ((u5c) view).c.c(uo6.M0(2131743849, null), true, true);
                return;
            default:
                xwa.J(2);
                ((u5c) view).c.c(uo6.M0(2131743848, null), true, true);
                return;
        }
    }
}
