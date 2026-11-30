package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ow7 implements Runnable {
    public final byte a;
    public final rw7 b;

    public ow7(rw7 rw7Var, byte b) {
        this.a = b;
        this.b = rw7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rw7 rw7Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = rw7Var.r1;
                editTextBoldCursor.requestFocus();
                hl.F3(editTextBoldCursor);
                return;
            case 1:
                dva dvaVar = rw7Var.n1;
                if (dvaVar != null) {
                    dvaVar.run();
                }
                rw7Var.dismiss();
                return;
            default:
                int i = rw7Var.a;
                String str = rw7Var.l1.slug;
                HashMap hashMap = yv7.a;
                uh7 a0 = uh7.a0(i);
                a0.a.c(new ya7(a0, str, (byte) 24));
                return;
        }
    }
}
