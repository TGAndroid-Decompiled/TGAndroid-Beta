package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class t08 implements Runnable {
    public final byte a;
    public final v08 b;

    public t08(v08 v08Var, byte b) {
        this.a = b;
        this.b = v08Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v08 v08Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = v08Var.n1;
                editTextBoldCursor.requestFocus();
                am.H3(editTextBoldCursor);
                return;
            case 1:
                nza nzaVar = v08Var.j1;
                if (nzaVar != null) {
                    nzaVar.run();
                }
                v08Var.dismiss();
                return;
            default:
                int i = v08Var.a;
                String str = v08Var.h1.slug;
                HashMap hashMap = b08.a;
                zk7 a0 = zk7.a0(i);
                a0.a.b(new fk7(a0, str, (byte) 1));
                return;
        }
    }
}
