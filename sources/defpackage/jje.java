package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class jje {
    public static final zi6 i = new zi6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final gha a;
    public final drd b;
    public final ujd c;
    public Long e;
    public zcc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public jje(Context context, wd4 wd4Var, gha ghaVar, drd drdVar, ujd ujdVar) {
        this.a = ghaVar;
        this.b = drdVar;
        this.c = ujdVar;
    }

    public final void a(final chf chfVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.ace.run():void");
            }
        });
    }
}
