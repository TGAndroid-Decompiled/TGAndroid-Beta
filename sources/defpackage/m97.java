package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class m97 implements Runnable {
    public final byte a;
    public final aa7 b;
    public final EditText c;

    public m97(aa7 aa7Var, EditText editText, byte b) {
        this.a = b;
        this.b = aa7Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        aa7 aa7Var = this.b;
        switch (b) {
            case 0:
                if (!aa7Var.t0) {
                    try {
                        Window window = aa7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        aa7Var.t0 = true;
                    } catch (Exception e) {
                        ae4.g(e, true);
                    }
                }
                gl.e3(new m97(aa7Var, editText, (byte) 1), 100L);
                return;
            default:
                gl.F3(editText);
                if (aa7Var.W != null) {
                    aa7Var.b(aa7Var.r0);
                    aa7Var.X.setScaleX(aa7Var.W.getScaleX());
                    aa7Var.X.setScaleY(aa7Var.W.getScaleY());
                    return;
                }
                return;
        }
    }
}
