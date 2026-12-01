package defpackage;

import java.util.HashMap;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class tx7 implements Runnable {
    public final byte a;
    public final wx7 b;

    public tx7(wx7 wx7Var, byte b) {
        this.a = b;
        this.b = wx7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wx7 wx7Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = wx7Var.n1;
                editTextBoldCursor.requestFocus();
                gl.F3(editTextBoldCursor);
                return;
            case 1:
                iwa iwaVar = wx7Var.j1;
                if (iwaVar != null) {
                    iwaVar.run();
                }
                wx7Var.dismiss();
                return;
            default:
                int i = wx7Var.a;
                String str = wx7Var.h1.slug;
                HashMap hashMap = dx7.a;
                vi7 a0 = vi7.a0(i);
                a0.a.c(new dc7(a0, str, (byte) 24));
                return;
        }
    }
}
