package defpackage;

import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.UUID;
public final class jg1 implements yp {
    public final CastDevice a;
    public final x8g b;
    public final Bundle c;
    public final String d = UUID.randomUUID().toString();

    public jg1(ma7 ma7Var) {
        this.a = (CastDevice) ma7Var.b;
        this.b = (x8g) ma7Var.c;
        this.c = (Bundle) ma7Var.d;
    }

    public final boolean equals(java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg1.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.c, 0, this.d});
    }
}
