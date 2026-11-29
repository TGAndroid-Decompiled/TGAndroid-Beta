package defpackage;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
public final class vd implements Runnable {
    public final byte a;
    public final View b;

    public vd(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                if (view instanceof ypb) {
                    ypb ypbVar = (ypb) view;
                    if (!ypbVar.a) {
                        ypbVar.a = true;
                        ypbVar.invalidate();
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
                hm.t1(view);
                return;
            case 6:
                view.invalidate();
                return;
            case 7:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 8:
                rha.H(0);
                ((rpb) view).c.c(nd6.M0(2131744022, null), true, true);
                return;
            case 9:
                rha.H(1);
                ((rpb) view).c.c(nd6.M0(2131744021, null), true, true);
                return;
            default:
                rha.H(2);
                ((rpb) view).c.c(nd6.M0(2131744020, null), true, true);
                return;
        }
    }
}
