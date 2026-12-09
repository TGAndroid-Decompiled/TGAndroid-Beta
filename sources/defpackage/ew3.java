package defpackage;

import android.text.Editable;
public final class ew3 implements glc {
    public final jw3 a;
    public final int b;
    public final int c;

    public ew3(jw3 jw3Var, int i, int i2) {
        this.a = jw3Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        jw3 jw3Var = this.a;
        Editable text = jw3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        jw3Var.setSelection(i, charSequence.length() + i);
    }
}
