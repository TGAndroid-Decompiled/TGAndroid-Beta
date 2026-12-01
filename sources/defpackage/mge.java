package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class mge {
    public static final oh6 i = new oh6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final vea a;
    public final fod b;
    public final xgd c;
    public Long e;
    public gac g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public mge(Context context, nc4 nc4Var, vea veaVar, fod fodVar, xgd xgdVar) {
        this.a = veaVar;
        this.b = fodVar;
        this.c = xgdVar;
    }

    public final void a(final def defVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.d9e.run():void");
            }
        });
    }
}
