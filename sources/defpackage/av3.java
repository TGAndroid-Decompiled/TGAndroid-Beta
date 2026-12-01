package defpackage;

import android.text.Editable;
public final class av3 implements phc {
    public final fv3 a;
    public final int b;
    public final int c;

    public av3(fv3 fv3Var, int i, int i2) {
        this.a = fv3Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        fv3 fv3Var = this.a;
        Editable text = fv3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        fv3Var.setSelection(i, charSequence.length() + i);
    }
}
