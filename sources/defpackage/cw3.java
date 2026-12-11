package defpackage;

import android.text.Editable;
public final class cw3 implements xkc {
    public final hw3 a;
    public final int b;
    public final int c;

    public cw3(hw3 hw3Var, int i, int i2) {
        this.a = hw3Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        hw3 hw3Var = this.a;
        Editable text = hw3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        hw3Var.setSelection(i, charSequence.length() + i);
    }
}
