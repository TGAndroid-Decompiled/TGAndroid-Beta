package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
public final class ha3 implements Runnable {
    public final byte a;
    public final ka3 b;

    public ha3(ka3 ka3Var, byte b) {
        this.a = b;
        this.b = ka3Var;
    }

    @Override
    public final void run() {
        View view;
        byte b = this.a;
        ka3 ka3Var = this.b;
        switch (b) {
            case 0:
                if (ka3Var.b == null && (view = ka3Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        ka3Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = ka3Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || ka3Var.e) {
                        try {
                            ka3Var.performHapticFeedback(3, 2);
                            ka3Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        ka3Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        ka3Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (ka3Var.f) {
                            ka3Var.postDelayed(ka3Var.h, 50L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                ka3Var.n = false;
                ka3Var.f = true;
                ka3Var.h.run();
                return;
        }
    }
}
