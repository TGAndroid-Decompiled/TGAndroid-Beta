package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class c04 implements TextWatcher {
    public final int a;
    public final o04 b;
    public final boolean c;
    public final e04 d;

    public c04(e04 e04Var, int i, o04 o04Var, boolean z) {
        this.d = e04Var;
        this.a = i;
        this.b = o04Var;
        this.c = z;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        e04 e04Var = this.d;
        boolean z = e04Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                e04Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                o04 o04Var = this.b;
                o04Var.setText(subSequence);
                o04Var.setSelection(o04Var.length());
                e04Var.a = false;
            }
            e04Var.b(editable);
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
        hp hpVar = e04Var.y;
        if (hpVar != null && i > 0) {
            hpVar.a();
            e04Var.c();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
