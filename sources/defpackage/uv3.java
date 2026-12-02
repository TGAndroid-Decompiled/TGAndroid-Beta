package defpackage;

import android.text.Editable;
public final class uv3 implements qic {
    public final zv3 a;
    public final int b;
    public final int c;

    public uv3(zv3 zv3Var, int i, int i2) {
        this.a = zv3Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        zv3 zv3Var = this.a;
        Editable text = zv3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        zv3Var.setSelection(i, charSequence.length() + i);
    }
}
