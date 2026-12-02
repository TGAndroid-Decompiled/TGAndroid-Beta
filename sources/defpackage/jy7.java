package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class jy7 implements Runnable {
    public final byte a;
    public final my7 b;

    public jy7(my7 my7Var, byte b) {
        this.a = b;
        this.b = my7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        my7 my7Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = my7Var.n1;
                editTextBoldCursor.requestFocus();
                ol.F3(editTextBoldCursor);
                return;
            case 1:
                bxa bxaVar = my7Var.j1;
                if (bxaVar != null) {
                    bxaVar.run();
                }
                my7Var.dismiss();
                return;
            default:
                int i = my7Var.a;
                String str = my7Var.h1.slug;
                HashMap hashMap = tx7.a;
                pj7 a0 = pj7.a0(i);
                a0.a.c(new wc7(a0, str, (byte) 24));
                return;
        }
    }
}
