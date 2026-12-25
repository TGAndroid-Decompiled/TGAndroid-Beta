package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class e98 implements Runnable {
    public final byte a;
    public final g98 b;

    public e98(g98 g98Var, byte b) {
        this.a = b;
        this.b = g98Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g98 g98Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = g98Var.q1;
                editTextBoldCursor.requestFocus();
                cn.I3(editTextBoldCursor);
                return;
            case 1:
                u9b u9bVar = g98Var.m1;
                if (u9bVar != null) {
                    u9bVar.run();
                }
                g98Var.dismiss();
                return;
            default:
                int i = g98Var.a;
                String str = g98Var.k1.slug;
                HashMap hashMap = j88.a;
                qs7 a0 = qs7.a0(i);
                a0.a.b(new wq7(a0, str, (byte) 11));
                return;
        }
    }
}
