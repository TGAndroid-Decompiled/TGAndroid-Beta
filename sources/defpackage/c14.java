package defpackage;

import android.text.InputFilter;
import android.widget.TextView;
public final class c14 extends wqe {
    public final b14 a;

    public c14(TextView textView) {
        this.a = new b14(textView);
    }

    @Override
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        boolean z;
        if (jz3.j != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return inputFilterArr;
        }
        return this.a.a(inputFilterArr);
    }

    @Override
    public final void b(boolean z) {
        boolean z2;
        if (jz3.j != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            return;
        }
        this.a.b(z);
    }

    @Override
    public final void c(boolean z) {
        boolean z2;
        if (jz3.j != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        b14 b14Var = this.a;
        if (!z2) {
            b14Var.c = z;
        } else {
            b14Var.c(z);
        }
    }
}
