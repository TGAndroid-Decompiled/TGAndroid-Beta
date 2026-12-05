package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class qv3 implements TextWatcher {
    public final int a;
    public final bw3 b;
    public final boolean c;
    public final sv3 d;

    public qv3(sv3 sv3Var, int i, bw3 bw3Var, boolean z) {
        this.d = sv3Var;
        this.a = i;
        this.b = bw3Var;
        this.c = z;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        sv3 sv3Var = this.d;
        boolean z = sv3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                sv3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                bw3 bw3Var = this.b;
                bw3Var.setText(subSequence);
                bw3Var.setSelection(bw3Var.length());
                sv3Var.a = false;
            }
            sv3Var.b(editable);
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
        un unVar = sv3Var.y;
        if (unVar != null && i > 0) {
            unVar.a();
            sv3Var.c();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
