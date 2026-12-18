package defpackage;

import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.UUID;
public final class lf1 implements yo {
    public final CastDevice a;
    public final u7g b;
    public final Bundle c;
    public final String d = UUID.randomUUID().toString();

    public lf1(p97 p97Var) {
        this.a = (CastDevice) p97Var.b;
        this.b = (u7g) p97Var.c;
        this.c = (Bundle) p97Var.d;
    }

    public final boolean equals(java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lf1.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.c, 0, this.d});
    }
}
