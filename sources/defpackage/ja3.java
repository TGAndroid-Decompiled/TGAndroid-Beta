package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
public final class ja3 implements Runnable {
    public final byte a;
    public final ma3 b;

    public ja3(ma3 ma3Var, byte b) {
        this.a = b;
        this.b = ma3Var;
    }

    @Override
    public final void run() {
        View view;
        byte b = this.a;
        ma3 ma3Var = this.b;
        switch (b) {
            case 0:
                if (ma3Var.b == null && (view = ma3Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        ma3Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = ma3Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || ma3Var.e) {
                        try {
                            ma3Var.performHapticFeedback(3, 2);
                            ma3Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        ma3Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        ma3Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (ma3Var.f) {
                            ma3Var.postDelayed(ma3Var.h, 50L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ma3Var.n = false;
                ma3Var.f = true;
                ma3Var.h.run();
                return;
        }
    }
}
