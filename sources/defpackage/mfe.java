package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class mfe {
    public static final rg6 i = new rg6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final uda a;
    public final end b;
    public final xfd c;
    public Long e;
    public e9c g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public mfe(Context context, sb4 sb4Var, uda udaVar, end endVar, xfd xfdVar) {
        this.a = udaVar;
        this.b = endVar;
        this.c = xfdVar;
    }

    public final void a(final edf edfVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.e8e.run():void");
            }
        });
    }
}
