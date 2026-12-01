package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class i8f {
    public final nc4 a;
    public final AtomicLong b;

    public i8f(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new w25(context, nc4.o, new opb("mlkit:vision"), v25.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new w25(context, nc4.o, new opb("mlkit:natural_language"), v25.c);
                return;
        }
    }
}
