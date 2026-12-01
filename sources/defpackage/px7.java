package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class px7 implements Runnable {
    public final byte a;
    public final sx7 b;

    public px7(sx7 sx7Var, byte b) {
        this.a = b;
        this.b = sx7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sx7 sx7Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = sx7Var.n1;
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                return;
            case 1:
                ewa ewaVar = sx7Var.j1;
                if (ewaVar != null) {
                    ewaVar.run();
                }
                sx7Var.dismiss();
                return;
            default:
                int i = sx7Var.a;
                String str = sx7Var.h1.slug;
                HashMap hashMap = zw7.a;
                ui7 a0 = ui7.a0(i);
                a0.a.c(new dc7(a0, str, (byte) 23));
                return;
        }
    }
}
