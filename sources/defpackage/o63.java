package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
public final class o63 implements Runnable {
    public final byte a;
    public final r63 b;

    public o63(r63 r63Var, byte b) {
        this.a = b;
        this.b = r63Var;
    }

    @Override
    public final void run() {
        View view;
        byte b = this.a;
        r63 r63Var = this.b;
        switch (b) {
            case 0:
                if (r63Var.b == null && (view = r63Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        r63Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = r63Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || r63Var.e) {
                        try {
                            r63Var.performHapticFeedback(3, 2);
                            r63Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        r63Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        r63Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (r63Var.f) {
                            r63Var.postDelayed(r63Var.h, 50L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                r63Var.n = false;
                r63Var.f = true;
                r63Var.h.run();
                return;
        }
    }
}
