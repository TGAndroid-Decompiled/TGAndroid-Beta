package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class phe {
    public static final ji6 i = new ji6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final ofa a;
    public final jpd b;
    public final aid c;
    public Long e;
    public fbc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public phe(Context context, jd4 jd4Var, ofa ofaVar, jpd jpdVar, aid aidVar) {
        this.a = ofaVar;
        this.b = jpdVar;
        this.c = aidVar;
    }

    public final void a(final hff hffVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.gae.run():void");
            }
        });
    }
}
