package defpackage;

import android.text.Editable;
public final class tw3 implements cnc {
    public final yw3 a;
    public final int b;
    public final int c;

    public tw3(yw3 yw3Var, int i, int i2) {
        this.a = yw3Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        yw3 yw3Var = this.a;
        Editable text = yw3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        yw3Var.setSelection(i, charSequence.length() + i);
    }
}
