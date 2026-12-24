package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class jpe {
    public static final ql6 i = new ql6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final fla a;
    public final dxd b;
    public final upd c;
    public Long e;
    public hic g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public jpe(Context context, ne4 ne4Var, fla flaVar, dxd dxdVar, upd updVar) {
        this.a = flaVar;
        this.b = dxdVar;
        this.c = updVar;
    }

    public final void a(final cnf cnfVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.bie.run():void");
            }
        });
    }
}
