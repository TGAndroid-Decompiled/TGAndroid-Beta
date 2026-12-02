package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class i9f {
    public final jd4 a;
    public final AtomicLong b;

    public i9f(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new r35(context, jd4.o, new hqb("mlkit:vision"), q35.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new r35(context, jd4.o, new hqb("mlkit:natural_language"), q35.c);
                return;
        }
    }
}
