package defpackage;

import android.os.Bundle;
import com.google.android.gms.cast.CastDevice;
import java.util.Arrays;
import java.util.UUID;
public final class re1 implements wo {
    public final CastDevice a;
    public final qvf b;
    public final Bundle c;
    public final String d = UUID.randomUUID().toString();

    public re1(j37 j37Var) {
        this.a = (CastDevice) j37Var.b;
        this.b = (qvf) j37Var.c;
        this.c = (Bundle) j37Var.d;
    }

    public final boolean equals(java.lang.Object r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.re1.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.c, 0, this.d});
    }
}
