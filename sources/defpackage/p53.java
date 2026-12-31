package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
public final class p53 implements Runnable {
    public final byte a;
    public final s53 b;

    public p53(s53 s53Var, byte b) {
        this.a = b;
        this.b = s53Var;
    }

    @Override
    public final void run() {
        View view;
        byte b = this.a;
        s53 s53Var = this.b;
        switch (b) {
            case 0:
                if (s53Var.b == null && (view = s53Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        s53Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = s53Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || s53Var.e) {
                        try {
                            s53Var.performHapticFeedback(3, 2);
                            s53Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        s53Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        s53Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (s53Var.f) {
                            s53Var.postDelayed(s53Var.h, 50L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                s53Var.n = false;
                s53Var.f = true;
                s53Var.h.run();
                return;
        }
    }
}
