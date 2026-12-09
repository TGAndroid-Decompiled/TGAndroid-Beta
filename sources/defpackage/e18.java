package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class e18 implements Runnable {
    public final byte a;
    public final g18 b;

    public e18(g18 g18Var, byte b) {
        this.a = b;
        this.b = g18Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g18 g18Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = g18Var.n1;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                return;
            case 1:
                tza tzaVar = g18Var.j1;
                if (tzaVar != null) {
                    tzaVar.run();
                }
                g18Var.dismiss();
                return;
            default:
                int i = g18Var.a;
                String str = g18Var.h1.slug;
                HashMap hashMap = o08.a;
                ml7 a0 = ml7.a0(i);
                a0.a.b(new sk7(a0, str, (byte) 1));
                return;
        }
    }
}
