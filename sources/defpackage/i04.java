package defpackage;

import android.text.InputFilter;
import android.widget.TextView;
public final class i04 extends xpe {
    public final h04 a;

    public i04(TextView textView) {
        this.a = new h04(textView);
    }

    @Override
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        boolean z;
        if (qy3.j != null) {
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
        if (qy3.j != null) {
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
        if (qy3.j != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        h04 h04Var = this.a;
        if (!z2) {
            h04Var.c = z;
        } else {
            h04Var.c(z);
        }
    }
}
