package defpackage;

import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.UUID;
public final class he1 implements ko {
    public final CastDevice a;
    public final btf b;
    public final Bundle c;
    public final String d = UUID.randomUUID().toString();

    public he1(p17 p17Var) {
        this.a = (CastDevice) p17Var.b;
        this.b = (btf) p17Var.c;
        this.c = (Bundle) p17Var.d;
    }

    public final boolean equals(java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.he1.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.c, 0, this.d});
    }
}
