package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class cx3 implements TextWatcher {
    public final int a;
    public final ox3 b;
    public final boolean c;
    public final ex3 d;

    public cx3(ex3 ex3Var, int i, ox3 ox3Var, boolean z) {
        this.d = ex3Var;
        this.a = i;
        this.b = ox3Var;
        this.c = z;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        ex3 ex3Var = this.d;
        boolean z = ex3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                ex3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                ox3 ox3Var = this.b;
                ox3Var.setText(subSequence);
                ox3Var.setSelection(ox3Var.length());
                ex3Var.a = false;
            }
            ex3Var.b(editable);
        }
        if (this.c) {
            while (true) {
                int indexOf = editable.toString().indexOf("\n");
                if (indexOf < 0) {
                    break;
                }
                editable.delete(indexOf, indexOf + 1);
            }
        }
        uo uoVar = ex3Var.y;
        if (uoVar != null && i > 0) {
            uoVar.a();
            ex3Var.c();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
