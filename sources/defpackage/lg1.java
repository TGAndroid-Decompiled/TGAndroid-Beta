package defpackage;

import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.UUID;
public final class lg1 implements yp {
    public final CastDevice a;
    public final gag b;
    public final Bundle c;
    public final String d = UUID.randomUUID().toString();

    public lg1(bb7 bb7Var) {
        this.a = (CastDevice) bb7Var.b;
        this.b = (gag) bb7Var.c;
        this.c = (Bundle) bb7Var.d;
    }

    public final boolean equals(java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lg1.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.c, 0, this.d});
    }
}
