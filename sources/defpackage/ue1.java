package defpackage;

import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.UUID;
public final class ue1 implements xo {
    public final CastDevice a;
    public final mxf b;
    public final Bundle c;
    public final String d = UUID.randomUUID().toString();

    public ue1(w37 w37Var) {
        this.a = (CastDevice) w37Var.b;
        this.b = (mxf) w37Var.c;
        this.c = (Bundle) w37Var.d;
    }

    public final boolean equals(java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ue1.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.c, 0, this.d});
    }
}
