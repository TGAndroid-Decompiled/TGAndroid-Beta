package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class qc7 implements Runnable {
    public final byte a;
    public final ed7 b;
    public final EditText c;

    public qc7(ed7 ed7Var, EditText editText, byte b) {
        this.a = b;
        this.b = ed7Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        ed7 ed7Var = this.b;
        switch (b) {
            case 0:
                if (!ed7Var.t0) {
                    try {
                        Window window = ed7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        ed7Var.t0 = true;
                    } catch (Exception e) {
                        cg4.g(e, true);
                    }
                }
                bm.g3(new qc7(ed7Var, editText, (byte) 1), 100L);
                return;
            default:
                bm.H3(editText);
                if (ed7Var.W != null) {
                    ed7Var.b(ed7Var.r0);
                    ed7Var.X.setScaleX(ed7Var.W.getScaleX());
                    ed7Var.X.setScaleY(ed7Var.W.getScaleY());
                    return;
                }
                return;
        }
    }
}
