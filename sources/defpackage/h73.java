package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
public final class h73 implements Runnable {
    public final byte a;
    public final k73 b;

    public h73(k73 k73Var, byte b) {
        this.a = b;
        this.b = k73Var;
    }

    @Override
    public final void run() {
        View view;
        byte b = this.a;
        k73 k73Var = this.b;
        switch (b) {
            case 0:
                if (k73Var.b == null && (view = k73Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        k73Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = k73Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || k73Var.e) {
                        try {
                            k73Var.performHapticFeedback(3, 2);
                            k73Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        k73Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        k73Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (k73Var.f) {
                            k73Var.postDelayed(k73Var.h, 50L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                k73Var.n = false;
                k73Var.f = true;
                k73Var.h.run();
                return;
        }
    }
}
