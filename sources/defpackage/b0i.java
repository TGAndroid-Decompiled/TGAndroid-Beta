package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class b0i {
    public final hf4 a;
    public final AtomicLong b;

    public b0i(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new t75(context, hf4.o, new ife("mlkit:vision"), s75.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new t75(context, hf4.o, new ife("mlkit:natural_language"), s75.c);
                return;
        }
    }
}
