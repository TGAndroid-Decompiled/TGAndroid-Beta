package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class au3 implements TextWatcher {
    public final int a;
    public final lu3 b;
    public final boolean c;
    public final cu3 d;

    public au3(cu3 cu3Var, int i, lu3 lu3Var, boolean z) {
        this.d = cu3Var;
        this.a = i;
        this.b = lu3Var;
        this.c = z;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        cu3 cu3Var = this.d;
        boolean z = cu3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                cu3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                lu3 lu3Var = this.b;
                lu3Var.setText(subSequence);
                lu3Var.setSelection(lu3Var.length());
                cu3Var.a = false;
            }
            cu3Var.b(editable);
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
        hn hnVar = cu3Var.y;
        if (hnVar != null && i > 0) {
            hnVar.a();
            cu3Var.c();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
