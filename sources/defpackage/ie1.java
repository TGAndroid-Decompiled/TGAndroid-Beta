package defpackage;

import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.UUID;
public final class ie1 implements lp {
    public final CastDevice a;
    public final zui b;
    public final Bundle c;
    public final String d = UUID.randomUUID().toString();

    public ie1(f17 f17Var) {
        this.a = (CastDevice) f17Var.b;
        this.b = (zui) f17Var.c;
        this.c = (Bundle) f17Var.d;
    }

    public final boolean equals(java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie1.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.c, 0, this.d});
    }
}
