package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class pz7 implements Runnable {
    public final byte a;
    public final qz7 b;

    public pz7(qz7 qz7Var, byte b) {
        this.a = b;
        this.b = qz7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qz7 qz7Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = qz7Var.q1;
                editTextBoldCursor.requestFocus();
                pm.J3(editTextBoldCursor);
                return;
            case 1:
                rua ruaVar = qz7Var.m1;
                if (ruaVar != null) {
                    ruaVar.run();
                }
                qz7Var.dismiss();
                return;
            default:
                int i = qz7Var.a;
                String str = qz7Var.k1.slug;
                HashMap hashMap = uy7.a;
                wi7 c0 = wi7.c0(i);
                c0.a.b(new zf7(c0, str, (byte) 14));
                return;
        }
    }
}
