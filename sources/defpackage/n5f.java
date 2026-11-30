package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class n5f {
    public final mb4 a;
    public final AtomicLong b;

    public n5f(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new e15(context, mb4.o, new ymb("mlkit:vision"), d15.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new e15(context, mb4.o, new ymb("mlkit:natural_language"), d15.c);
                return;
        }
    }
}
