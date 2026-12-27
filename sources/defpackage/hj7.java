package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class hj7 implements Runnable {
    public final byte a;
    public final vj7 b;
    public final EditText c;

    public hj7(vj7 vj7Var, EditText editText, byte b) {
        this.a = b;
        this.b = vj7Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        vj7 vj7Var = this.b;
        switch (b) {
            case 0:
                if (!vj7Var.w0) {
                    try {
                        Window window = vj7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        vj7Var.w0 = true;
                    } catch (Exception e) {
                        mk4.g(e, true);
                    }
                }
                an.i3(new hj7(vj7Var, editText, (byte) 1), 100L);
                return;
            default:
                an.J3(editText);
                if (vj7Var.Z != null) {
                    vj7Var.b(vj7Var.u0);
                    vj7Var.a0.setScaleX(vj7Var.Z.getScaleX());
                    vj7Var.a0.setScaleY(vj7Var.Z.getScaleY());
                    return;
                }
                return;
        }
    }
}
