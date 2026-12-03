package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class ga7 implements Runnable {
    public final byte a;
    public final ua7 b;
    public final EditText c;

    public ga7(ua7 ua7Var, EditText editText, byte b) {
        this.a = b;
        this.b = ua7Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        ua7 ua7Var = this.b;
        switch (b) {
            case 0:
                if (!ua7Var.t0) {
                    try {
                        Window window = ua7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        ua7Var.t0 = true;
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                }
                pl.f3(new ga7(ua7Var, editText, (byte) 1), 100L);
                return;
            default:
                pl.G3(editText);
                if (ua7Var.W != null) {
                    ua7Var.b(ua7Var.r0);
                    ua7Var.X.setScaleX(ua7Var.W.getScaleX());
                    ua7Var.X.setScaleY(ua7Var.W.getScaleY());
                    return;
                }
                return;
        }
    }
}
