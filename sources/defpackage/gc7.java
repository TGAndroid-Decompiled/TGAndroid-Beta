package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class gc7 implements Runnable {
    public final byte a;
    public final vc7 b;
    public final EditText c;

    public gc7(vc7 vc7Var, EditText editText, byte b) {
        this.a = b;
        this.b = vc7Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        vc7 vc7Var = this.b;
        switch (b) {
            case 0:
                if (!vc7Var.w0) {
                    try {
                        Window window = vc7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        vc7Var.w0 = true;
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                }
                nm.i3(new gc7(vc7Var, editText, (byte) 1), 100L);
                return;
            default:
                nm.J3(editText);
                if (vc7Var.Z != null) {
                    vc7Var.b(vc7Var.u0);
                    vc7Var.a0.setScaleX(vc7Var.Z.getScaleX());
                    vc7Var.a0.setScaleY(vc7Var.Z.getScaleY());
                    return;
                }
                return;
        }
    }
}
