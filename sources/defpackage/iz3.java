package defpackage;

import android.text.InputFilter;
import android.widget.TextView;
public final class iz3 extends sme {
    public final hz3 a;

    public iz3(TextView textView) {
        this.a = new hz3(textView);
    }

    @Override
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        boolean z;
        if (px3.j != null) {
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
        if (px3.j != null) {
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
        if (px3.j != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        hz3 hz3Var = this.a;
        if (!z2) {
            hz3Var.c = z;
        } else {
            hz3Var.c(z);
        }
    }
}
