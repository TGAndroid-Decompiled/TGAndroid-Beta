package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class m88 implements Runnable {
    public final byte a;
    public final o88 b;

    public m88(o88 o88Var, byte b) {
        this.a = b;
        this.b = o88Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o88 o88Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = o88Var.q1;
                editTextBoldCursor.requestFocus();
                cm.H3(editTextBoldCursor);
                return;
            case 1:
                u8b u8bVar = o88Var.m1;
                if (u8bVar != null) {
                    u8bVar.run();
                }
                o88Var.dismiss();
                return;
            default:
                int i = o88Var.a;
                String str = o88Var.k1.slug;
                HashMap hashMap = r78.a;
                sr7 a0 = sr7.a0(i);
                a0.a.b(new dq7(a0, str, (byte) 10));
                return;
        }
    }
}
