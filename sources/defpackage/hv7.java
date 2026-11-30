package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class hv7 implements Runnable {
    public final byte a;
    public final kv7 b;

    public hv7(kv7 kv7Var, byte b) {
        this.a = b;
        this.b = kv7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kv7 kv7Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = kv7Var.r1;
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                return;
            case 1:
                vta vtaVar = kv7Var.n1;
                if (vtaVar != null) {
                    vtaVar.run();
                }
                kv7Var.dismiss();
                return;
            default:
                int i = kv7Var.a;
                String str = kv7Var.l1.slug;
                HashMap hashMap = qu7.a;
                rg7 a0 = rg7.a0(i);
                a0.a.c(new aa7(a0, str, (byte) 23));
                return;
        }
    }
}
