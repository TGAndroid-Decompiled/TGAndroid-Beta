package defpackage;

import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.UUID;
public final class ud1 implements vn {
    public final CastDevice a;
    public final bsf b;
    public final Bundle c;
    public final String d = UUID.randomUUID().toString();

    public ud1(v07 v07Var) {
        this.a = (CastDevice) v07Var.b;
        this.b = (bsf) v07Var.c;
        this.c = (Bundle) v07Var.d;
    }

    public final boolean equals(java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud1.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.c, 0, this.d});
    }
}
