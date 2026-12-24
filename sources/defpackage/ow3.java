package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class ow3 implements TextWatcher {
    public final int a;
    public final zw3 b;
    public final boolean c;
    public final qw3 d;

    public ow3(qw3 qw3Var, int i, zw3 zw3Var, boolean z) {
        this.d = qw3Var;
        this.a = i;
        this.b = zw3Var;
        this.c = z;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        qw3 qw3Var = this.d;
        boolean z = qw3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                qw3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                zw3 zw3Var = this.b;
                zw3Var.setText(subSequence);
                zw3Var.setSelection(zw3Var.length());
                qw3Var.a = false;
            }
            qw3Var.b(editable);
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
        io ioVar = qw3Var.y;
        if (ioVar != null && i > 0) {
            ioVar.a();
            qw3Var.c();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
