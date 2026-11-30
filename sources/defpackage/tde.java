package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class tde {
    public static final mf6 i = new mf6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final oca a;
    public final mld b;
    public final fed c;
    public Long e;
    public x7c g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public tde(Context context, mb4 mb4Var, oca ocaVar, mld mldVar, fed fedVar) {
        this.a = ocaVar;
        this.b = mldVar;
        this.c = fedVar;
    }

    public final void a(final mbf mbfVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.k6e.run():void");
            }
        });
    }
}
