package defpackage;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
public final class cd implements Runnable {
    public final byte a;
    public final View b;

    public cd(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override
    public final void run() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                if (view instanceof usb) {
                    usb usbVar = (usb) view;
                    if (!usbVar.a) {
                        usbVar.a = true;
                        usbVar.invalidate();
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
                ol.u1(view);
                return;
            case 6:
                view.invalidate();
                return;
            case 7:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 8:
                lka.H(0);
                ((nsb) view).c.c(of6.M0(2131744040, null), true, true);
                return;
            case 9:
                lka.H(1);
                ((nsb) view).c.c(of6.M0(2131744039, null), true, true);
                return;
            default:
                lka.H(2);
                ((nsb) view).c.c(of6.M0(2131744038, null), true, true);
                return;
        }
    }
}
