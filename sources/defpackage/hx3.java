package defpackage;

import android.text.Editable;
public final class hx3 implements d8f {
    public final nx3 a;
    public final int b;
    public final int c;

    public hx3(nx3 nx3Var, int i, int i2) {
        this.a = nx3Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        nx3 nx3Var = this.a;
        Editable text = nx3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        nx3Var.setSelection(i, charSequence.length() + i);
    }
}
