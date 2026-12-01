package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class sx7 implements Runnable {
    public final byte a;
    public final vx7 b;

    public sx7(vx7 vx7Var, byte b) {
        this.a = b;
        this.b = vx7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vx7 vx7Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = vx7Var.n1;
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                return;
            case 1:
                hwa hwaVar = vx7Var.j1;
                if (hwaVar != null) {
                    hwaVar.run();
                }
                vx7Var.dismiss();
                return;
            default:
                int i = vx7Var.a;
                String str = vx7Var.h1.slug;
                HashMap hashMap = cx7.a;
                vi7 a0 = vi7.a0(i);
                a0.a.c(new dc7(a0, str, (byte) 23));
                return;
        }
    }
}
