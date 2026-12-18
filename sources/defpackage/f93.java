package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
public final class f93 implements Runnable {
    public final byte a;
    public final i93 b;

    public f93(i93 i93Var, byte b) {
        this.a = b;
        this.b = i93Var;
    }

    @Override
    public final void run() {
        View view;
        byte b = this.a;
        i93 i93Var = this.b;
        switch (b) {
            case 0:
                if (i93Var.b == null && (view = i93Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        i93Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = i93Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || i93Var.e) {
                        try {
                            i93Var.performHapticFeedback(3, 2);
                            i93Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        i93Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        i93Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (i93Var.f) {
                            i93Var.postDelayed(i93Var.h, 50L);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                i93Var.n = false;
                i93Var.f = true;
                i93Var.h.run();
                return;
        }
    }
}
