package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class md7 implements Runnable {
    public final byte a;
    public final be7 b;
    public final EditText c;

    public md7(be7 be7Var, EditText editText, byte b) {
        this.a = b;
        this.b = be7Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        be7 be7Var = this.b;
        switch (b) {
            case 0:
                if (!be7Var.w0) {
                    try {
                        Window window = be7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        be7Var.w0 = true;
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                }
                nm.i3(new md7(be7Var, editText, (byte) 1), 100L);
                return;
            default:
                nm.J3(editText);
                if (be7Var.Z != null) {
                    be7Var.b(be7Var.u0);
                    be7Var.a0.setScaleX(be7Var.Z.getScaleX());
                    be7Var.a0.setScaleY(be7Var.Z.getScaleY());
                    return;
                }
                return;
        }
    }
}
