package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class d87 implements Runnable {
    public final byte a;
    public final r87 b;
    public final EditText c;

    public d87(r87 r87Var, EditText editText, byte b) {
        this.a = b;
        this.b = r87Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        r87 r87Var = this.b;
        switch (b) {
            case 0:
                if (!r87Var.t0) {
                    try {
                        Window window = r87Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        r87Var.t0 = true;
                    } catch (Exception e) {
                        fd4.g(e, true);
                    }
                }
                hm.d3(new d87(r87Var, editText, (byte) 1), 100L);
                return;
            default:
                hm.E3(editText);
                if (r87Var.W != null) {
                    r87Var.b(r87Var.r0);
                    r87Var.X.setScaleX(r87Var.W.getScaleX());
                    r87Var.X.setScaleY(r87Var.W.getScaleY());
                    return;
                }
                return;
        }
    }
}
