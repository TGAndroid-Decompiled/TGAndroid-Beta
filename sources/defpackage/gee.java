package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class gee {
    public static final hg6 i = new hg6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final uca a;
    public final yld b;
    public final red c;
    public Long e;
    public h8c g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public gee(Context context, tb4 tb4Var, uca ucaVar, yld yldVar, red redVar) {
        this.a = ucaVar;
        this.b = yldVar;
        this.c = redVar;
    }

    public final void a(final ybf ybfVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.y6e.run():void");
            }
        });
    }
}
