package defpackage;

import android.text.Editable;
public final class bv3 implements shc {
    public final gv3 a;
    public final int b;
    public final int c;

    public bv3(gv3 gv3Var, int i, int i2) {
        this.a = gv3Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        gv3 gv3Var = this.a;
        Editable text = gv3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        gv3Var.setSelection(i, charSequence.length() + i);
    }
}
