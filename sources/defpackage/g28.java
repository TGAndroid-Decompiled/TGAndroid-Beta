package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class g28 implements Runnable {
    public final byte a;
    public final i28 b;

    public g28(i28 i28Var, byte b) {
        this.a = b;
        this.b = i28Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i28 i28Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = i28Var.q1;
                editTextBoldCursor.requestFocus();
                nm.J3(editTextBoldCursor);
                return;
            case 1:
                lza lzaVar = i28Var.m1;
                if (lzaVar != null) {
                    lzaVar.run();
                }
                i28Var.dismiss();
                return;
            default:
                int i = i28Var.a;
                String str = i28Var.k1.slug;
                HashMap hashMap = l18.a;
                xl7 b0 = xl7.b0(i);
                b0.a.b(new yj7(b0, str, (byte) 11));
                return;
        }
    }
}
