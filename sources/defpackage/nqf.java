package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class nqf {
    public final hj4 a;
    public final AtomicLong b;

    public nqf(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new bc5(context, hj4.o, new r4c("mlkit:vision"), ac5.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new bc5(context, hj4.o, new r4c("mlkit:natural_language"), ac5.c);
                return;
        }
    }
}
