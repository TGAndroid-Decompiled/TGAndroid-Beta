package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class nle {
    public static final zk6 i = new zk6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final dja a;
    public final gtd b;
    public final zld c;
    public Long e;
    public hfc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public nle(Context context, ne4 ne4Var, dja djaVar, gtd gtdVar, zld zldVar) {
        this.a = djaVar;
        this.b = gtdVar;
        this.c = zldVar;
    }

    public final void a(final fjf fjfVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.eee.run():void");
            }
        });
    }
}
