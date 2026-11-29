package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class vu3 implements TextWatcher {
    public final int a;
    public final gv3 b;
    public final boolean c;
    public final xu3 d;

    public vu3(xu3 xu3Var, int i, gv3 gv3Var, boolean z) {
        this.d = xu3Var;
        this.a = i;
        this.b = gv3Var;
        this.c = z;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        xu3 xu3Var = this.d;
        boolean z = xu3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                xu3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                gv3 gv3Var = this.b;
                gv3Var.setText(subSequence);
                gv3Var.setSelection(gv3Var.length());
                xu3Var.a = false;
            }
            xu3Var.b(editable);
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
        io ioVar = xu3Var.y;
        if (ioVar != null && i > 0) {
            ioVar.a();
            xu3Var.c();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
