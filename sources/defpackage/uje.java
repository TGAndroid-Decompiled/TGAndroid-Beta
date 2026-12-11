package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class uje {
    public static final dk6 i = new dk6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final tha a;
    public final prd b;
    public final fkd c;
    public Long e;
    public ndc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public uje(Context context, zd4 zd4Var, tha thaVar, prd prdVar, fkd fkdVar) {
        this.a = thaVar;
        this.b = prdVar;
        this.c = fkdVar;
    }

    public final void a(final nhf nhfVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.mce.run():void");
            }
        });
    }
}
