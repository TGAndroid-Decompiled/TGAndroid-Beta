package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class h9f {
    public final id4 a;
    public final AtomicLong b;

    public h9f(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new q35(context, id4.o, new gqb("mlkit:vision"), p35.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new q35(context, id4.o, new gqb("mlkit:natural_language"), p35.c);
                return;
        }
    }
}
