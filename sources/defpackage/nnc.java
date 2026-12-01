package defpackage;

import android.content.Context;
public final class nnc extends wnc {
    public final xnc u0;

    public nnc(xnc xncVar, Context context, boolean z, int i, ysb ysbVar) {
        super(i, ysbVar, context, z);
        this.u0 = xncVar;
    }

    @Override
    public final void f(float f, int i, int i2) {
        int i3;
        boolean z;
        super.f(f, i, i2);
        if (f <= 0.5f) {
            i3 = i;
        } else {
            i3 = i2;
        }
        if (i < i2) {
            z = true;
        } else {
            z = false;
        }
        this.u0.z(i3, z);
    }
}
