package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class qa7 implements Runnable {
    public final byte a;
    public final eb7 b;
    public final EditText c;

    public qa7(eb7 eb7Var, EditText editText, byte b) {
        this.a = b;
        this.b = eb7Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        eb7 eb7Var = this.b;
        switch (b) {
            case 0:
                if (!eb7Var.t0) {
                    try {
                        Window window = eb7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        eb7Var.t0 = true;
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                }
                pl.f3(new qa7(eb7Var, editText, (byte) 1), 100L);
                return;
            default:
                pl.G3(editText);
                if (eb7Var.W != null) {
                    eb7Var.b(eb7Var.r0);
                    eb7Var.X.setScaleX(eb7Var.W.getScaleX());
                    eb7Var.X.setScaleY(eb7Var.W.getScaleY());
                    return;
                }
                return;
        }
    }
}
