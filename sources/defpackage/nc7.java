package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class nc7 implements Runnable {
    public final byte a;
    public final bd7 b;
    public final EditText c;

    public nc7(bd7 bd7Var, EditText editText, byte b) {
        this.a = b;
        this.b = bd7Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        bd7 bd7Var = this.b;
        switch (b) {
            case 0:
                if (!bd7Var.t0) {
                    try {
                        Window window = bd7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        bd7Var.t0 = true;
                    } catch (Exception e) {
                        bg4.g(e, true);
                    }
                }
                bm.g3(new nc7(bd7Var, editText, (byte) 1), 100L);
                return;
            default:
                bm.H3(editText);
                if (bd7Var.W != null) {
                    bd7Var.b(bd7Var.r0);
                    bd7Var.X.setScaleX(bd7Var.W.getScaleX());
                    bd7Var.X.setScaleY(bd7Var.W.getScaleY());
                    return;
                }
                return;
        }
    }
}
