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
                if (view instanceof mqd) {
                    mqd mqdVar = (mqd) view;
                    if (!mqdVar.a) {
                        mqdVar.a = true;
                        mqdVar.invalidate();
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
                pxa.J(0);
                ((fqd) view).c.c(qo6.M0(2131743850, null), true, true);
                return;
            case 8:
                pxa.J(1);
                ((fqd) view).c.c(qo6.M0(2131743849, null), true, true);
                return;
            default:
                pxa.J(2);
                ((fqd) view).c.c(qo6.M0(2131743848, null), true, true);
                return;
        }
    }
}
