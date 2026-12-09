package defpackage;

import android.text.InputFilter;
import android.widget.TextView;
public final class m14 extends kte {
    public final l14 a;

    public m14(TextView textView) {
        this.a = new l14(textView);
    }

    @Override
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        boolean z;
        if (tz3.j != null) {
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
        if (tz3.j != null) {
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
        if (tz3.j != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        l14 l14Var = this.a;
        if (!z2) {
            l14Var.c = z;
        } else {
            l14Var.c(z);
        }
    }
}
