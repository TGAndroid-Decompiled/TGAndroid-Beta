package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class bc7 implements Runnable {
    public final byte a;
    public final pc7 b;
    public final EditText c;

    public bc7(pc7 pc7Var, EditText editText, byte b) {
        this.a = b;
        this.b = pc7Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        pc7 pc7Var = this.b;
        switch (b) {
            case 0:
                if (!pc7Var.t0) {
                    try {
                        Window window = pc7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        pc7Var.t0 = true;
                    } catch (Exception e) {
                        mf4.g(e, true);
                    }
                }
                bm.g3(new bc7(pc7Var, editText, (byte) 1), 100L);
                return;
            default:
                bm.H3(editText);
                if (pc7Var.W != null) {
                    pc7Var.b(pc7Var.r0);
                    pc7Var.X.setScaleX(pc7Var.W.getScaleX());
                    pc7Var.X.setScaleY(pc7Var.W.getScaleY());
                    return;
                }
                return;
        }
    }
}
