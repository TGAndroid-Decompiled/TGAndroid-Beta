package defpackage;

import android.text.InputFilter;
import android.widget.TextView;
public final class a64 extends n7f {
    public final z54 a;

    public a64(TextView textView) {
        this.a = new z54(textView);
    }

    @Override
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        boolean z;
        if (i44.j != null) {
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
        if (i44.j != null) {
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
        if (i44.j != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        z54 z54Var = this.a;
        if (!z2) {
            z54Var.c = z;
        } else {
            z54Var.c(z);
        }
    }
}
