package defpackage;

import android.text.InputFilter;
import android.widget.TextView;
public final class d14 extends mse {
    public final c14 a;

    public d14(TextView textView) {
        this.a = new c14(textView);
    }

    @Override
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        boolean z;
        if (lz3.j != null) {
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
        if (lz3.j != null) {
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
        if (lz3.j != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        c14 c14Var = this.a;
        if (!z2) {
            c14Var.c = z;
        } else {
            c14Var.c(z);
        }
    }
}
