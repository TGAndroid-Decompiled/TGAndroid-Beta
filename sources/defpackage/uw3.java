package defpackage;

import android.text.Editable;
public final class uw3 implements cqc {
    public final zw3 a;
    public final int b;
    public final int c;

    public uw3(zw3 zw3Var, int i, int i2) {
        this.a = zw3Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        zw3 zw3Var = this.a;
        Editable text = zw3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        zw3Var.setSelection(i, charSequence.length() + i);
    }
}
