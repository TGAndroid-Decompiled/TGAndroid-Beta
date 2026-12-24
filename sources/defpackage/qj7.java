package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class qj7 implements Runnable {
    public final byte a;
    public final fk7 b;
    public final EditText c;

    public qj7(fk7 fk7Var, EditText editText, byte b) {
        this.a = b;
        this.b = fk7Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        fk7 fk7Var = this.b;
        switch (b) {
            case 0:
                if (!fk7Var.w0) {
                    try {
                        Window window = fk7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        fk7Var.w0 = true;
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                }
                cn.h3(new qj7(fk7Var, editText, (byte) 1), 100L);
                return;
            default:
                cn.I3(editText);
                if (fk7Var.Z != null) {
                    fk7Var.b(fk7Var.u0);
                    fk7Var.a0.setScaleX(fk7Var.Z.getScaleX());
                    fk7Var.a0.setScaleY(fk7Var.Z.getScaleY());
                    return;
                }
                return;
        }
    }
}
