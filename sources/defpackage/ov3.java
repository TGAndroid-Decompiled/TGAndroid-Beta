package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class ov3 implements TextWatcher {
    public final int a;
    public final zv3 b;
    public final boolean c;
    public final qv3 d;

    public ov3(qv3 qv3Var, int i, zv3 zv3Var, boolean z) {
        this.d = qv3Var;
        this.a = i;
        this.b = zv3Var;
        this.c = z;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        qv3 qv3Var = this.d;
        boolean z = qv3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                qv3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                zv3 zv3Var = this.b;
                zv3Var.setText(subSequence);
                zv3Var.setSelection(zv3Var.length());
                qv3Var.a = false;
            }
            qv3Var.b(editable);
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
        tn tnVar = qv3Var.y;
        if (tnVar != null && i > 0) {
            tnVar.a();
            qv3Var.c();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
