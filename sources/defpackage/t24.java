package defpackage;

import android.text.InputFilter;
import android.widget.TextView;
public final class t24 extends rmh {
    public final s24 a;

    public t24(TextView textView) {
        this.a = new s24(textView);
    }

    @Override
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        boolean z;
        if (d14.j != null) {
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
        if (d14.j != null) {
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
        if (d14.j != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        s24 s24Var = this.a;
        if (!z2) {
            s24Var.c = z;
        } else {
            s24Var.c(z);
        }
    }
}
