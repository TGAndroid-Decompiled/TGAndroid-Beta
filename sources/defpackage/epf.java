package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class epf {
    public final fj4 a;
    public final AtomicLong b;

    public epf(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new yb5(context, fj4.o, new l3c("mlkit:vision"), xb5.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new yb5(context, fj4.o, new l3c("mlkit:natural_language"), xb5.c);
                return;
        }
    }
}
