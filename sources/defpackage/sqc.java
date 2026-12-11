package defpackage;

import android.content.Context;
public final class sqc extends brc {
    public final crc v0;

    public sqc(crc crcVar, Context context, boolean z, int i, ewb ewbVar) {
        super(i, ewbVar, context, z);
        this.v0 = crcVar;
    }

    @Override
    public final void g(float f, int i, int i2) {
        int i3;
        boolean z;
        super.g(f, i, i2);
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
        this.v0.x(i3, z);
    }
}
