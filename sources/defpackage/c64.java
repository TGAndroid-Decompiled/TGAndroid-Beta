package defpackage;

import android.text.InputFilter;
import android.widget.TextView;
public final class c64 extends s8f {
    public final b64 a;

    public c64(TextView textView) {
        this.a = new b64(textView);
    }

    @Override
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        boolean z;
        if (k44.j != null) {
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
        if (k44.j != null) {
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
        if (k44.j != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        b64 b64Var = this.a;
        if (!z2) {
            b64Var.c = z;
        } else {
            b64Var.c(z);
        }
    }
}
