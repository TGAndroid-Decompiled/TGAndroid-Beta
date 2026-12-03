package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class iy7 implements Runnable {
    public final byte a;
    public final ly7 b;

    public iy7(ly7 ly7Var, byte b) {
        this.a = b;
        this.b = ly7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ly7 ly7Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = ly7Var.n1;
                editTextBoldCursor.requestFocus();
                ol.F3(editTextBoldCursor);
                return;
            case 1:
                axa axaVar = ly7Var.j1;
                if (axaVar != null) {
                    axaVar.run();
                }
                ly7Var.dismiss();
                return;
            default:
                int i = ly7Var.a;
                String str = ly7Var.h1.slug;
                HashMap hashMap = sx7.a;
                oj7 a0 = oj7.a0(i);
                a0.a.c(new vc7(a0, str, (byte) 24));
                return;
        }
    }
}
