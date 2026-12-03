package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class ea7 implements Runnable {
    public final byte a;
    public final sa7 b;
    public final EditText c;

    public ea7(sa7 sa7Var, EditText editText, byte b) {
        this.a = b;
        this.b = sa7Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        sa7 sa7Var = this.b;
        switch (b) {
            case 0:
                if (!sa7Var.t0) {
                    try {
                        Window window = sa7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        sa7Var.t0 = true;
                    } catch (Exception e) {
                        ue4.g(e, true);
                    }
                }
                ol.e3(new ea7(sa7Var, editText, (byte) 1), 100L);
                return;
            default:
                ol.F3(editText);
                if (sa7Var.W != null) {
                    sa7Var.b(sa7Var.r0);
                    sa7Var.X.setScaleX(sa7Var.W.getScaleX());
                    sa7Var.X.setScaleY(sa7Var.W.getScaleY());
                    return;
                }
                return;
        }
    }
}
