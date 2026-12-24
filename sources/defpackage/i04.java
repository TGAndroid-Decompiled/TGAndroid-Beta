package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class i04 implements TextWatcher {
    public final int a;
    public final t04 b;
    public final boolean c;
    public final k04 d;

    public i04(k04 k04Var, int i, t04 t04Var, boolean z) {
        this.d = k04Var;
        this.a = i;
        this.b = t04Var;
        this.c = z;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        k04 k04Var = this.d;
        boolean z = k04Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                k04Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                t04 t04Var = this.b;
                t04Var.setText(subSequence);
                t04Var.setSelection(t04Var.length());
                k04Var.a = false;
            }
            k04Var.b(editable);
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
        jp jpVar = k04Var.y;
        if (jpVar != null && i > 0) {
            jpVar.a();
            k04Var.c();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
