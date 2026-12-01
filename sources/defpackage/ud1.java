package defpackage;

import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.UUID;
public final class ud1 implements vn {
    public final CastDevice a;
    public final csf b;
    public final Bundle c;
    public final String d = UUID.randomUUID().toString();

    public ud1(u07 u07Var) {
        this.a = (CastDevice) u07Var.b;
        this.b = (csf) u07Var.c;
        this.c = (Bundle) u07Var.d;
    }

    public final boolean equals(java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud1.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.c, 0, this.d});
    }
}
