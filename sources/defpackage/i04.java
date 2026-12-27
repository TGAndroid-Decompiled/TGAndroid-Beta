package defpackage;

import android.text.Editable;
public final class i04 implements qhe {
    public final o04 a;
    public final int b;
    public final int c;

    public i04(o04 o04Var, int i, int i2) {
        this.a = o04Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        o04 o04Var = this.a;
        Editable text = o04Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        o04Var.setSelection(i, charSequence.length() + i);
    }
}
