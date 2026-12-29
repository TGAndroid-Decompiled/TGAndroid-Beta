package defpackage;

import android.text.Editable;
public final class ix3 implements ubf {
    public final ox3 a;
    public final int b;
    public final int c;

    public ix3(ox3 ox3Var, int i, int i2) {
        this.a = ox3Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        ox3 ox3Var = this.a;
        Editable text = ox3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        ox3Var.setSelection(i, charSequence.length() + i);
    }
}
