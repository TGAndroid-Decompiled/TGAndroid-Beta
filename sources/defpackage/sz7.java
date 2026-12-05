package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class sz7 implements Runnable {
    public final byte a;
    public final uz7 b;

    public sz7(uz7 uz7Var, byte b) {
        this.a = b;
        this.b = uz7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uz7 uz7Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = uz7Var.n1;
                editTextBoldCursor.requestFocus();
                pl.G3(editTextBoldCursor);
                return;
            case 1:
                pya pyaVar = uz7Var.j1;
                if (pyaVar != null) {
                    pyaVar.run();
                }
                uz7Var.dismiss();
                return;
            default:
                int i = uz7Var.a;
                String str = uz7Var.h1.slug;
                HashMap hashMap = cz7.a;
                ak7 a0 = ak7.a0(i);
                a0.a.b(new fd7(a0, str, (byte) 28));
                return;
        }
    }
}
