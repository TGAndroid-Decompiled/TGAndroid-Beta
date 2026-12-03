package defpackage;

import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.UUID;
public final class ge1 implements jo {
    public final CastDevice a;
    public final btf b;
    public final Bundle c;
    public final String d = UUID.randomUUID().toString();

    public ge1(n17 n17Var) {
        this.a = (CastDevice) n17Var.b;
        this.b = (btf) n17Var.c;
        this.c = (Bundle) n17Var.d;
    }

    public final boolean equals(java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ge1.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.c, 0, this.d});
    }
}
