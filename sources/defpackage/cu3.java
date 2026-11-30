package defpackage;

import android.text.Editable;
public final class cu3 implements gfc {
    public final hu3 a;
    public final int b;
    public final int c;

    public cu3(hu3 hu3Var, int i, int i2) {
        this.a = hu3Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        hu3 hu3Var = this.a;
        Editable text = hu3Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        hu3Var.setSelection(i, charSequence.length() + i);
    }
}
