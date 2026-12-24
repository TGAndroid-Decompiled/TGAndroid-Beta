package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class o38 implements Runnable {
    public final byte a;
    public final q38 b;

    public o38(q38 q38Var, byte b) {
        this.a = b;
        this.b = q38Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q38 q38Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = q38Var.n1;
                editTextBoldCursor.requestFocus();
                bm.I3(editTextBoldCursor);
                return;
            case 1:
                y2b y2bVar = q38Var.j1;
                if (y2bVar != null) {
                    y2bVar.run();
                }
                q38Var.dismiss();
                return;
            default:
                int i = q38Var.a;
                String str = q38Var.h1.slug;
                HashMap hashMap = t28.a;
                en7 a0 = en7.a0(i);
                a0.a.b(new im7(a0, str, (byte) 3));
                return;
        }
    }
}
