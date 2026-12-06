package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class uv3 implements TextWatcher {
    public final int a;
    public final fw3 b;
    public final boolean c;
    public final wv3 d;

    public uv3(wv3 wv3Var, int i, fw3 fw3Var, boolean z) {
        this.d = wv3Var;
        this.a = i;
        this.b = fw3Var;
        this.c = z;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        wv3 wv3Var = this.d;
        boolean z = wv3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                wv3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                fw3 fw3Var = this.b;
                fw3Var.setText(subSequence);
                fw3Var.setSelection(fw3Var.length());
                wv3Var.a = false;
            }
            wv3Var.b(editable);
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
        zn znVar = wv3Var.y;
        if (znVar != null && i > 0) {
            znVar.a();
            wv3Var.c();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
