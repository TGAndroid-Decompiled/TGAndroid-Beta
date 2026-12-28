package defpackage;

import android.text.InputFilter;
import android.widget.TextView;
public final class s24 extends djh {
    public final r24 a;

    public s24(TextView textView) {
        this.a = new r24(textView);
    }

    @Override
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        boolean z;
        if (c14.j != null) {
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
        if (c14.j != null) {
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
        if (c14.j != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        r24 r24Var = this.a;
        if (!z2) {
            r24Var.c = z;
        } else {
            r24Var.c(z);
        }
    }
}
