package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class i97 implements Runnable {
    public final byte a;
    public final w97 b;
    public final EditText c;

    public i97(w97 w97Var, EditText editText, byte b) {
        this.a = b;
        this.b = w97Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        w97 w97Var = this.b;
        switch (b) {
            case 0:
                if (!w97Var.w0) {
                    try {
                        Window window = w97Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        w97Var.w0 = true;
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                }
                pm.i3(new i97(w97Var, editText, (byte) 1), 100L);
                return;
            default:
                pm.J3(editText);
                if (w97Var.Z != null) {
                    w97Var.b(w97Var.u0);
                    w97Var.a0.setScaleX(w97Var.Z.getScaleX());
                    w97Var.a0.setScaleY(w97Var.Z.getScaleY());
                    return;
                }
                return;
        }
    }
}
