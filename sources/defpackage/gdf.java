package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicLong;
public final class gdf {
    public final ne4 a;
    public final AtomicLong b;

    public gdf(Context context, byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicLong(-1L);
                this.a = new a65(context, ne4.o, new gub("mlkit:vision"), z55.c);
                return;
            default:
                this.b = new AtomicLong(-1L);
                this.a = new a65(context, ne4.o, new gub("mlkit:natural_language"), z55.c);
                return;
        }
    }
}
