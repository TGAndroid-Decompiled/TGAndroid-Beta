package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class fa7 implements Runnable {
    public final byte a;
    public final ta7 b;
    public final EditText c;

    public fa7(ta7 ta7Var, EditText editText, byte b) {
        this.a = b;
        this.b = ta7Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        ta7 ta7Var = this.b;
        switch (b) {
            case 0:
                if (!ta7Var.t0) {
                    try {
                        Window window = ta7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        ta7Var.t0 = true;
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                }
                ol.e3(new fa7(ta7Var, editText, (byte) 1), 100L);
                return;
            default:
                ol.F3(editText);
                if (ta7Var.W != null) {
                    ta7Var.b(ta7Var.r0);
                    ta7Var.X.setScaleX(ta7Var.W.getScaleX());
                    ta7Var.X.setScaleY(ta7Var.W.getScaleY());
                    return;
                }
                return;
        }
    }
}
