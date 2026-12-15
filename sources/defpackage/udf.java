package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class udf {
    public final qe4 a;
    public final AtomicLong b;

    public udf(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new f65(context, qe4.o, new rub("mlkit:vision"), e65.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new f65(context, qe4.o, new rub("mlkit:natural_language"), e65.c);
                return;
        }
    }
}
