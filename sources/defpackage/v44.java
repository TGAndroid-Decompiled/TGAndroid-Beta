package defpackage;

import android.text.InputFilter;
import android.widget.TextView;
public final class v44 extends f6f {
    public final u44 a;

    public v44(TextView textView) {
        this.a = new u44(textView);
    }

    @Override
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        boolean z;
        if (c34.j != null) {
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
        if (c34.j != null) {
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
        if (c34.j != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        u44 u44Var = this.a;
        if (!z2) {
            u44Var.c = z;
        } else {
            u44Var.c(z);
        }
    }
}
