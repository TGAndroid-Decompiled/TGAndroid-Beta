package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
public final class o73 implements Runnable {
    public final byte a;
    public final r73 b;

    public o73(r73 r73Var, byte b) {
        this.a = b;
        this.b = r73Var;
    }

    @Override
    public final void run() {
        View view;
        byte b = this.a;
        r73 r73Var = this.b;
        switch (b) {
            case 0:
                if (r73Var.b == null && (view = r73Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        r73Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = r73Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || r73Var.e) {
                        try {
                            r73Var.performHapticFeedback(3, 2);
                            r73Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        r73Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        r73Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (r73Var.f) {
                            r73Var.postDelayed(r73Var.h, 50L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                r73Var.n = false;
                r73Var.f = true;
                r73Var.h.run();
                return;
        }
    }
}
