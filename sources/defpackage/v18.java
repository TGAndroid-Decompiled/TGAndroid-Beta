package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class v18 implements Runnable {
    public final byte a;
    public final x18 b;

    public v18(x18 x18Var, byte b) {
        this.a = b;
        this.b = x18Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        x18 x18Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = x18Var.n1;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                return;
            case 1:
                x0b x0bVar = x18Var.j1;
                if (x0bVar != null) {
                    x0bVar.run();
                }
                x18Var.dismiss();
                return;
            default:
                int i = x18Var.a;
                String str = x18Var.h1.slug;
                HashMap hashMap = a18.a;
                wl7 a0 = wl7.a0(i);
                a0.a.b(new xe7(a0, str, (byte) 29));
                return;
        }
    }
}
