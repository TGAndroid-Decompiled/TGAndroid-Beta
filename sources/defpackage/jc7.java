package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class jc7 implements Runnable {
    public final byte a;
    public final yc7 b;
    public final EditText c;

    public jc7(yc7 yc7Var, EditText editText, byte b) {
        this.a = b;
        this.b = yc7Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        yc7 yc7Var = this.b;
        switch (b) {
            case 0:
                if (!yc7Var.t0) {
                    try {
                        Window window = yc7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        yc7Var.t0 = true;
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                }
                bm.g3(new jc7(yc7Var, editText, (byte) 1), 100L);
                return;
            default:
                bm.H3(editText);
                if (yc7Var.W != null) {
                    yc7Var.b(yc7Var.r0);
                    yc7Var.X.setScaleX(yc7Var.W.getScaleX());
                    yc7Var.X.setScaleY(yc7Var.W.getScaleY());
                    return;
                }
                return;
        }
    }
}
