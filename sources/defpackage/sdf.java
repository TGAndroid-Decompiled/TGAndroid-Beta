package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class sdf {
    public final qe4 a;
    public final AtomicLong b;

    public sdf(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new d65(context, qe4.o, new pub("mlkit:vision"), c65.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new d65(context, qe4.o, new pub("mlkit:natural_language"), c65.c);
                return;
        }
    }
}
