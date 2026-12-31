package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class rjh {
    public static final ii6 i = new ii6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final tda a;
    public final nrg b;
    public final hkg c;
    public Long e;
    public ncf g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public rjh(Context context, fd4 fd4Var, tda tdaVar, nrg nrgVar, hkg hkgVar) {
        this.a = tdaVar;
        this.b = nrgVar;
        this.c = hkgVar;
    }

    public final void a(final ghi ghiVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.jch.run():void");
            }
        });
    }
}
