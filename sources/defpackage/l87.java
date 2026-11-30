package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class l87 implements Runnable {
    public final byte a;
    public final z87 b;
    public final EditText c;

    public l87(z87 z87Var, EditText editText, byte b) {
        this.a = b;
        this.b = z87Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        z87 z87Var = this.b;
        switch (b) {
            case 0:
                if (!z87Var.t0) {
                    try {
                        Window window = z87Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        z87Var.t0 = true;
                    } catch (Exception e) {
                        ed4.g(e, true);
                    }
                }
                hl.e3(new l87(z87Var, editText, (byte) 1), 100L);
                return;
            default:
                hl.F3(editText);
                if (z87Var.W != null) {
                    z87Var.b(z87Var.r0);
                    z87Var.X.setScaleX(z87Var.W.getScaleX());
                    z87Var.X.setScaleY(z87Var.W.getScaleY());
                    return;
                }
                return;
        }
    }
}
