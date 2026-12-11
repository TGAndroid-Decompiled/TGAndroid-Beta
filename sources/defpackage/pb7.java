package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class pb7 implements Runnable {
    public final byte a;
    public final dc7 b;
    public final EditText c;

    public pb7(dc7 dc7Var, EditText editText, byte b) {
        this.a = b;
        this.b = dc7Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        dc7 dc7Var = this.b;
        switch (b) {
            case 0:
                if (!dc7Var.t0) {
                    try {
                        Window window = dc7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        dc7Var.t0 = true;
                    } catch (Exception e) {
                        lf4.g(e, true);
                    }
                }
                am.g3(new pb7(dc7Var, editText, (byte) 1), 100L);
                return;
            default:
                am.H3(editText);
                if (dc7Var.W != null) {
                    dc7Var.b(dc7Var.r0);
                    dc7Var.X.setScaleX(dc7Var.W.getScaleX());
                    dc7Var.X.setScaleY(dc7Var.W.getScaleY());
                    return;
                }
                return;
        }
    }
}
