package defpackage;

import android.content.Context;
public final class clc extends llc {
    public final mlc u0;

    public clc(mlc mlcVar, Context context, boolean z, int i, kqb kqbVar) {
        super(i, kqbVar, context, z);
        this.u0 = mlcVar;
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
        this.u0.A(i3, z);
    }
}
