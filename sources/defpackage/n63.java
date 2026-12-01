package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
public final class n63 implements Runnable {
    public final byte a;
    public final q63 b;

    public n63(q63 q63Var, byte b) {
        this.a = b;
        this.b = q63Var;
    }

    @Override
    public final void run() {
        View view;
        byte b = this.a;
        q63 q63Var = this.b;
        switch (b) {
            case 0:
                if (q63Var.b == null && (view = q63Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        q63Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = q63Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || q63Var.e) {
                        try {
                            q63Var.performHapticFeedback(3, 2);
                            q63Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        q63Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        q63Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (q63Var.f) {
                            q63Var.postDelayed(q63Var.h, 50L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                q63Var.n = false;
                q63Var.f = true;
                q63Var.h.run();
                return;
        }
    }
}
