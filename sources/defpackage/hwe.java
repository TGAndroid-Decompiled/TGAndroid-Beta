package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class hwe {
    public static final jq6 i = new jq6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final gra a;
    public final a4e b;
    public final wwd c;
    public Long e;
    public hoc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public hwe(Context context, di4 di4Var, gra graVar, a4e a4eVar, wwd wwdVar) {
        this.a = graVar;
        this.b = a4eVar;
        this.c = wwdVar;
    }

    public final void a(final ztf ztfVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.yoe.run():void");
            }
        });
    }
}
