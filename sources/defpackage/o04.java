package defpackage;

import android.text.Editable;
public final class o04 implements kyc {
    public final t04 a;
    public final int b;
    public final int c;

    public o04(t04 t04Var, int i, int i2) {
        this.a = t04Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        t04 t04Var = this.a;
        Editable text = t04Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        t04Var.setSelection(i, charSequence.length() + i);
    }
}
