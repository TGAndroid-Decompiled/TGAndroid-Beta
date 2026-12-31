package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class ibi {
    public final fd4 a;
    public final AtomicLong b;

    public ibi(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new z45(context, fd4.o, new gre("mlkit:vision"), y45.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new z45(context, fd4.o, new gre("mlkit:natural_language"), y45.c);
                return;
        }
    }
}
