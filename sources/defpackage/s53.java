package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
public final class s53 implements Runnable {
    public final byte a;
    public final v53 b;

    public s53(v53 v53Var, byte b) {
        this.a = b;
        this.b = v53Var;
    }

    @Override
    public final void run() {
        View view;
        byte b = this.a;
        v53 v53Var = this.b;
        switch (b) {
            case 0:
                if (v53Var.b == null && (view = v53Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        v53Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = v53Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || v53Var.e) {
                        try {
                            v53Var.performHapticFeedback(3, 2);
                            v53Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        v53Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        v53Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (v53Var.f) {
                            v53Var.postDelayed(v53Var.h, 50L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                v53Var.n = false;
                v53Var.f = true;
                v53Var.h.run();
                return;
        }
    }
}
