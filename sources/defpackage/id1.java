package defpackage;

import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.UUID;
public final class id1 implements wn {
    public final CastDevice a;
    public final zqf b;
    public final Bundle c;
    public final String d = UUID.randomUUID().toString();

    public id1(wz6 wz6Var) {
        this.a = (CastDevice) wz6Var.b;
        this.b = (zqf) wz6Var.c;
        this.c = (Bundle) wz6Var.d;
    }

    public final boolean equals(java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.id1.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.c, 0, this.d});
    }
}
