package defpackage;

import android.text.InputFilter;
import android.widget.TextView;
public final class lz3 extends uoe {
    public final kz3 a;

    public lz3(TextView textView) {
        this.a = new kz3(textView);
    }

    @Override
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        boolean z;
        if (sx3.j != null) {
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
        if (sx3.j != null) {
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
        if (sx3.j != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        kz3 kz3Var = this.a;
        if (!z2) {
            kz3Var.c = z;
        } else {
            kz3Var.c(z);
        }
    }
}
