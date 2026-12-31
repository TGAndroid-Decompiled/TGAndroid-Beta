package defpackage;

import android.text.Editable;
public final class rv3 implements yjf {
    public final xv3 a;
    public final int b;
    public final int c;

    public rv3(xv3 xv3Var, int i, int i2) {
        this.a = xv3Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        xv3 xv3Var = this.a;
        Editable text = xv3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        xv3Var.setSelection(i, charSequence.length() + i);
    }
}
