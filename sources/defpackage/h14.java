package defpackage;

import android.text.InputFilter;
import android.widget.TextView;
public final class h14 extends rse {
    public final g14 a;

    public h14(TextView textView) {
        this.a = new g14(textView);
    }

    @Override
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        boolean z;
        if (pz3.j != null) {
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
        if (pz3.j != null) {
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
        if (pz3.j != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        g14 g14Var = this.a;
        if (!z2) {
            g14Var.c = z;
        } else {
            g14Var.c(z);
        }
    }
}
