package defpackage;

import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.UUID;
public final class fg1 implements wp {
    public final CastDevice a;
    public final nth b;
    public final Bundle c;
    public final String d = UUID.randomUUID().toString();

    public fg1(ta7 ta7Var) {
        this.a = (CastDevice) ta7Var.b;
        this.b = (nth) ta7Var.c;
        this.c = (Bundle) ta7Var.d;
    }

    public final boolean equals(java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg1.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.c, 0, this.d});
    }
}
