package defpackage;

import android.text.Editable;
public final class gz3 implements yvc {
    public final lz3 a;
    public final int b;
    public final int c;

    public gz3(lz3 lz3Var, int i, int i2) {
        this.a = lz3Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        lz3 lz3Var = this.a;
        Editable text = lz3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        lz3Var.setSelection(i, charSequence.length() + i);
    }
}
