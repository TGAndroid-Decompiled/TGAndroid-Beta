package defpackage;

import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.UUID;
public final class qe1 implements wo {
    public final CastDevice a;
    public final ivf b;
    public final Bundle c;
    public final String d = UUID.randomUUID().toString();

    public qe1(x27 x27Var) {
        this.a = (CastDevice) x27Var.b;
        this.b = (ivf) x27Var.c;
        this.c = (Bundle) x27Var.d;
    }

    public final boolean equals(java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qe1.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.c, 0, this.d});
    }
}
