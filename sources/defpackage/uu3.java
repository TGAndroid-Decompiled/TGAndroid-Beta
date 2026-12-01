package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class uu3 implements TextWatcher {
    public final int a;
    public final fv3 b;
    public final boolean c;
    public final wu3 d;

    public uu3(wu3 wu3Var, int i, fv3 fv3Var, boolean z) {
        this.d = wu3Var;
        this.a = i;
        this.b = fv3Var;
        this.c = z;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        wu3 wu3Var = this.d;
        boolean z = wu3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                wu3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                fv3 fv3Var = this.b;
                fv3Var.setText(subSequence);
                fv3Var.setSelection(fv3Var.length());
                wu3Var.a = false;
            }
            wu3Var.b(editable);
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
        gn gnVar = wu3Var.y;
        if (gnVar != null && i > 0) {
            gnVar.a();
            wu3Var.c();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
