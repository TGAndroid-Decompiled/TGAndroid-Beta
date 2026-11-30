package defpackage;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
public final class vc implements Runnable {
    public final byte a;
    public final View b;

    public vc(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                if (view instanceof vqb) {
                    vqb vqbVar = (vqb) view;
                    if (!vqbVar.a) {
                        vqbVar.a = true;
                        vqbVar.invalidate();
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
                hl.u1(view);
                return;
            case 6:
                view.invalidate();
                return;
            case 7:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 8:
                qia.H(0);
                ((oqb) view).c.c(xd6.M0(2131744046, null), true, true);
                return;
            case 9:
                qia.H(1);
                ((oqb) view).c.c(xd6.M0(2131744045, null), true, true);
                return;
            default:
                qia.H(2);
                ((oqb) view).c.c(xd6.M0(2131744044, null), true, true);
                return;
        }
    }
}
