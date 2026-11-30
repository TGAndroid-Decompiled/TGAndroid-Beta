package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class f7f {
    public final sb4 a;
    public final AtomicLong b;

    public f7f(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new y15(context, sb4.o, new gob("mlkit:vision"), x15.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new y15(context, sb4.o, new gob("mlkit:natural_language"), x15.c);
                return;
        }
    }
}
