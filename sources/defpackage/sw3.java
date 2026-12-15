package defpackage;

import android.text.Editable;
public final class sw3 implements xmc {
    public final xw3 a;
    public final int b;
    public final int c;

    public sw3(xw3 xw3Var, int i, int i2) {
        this.a = xw3Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        xw3 xw3Var = this.a;
        Editable text = xw3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        xw3Var.setSelection(i, charSequence.length() + i);
    }
}
