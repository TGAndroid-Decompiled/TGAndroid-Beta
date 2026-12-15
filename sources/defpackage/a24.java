package defpackage;

import android.text.InputFilter;
import android.widget.TextView;
public final class a24 extends nve {
    public final z14 a;

    public a24(TextView textView) {
        this.a = new z14(textView);
    }

    @Override
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        boolean z;
        if (i04.j != null) {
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
        if (i04.j != null) {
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
        if (i04.j != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        z14 z14Var = this.a;
        if (!z2) {
            z14Var.c = z;
        } else {
            z14Var.c(z);
        }
    }
}
