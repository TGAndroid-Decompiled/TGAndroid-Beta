package defpackage;

import android.text.Editable;
public final class gu3 implements ngc {
    public final lu3 a;
    public final int b;
    public final int c;

    public gu3(lu3 lu3Var, int i, int i2) {
        this.a = lu3Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        lu3 lu3Var = this.a;
        Editable text = lu3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        lu3Var.setSelection(i, charSequence.length() + i);
    }
}
