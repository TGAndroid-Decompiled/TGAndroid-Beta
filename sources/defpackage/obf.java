package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class obf {
    public final zd4 a;
    public final AtomicLong b;

    public obf(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new k55(context, zd4.o, new ssb("mlkit:vision"), j55.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new k55(context, zd4.o, new ssb("mlkit:natural_language"), j55.c);
                return;
        }
    }
}
