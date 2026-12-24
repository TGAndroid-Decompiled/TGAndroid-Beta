package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ca8 implements Runnable {
    public final byte a;
    public final ea8 b;

    public ca8(ea8 ea8Var, byte b) {
        this.a = b;
        this.b = ea8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ea8 ea8Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = ea8Var.q1;
                editTextBoldCursor.requestFocus();
                cn.I3(editTextBoldCursor);
                return;
            case 1:
                tab tabVar = ea8Var.m1;
                if (tabVar != null) {
                    tabVar.run();
                }
                ea8Var.dismiss();
                return;
            default:
                int i = ea8Var.a;
                String str = ea8Var.k1.slug;
                HashMap hashMap = g98.a;
                et7 a0 = et7.a0(i);
                a0.a.b(new ar7(a0, str, (byte) 12));
                return;
        }
    }
}
