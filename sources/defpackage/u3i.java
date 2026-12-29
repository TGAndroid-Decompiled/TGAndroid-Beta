package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class u3i {
    public final if4 a;
    public final AtomicLong b;

    public u3i(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new u75(context, if4.o, new eie("mlkit:vision"), t75.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new u75(context, if4.o, new eie("mlkit:natural_language"), t75.c);
                return;
        }
    }
}
