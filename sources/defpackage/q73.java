package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
public final class q73 implements Runnable {
    public final byte a;
    public final t73 b;

    public q73(t73 t73Var, byte b) {
        this.a = b;
        this.b = t73Var;
    }

    @Override
    public final void run() {
        View view;
        byte b = this.a;
        t73 t73Var = this.b;
        switch (b) {
            case 0:
                if (t73Var.b == null && (view = t73Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        t73Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = t73Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || t73Var.e) {
                        try {
                            t73Var.performHapticFeedback(3, 2);
                            t73Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        t73Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        t73Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (t73Var.f) {
                            t73Var.postDelayed(t73Var.h, 50L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                t73Var.n = false;
                t73Var.f = true;
                t73Var.h.run();
                return;
        }
    }
}
