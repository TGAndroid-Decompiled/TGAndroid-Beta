package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class l97 implements Runnable {
    public final byte a;
    public final z97 b;
    public final EditText c;

    public l97(z97 z97Var, EditText editText, byte b) {
        this.a = b;
        this.b = z97Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        z97 z97Var = this.b;
        switch (b) {
            case 0:
                if (!z97Var.t0) {
                    try {
                        Window window = z97Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        z97Var.t0 = true;
                    } catch (Exception e) {
                        zd4.g(e, true);
                    }
                }
                gl.e3(new l97(z97Var, editText, (byte) 1), 100L);
                return;
            default:
                gl.F3(editText);
                if (z97Var.W != null) {
                    z97Var.b(z97Var.r0);
                    z97Var.X.setScaleX(z97Var.W.getScaleX());
                    z97Var.X.setScaleY(z97Var.W.getScaleY());
                    return;
                }
                return;
        }
    }
}
