package defpackage;

import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.UUID;
public final class qe1 implements xo {
    public final CastDevice a;
    public final w0g b;
    public final Bundle c;
    public final String d = UUID.randomUUID().toString();

    public qe1(b57 b57Var) {
        this.a = (CastDevice) b57Var.b;
        this.b = (w0g) b57Var.c;
        this.c = (Bundle) b57Var.d;
    }

    public final boolean equals(java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qe1.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.c, 0, this.d});
    }
}
