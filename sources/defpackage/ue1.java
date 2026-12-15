package defpackage;

import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.UUID;
public final class ue1 implements xo {
    public final CastDevice a;
    public final kxf b;
    public final Bundle c;
    public final String d = UUID.randomUUID().toString();

    public ue1(v37 v37Var) {
        this.a = (CastDevice) v37Var.b;
        this.b = (kxf) v37Var.c;
        this.c = (Bundle) v37Var.d;
    }

    public final boolean equals(java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ue1.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.c, 0, this.d});
    }
}
