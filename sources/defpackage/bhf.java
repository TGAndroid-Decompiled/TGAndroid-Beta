package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class bhf {
    public final ne4 a;
    public final AtomicLong b;

    public bhf(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new n65(context, ne4.o, new xwb("mlkit:vision"), m65.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new n65(context, ne4.o, new xwb("mlkit:natural_language"), m65.c);
                return;
        }
    }
}
