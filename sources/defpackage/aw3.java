package defpackage;

import android.text.Editable;
public final class aw3 implements mkc {
    public final fw3 a;
    public final int b;
    public final int c;

    public aw3(fw3 fw3Var, int i, int i2) {
        this.a = fw3Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        fw3 fw3Var = this.a;
        Editable text = fw3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        fw3Var.setSelection(i, charSequence.length() + i);
    }
}
