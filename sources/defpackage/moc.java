package defpackage;

import android.content.Context;
public final class moc extends voc {
    public final woc u0;

    public moc(woc wocVar, Context context, boolean z, int i, stb stbVar) {
        super(i, stbVar, context, z);
        this.u0 = wocVar;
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
        this.u0.y(i3, z);
    }
}
