package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class qdf {
    public final pe4 a;
    public final AtomicLong b;

    public qdf(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new c65(context, pe4.o, new nub("mlkit:vision"), b65.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new c65(context, pe4.o, new nub("mlkit:natural_language"), b65.c);
                return;
        }
    }
}
