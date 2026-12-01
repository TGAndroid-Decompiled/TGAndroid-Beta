package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class pge {
    public static final ph6 i = new ph6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final yea a;
    public final iod b;
    public final ahd c;
    public Long e;
    public jac g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public pge(Context context, oc4 oc4Var, yea yeaVar, iod iodVar, ahd ahdVar) {
        this.a = yeaVar;
        this.b = iodVar;
        this.c = ahdVar;
    }

    public final void a(final gef gefVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.g9e.run():void");
            }
        });
    }
}
