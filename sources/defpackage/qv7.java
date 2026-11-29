package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class qv7 implements Runnable {
    public final byte a;
    public final tv7 b;

    public qv7(tv7 tv7Var, byte b) {
        this.a = b;
        this.b = tv7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tv7 tv7Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = tv7Var.r1;
                editTextBoldCursor.requestFocus();
                hm.E3(editTextBoldCursor);
                return;
            case 1:
                eua euaVar = tv7Var.n1;
                if (euaVar != null) {
                    euaVar.run();
                }
                tv7Var.dismiss();
                return;
            default:
                int i = tv7Var.a;
                String str = tv7Var.l1.slug;
                HashMap hashMap = av7.a;
                nh7 a0 = nh7.a0(i);
                a0.a.c(new sa7(a0, str, (byte) 24));
                return;
        }
    }
}
