package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class aof {
    public final di4 a;
    public final AtomicLong b;

    public aof(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new ta5(context, di4.o, new q2c("mlkit:vision"), sa5.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new ta5(context, di4.o, new q2c("mlkit:natural_language"), sa5.c);
                return;
        }
    }
}
