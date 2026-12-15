package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class bme {
    public static final el6 i = new el6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final jja a;
    public final utd b;
    public final mmd c;
    public Long e;
    public sfc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public bme(Context context, qe4 qe4Var, jja jjaVar, utd utdVar, mmd mmdVar) {
        this.a = jjaVar;
        this.b = utdVar;
        this.c = mmdVar;
    }

    public final void a(final tjf tjfVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.see.run():void");
            }
        });
    }
}
