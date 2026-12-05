package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
public final class g73 implements Runnable {
    public final byte a;
    public final j73 b;

    public g73(j73 j73Var, byte b) {
        this.a = b;
        this.b = j73Var;
    }

    @Override
    public final void run() {
        View view;
        byte b = this.a;
        j73 j73Var = this.b;
        switch (b) {
            case 0:
                if (j73Var.b == null && (view = j73Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        j73Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = j73Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || j73Var.e) {
                        try {
                            j73Var.performHapticFeedback(3, 2);
                            j73Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        j73Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        j73Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (j73Var.f) {
                            j73Var.postDelayed(j73Var.h, 50L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                j73Var.n = false;
                j73Var.f = true;
                j73Var.h.run();
                return;
        }
    }
}
