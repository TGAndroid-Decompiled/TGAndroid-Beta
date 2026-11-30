package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class j77 implements Runnable {
    public final byte a;
    public final x77 b;
    public final EditText c;

    public j77(x77 x77Var, EditText editText, byte b) {
        this.a = b;
        this.b = x77Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        x77 x77Var = this.b;
        switch (b) {
            case 0:
                if (!x77Var.t0) {
                    try {
                        Window window = x77Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        x77Var.t0 = true;
                    } catch (Exception e) {
                        yc4.g(e, true);
                    }
                }
                gl.e3(new j77(x77Var, editText, (byte) 1), 100L);
                return;
            default:
                gl.F3(editText);
                if (x77Var.W != null) {
                    x77Var.b(x77Var.r0);
                    x77Var.X.setScaleX(x77Var.W.getScaleX());
                    x77Var.X.setScaleY(x77Var.W.getScaleY());
                    return;
                }
                return;
        }
    }
}
