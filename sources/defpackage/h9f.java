package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class h9f {
    public final jd4 a;
    public final AtomicLong b;

    public h9f(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new s35(context, jd4.o, new hqb("mlkit:vision"), r35.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new s35(context, jd4.o, new hqb("mlkit:natural_language"), r35.c);
                return;
        }
    }
}
