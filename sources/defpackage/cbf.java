package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class cbf {
    public final wd4 a;
    public final AtomicLong b;

    public cbf(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new g45(context, wd4.o, new bsb("mlkit:vision"), f45.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new g45(context, wd4.o, new bsb("mlkit:natural_language"), f45.c);
                return;
        }
    }
}
