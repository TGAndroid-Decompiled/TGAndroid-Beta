package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
public final class e73 implements Runnable {
    public final byte a;
    public final h73 b;

    public e73(h73 h73Var, byte b) {
        this.a = b;
        this.b = h73Var;
    }

    @Override
    public final void run() {
        View view;
        byte b = this.a;
        h73 h73Var = this.b;
        switch (b) {
            case 0:
                if (h73Var.b == null && (view = h73Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        h73Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = h73Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || h73Var.e) {
                        try {
                            h73Var.performHapticFeedback(3, 2);
                            h73Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        h73Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        h73Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (h73Var.f) {
                            h73Var.postDelayed(h73Var.h, 50L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                h73Var.n = false;
                h73Var.f = true;
                h73Var.h.run();
                return;
        }
    }
}
