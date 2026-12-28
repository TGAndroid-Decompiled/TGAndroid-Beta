package defpackage;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
public final class de implements Runnable {
    public final byte a;
    public final View b;

    public de(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                if (view instanceof yhe) {
                    yhe yheVar = (yhe) view;
                    if (!yheVar.a) {
                        yheVar.a = true;
                        yheVar.invalidate();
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
                fna.J(0);
                ((rhe) view).c.c(ki6.M0(2131743850, null), true, true);
                return;
            case 8:
                fna.J(1);
                ((rhe) view).c.c(ki6.M0(2131743849, null), true, true);
                return;
            default:
                fna.J(2);
                ((rhe) view).c.c(ki6.M0(2131743848, null), true, true);
                return;
        }
    }
}
