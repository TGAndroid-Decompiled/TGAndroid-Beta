package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class cj7 implements Runnable {
    public final byte a;
    public final qj7 b;
    public final EditText c;

    public cj7(qj7 qj7Var, EditText editText, byte b) {
        this.a = b;
        this.b = qj7Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        qj7 qj7Var = this.b;
        switch (b) {
            case 0:
                if (!qj7Var.w0) {
                    try {
                        Window window = qj7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        qj7Var.w0 = true;
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                }
                cn.h3(new cj7(qj7Var, editText, (byte) 1), 100L);
                return;
            default:
                cn.I3(editText);
                if (qj7Var.Z != null) {
                    qj7Var.b(qj7Var.u0);
                    qj7Var.a0.setScaleX(qj7Var.Z.getScaleX());
                    qj7Var.a0.setScaleY(qj7Var.Z.getScaleY());
                    return;
                }
                return;
        }
    }
}
