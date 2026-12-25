package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class mxe {
    public static final pr6 i = new pr6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final xra a;
    public final g5e b;
    public final byd c;
    public Long e;
    public epc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public mxe(Context context, fj4 fj4Var, xra xraVar, g5e g5eVar, byd bydVar) {
        this.a = xraVar;
        this.b = g5eVar;
        this.c = bydVar;
    }

    public final void a(final dvf dvfVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.eqe.run():void");
            }
        });
    }
}
