package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class h8f {
    public final oc4 a;
    public final AtomicLong b;

    public h8f(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new x25(context, oc4.o, new mpb("mlkit:vision"), w25.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new x25(context, oc4.o, new mpb("mlkit:natural_language"), w25.c);
                return;
        }
    }
}
