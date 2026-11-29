package defpackage;

import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.UUID;
public final class he1 implements xo {
    public final CastDevice a;
    public final tpf b;
    public final Bundle c;
    public final String d = UUID.randomUUID().toString();

    public he1(oz6 oz6Var) {
        this.a = (CastDevice) oz6Var.b;
        this.b = (tpf) oz6Var.c;
        this.c = (Bundle) oz6Var.d;
    }

    public final boolean equals(java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.he1.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.c, 0, this.d});
    }
}
