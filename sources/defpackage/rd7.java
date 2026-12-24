package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class rd7 implements Runnable {
    public final byte a;
    public final fe7 b;
    public final EditText c;

    public rd7(fe7 fe7Var, EditText editText, byte b) {
        this.a = b;
        this.b = fe7Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        fe7 fe7Var = this.b;
        switch (b) {
            case 0:
                if (!fe7Var.t0) {
                    try {
                        Window window = fe7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        fe7Var.t0 = true;
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                }
                bm.h3(new rd7(fe7Var, editText, (byte) 1), 100L);
                return;
            default:
                bm.I3(editText);
                if (fe7Var.W != null) {
                    fe7Var.b(fe7Var.r0);
                    fe7Var.X.setScaleX(fe7Var.W.getScaleX());
                    fe7Var.X.setScaleY(fe7Var.W.getScaleY());
                    return;
                }
                return;
        }
    }
}
