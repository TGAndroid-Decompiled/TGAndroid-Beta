package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class g04 implements TextWatcher {
    public final int a;
    public final r04 b;
    public final boolean c;
    public final i04 d;

    public g04(i04 i04Var, int i, r04 r04Var, boolean z) {
        this.d = i04Var;
        this.a = i;
        this.b = r04Var;
        this.c = z;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        i04 i04Var = this.d;
        boolean z = i04Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                i04Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                r04 r04Var = this.b;
                r04Var.setText(subSequence);
                r04Var.setSelection(r04Var.length());
                i04Var.a = false;
            }
            i04Var.b(editable);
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
        jp jpVar = i04Var.y;
        if (jpVar != null && i > 0) {
            jpVar.a();
            i04Var.c();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
