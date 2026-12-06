package defpackage;

import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.UUID;
public final class me1 implements po {
    public final CastDevice a;
    public final xuf b;
    public final Bundle c;
    public final String d = UUID.randomUUID().toString();

    public me1(f27 f27Var) {
        this.a = (CastDevice) f27Var.b;
        this.b = (xuf) f27Var.c;
        this.c = (Bundle) f27Var.d;
    }

    public final boolean equals(java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me1.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.c, 0, this.d});
    }
}
