package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class big {
    public static final lr6 i = new lr6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final psa a;
    public final wpf b;
    public final rif c;
    public Long e;
    public r9e g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public big(Context context, aj4 aj4Var, psa psaVar, wpf wpfVar, rif rifVar) {
        this.a = psaVar;
        this.b = wpfVar;
        this.c = rifVar;
    }

    public final void a(final sfh sfhVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.tag.run():void");
            }
        });
    }
}
