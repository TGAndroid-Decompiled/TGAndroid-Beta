package defpackage;

import android.text.InputFilter;
import android.widget.TextView;
public final class h04 extends ype {
    public final g04 a;

    public h04(TextView textView) {
        this.a = new g04(textView);
    }

    @Override
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        boolean z;
        if (py3.j != null) {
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
        if (py3.j != null) {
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
        if (py3.j != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        g04 g04Var = this.a;
        if (!z2) {
            g04Var.c = z;
        } else {
            g04Var.c(z);
        }
    }
}
