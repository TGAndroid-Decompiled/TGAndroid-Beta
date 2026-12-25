package defpackage;

import android.text.Editable;
public final class m04 implements cxc {
    public final r04 a;
    public final int b;
    public final int c;

    public m04(r04 r04Var, int i, int i2) {
        this.a = r04Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void a(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        r04 r04Var = this.a;
        Editable text = r04Var.getText();
        int i = this.b;
        text.replace(i, this.c, charSequence);
        r04Var.setSelection(i, charSequence.length() + i);
    }
}
