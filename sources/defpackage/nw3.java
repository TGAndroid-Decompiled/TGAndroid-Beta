package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
public final class nw3 implements TextWatcher {
    public final int a;
    public final yw3 b;
    public final boolean c;
    public final pw3 d;

    public nw3(pw3 pw3Var, int i, yw3 yw3Var, boolean z) {
        this.d = pw3Var;
        this.a = i;
        this.b = yw3Var;
        this.c = z;
    }

    @Override
    public final void afterTextChanged(Editable editable) {
        pw3 pw3Var = this.d;
        boolean z = pw3Var.a;
        int i = this.a;
        if (!z) {
            if (i > 0 && editable != null && editable.length() > i) {
                pw3Var.a = true;
                CharSequence subSequence = editable.subSequence(0, i);
                yw3 yw3Var = this.b;
                yw3Var.setText(subSequence);
                yw3Var.setSelection(yw3Var.length());
                pw3Var.a = false;
            }
            pw3Var.b(editable);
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
        io ioVar = pw3Var.y;
        if (ioVar != null && i > 0) {
            ioVar.a();
            pw3Var.c();
        }
    }

    @Override
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
