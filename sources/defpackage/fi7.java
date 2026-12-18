package defpackage;

import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
public final class fi7 implements Runnable {
    public final byte a;
    public final ui7 b;
    public final EditText c;

    public fi7(ui7 ui7Var, EditText editText, byte b) {
        this.a = b;
        this.b = ui7Var;
        this.c = editText;
    }

    @Override
    public final void run() {
        byte b = this.a;
        EditText editText = this.c;
        ui7 ui7Var = this.b;
        switch (b) {
            case 0:
                if (!ui7Var.w0) {
                    try {
                        Window window = ui7Var.getWindow();
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags &= -131073;
                        window.setAttributes(attributes);
                        ui7Var.w0 = true;
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                }
                cm.g3(new fi7(ui7Var, editText, (byte) 1), 100L);
                return;
            default:
                cm.H3(editText);
                if (ui7Var.Z != null) {
                    ui7Var.b(ui7Var.u0);
                    ui7Var.a0.setScaleX(ui7Var.Z.getScaleX());
                    ui7Var.a0.setScaleY(ui7Var.Z.getScaleY());
                    return;
                }
                return;
        }
    }
}
