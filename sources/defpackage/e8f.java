package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class e8f {
    public final nc4 a;
    public final AtomicLong b;

    public e8f(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new w25(context, nc4.o, new jpb("mlkit:vision"), v25.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new w25(context, nc4.o, new jpb("mlkit:natural_language"), v25.c);
                return;
        }
    }
}
