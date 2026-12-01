package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class qge {
    public static final oh6 i = new oh6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final zea a;
    public final jod b;
    public final bhd c;
    public Long e;
    public mac g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public qge(Context context, nc4 nc4Var, zea zeaVar, jod jodVar, bhd bhdVar) {
        this.a = zeaVar;
        this.b = jodVar;
        this.c = bhdVar;
    }

    public final void a(final hef hefVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.h9e.run():void");
            }
        });
    }
}
