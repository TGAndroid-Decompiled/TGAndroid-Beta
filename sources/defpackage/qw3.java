package defpackage;

import android.text.Editable;
public final class qw3 implements qmc {
    public final vw3 a;
    public final int b;
    public final int c;

    public qw3(vw3 vw3Var, int i, int i2) {
        this.a = vw3Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        vw3 vw3Var = this.a;
        Editable text = vw3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        vw3Var.setSelection(i, charSequence.length() + i);
    }
}
