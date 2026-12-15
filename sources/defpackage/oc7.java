package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class oc7 implements Runnable {
    public final byte a;
    public final cd7 b;
    public final EditText c;

    public oc7(cd7 cd7Var, EditText editText, byte b) {
        this.a = b;
        this.b = cd7Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        cd7 cd7Var = this.b;
        switch (b) {
            case 0:
                if (!cd7Var.t0) {
                    try {
                        Window window = cd7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        cd7Var.t0 = true;
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                }
                bm.g3(new oc7(cd7Var, editText, (byte) 1), 100L);
                return;
            default:
                bm.H3(editText);
                if (cd7Var.W != null) {
                    cd7Var.b(cd7Var.r0);
                    cd7Var.X.setScaleX(cd7Var.W.getScaleX());
                    cd7Var.X.setScaleY(cd7Var.W.getScaleY());
                    return;
                }
                return;
        }
    }
}
