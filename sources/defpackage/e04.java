package defpackage;

import android.text.InputFilter;
import android.widget.TextView;
public final class e04 extends kne {
    public final d04 a;

    public e04(TextView textView) {
        this.a = new d04(textView);
    }

    @Override
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        boolean z;
        if (my3.j != null) {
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
        if (my3.j != null) {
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
        if (my3.j != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        d04 d04Var = this.a;
        if (!z2) {
            d04Var.c = z;
        } else {
            d04Var.c(z);
        }
    }
}
