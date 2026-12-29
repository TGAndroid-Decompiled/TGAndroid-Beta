package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class dch {
    public static final zl6 i = new zl6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final bka a;
    public final xjg b;
    public final scg c;
    public Long e;
    public g4f g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public dch(Context context, if4 if4Var, bka bkaVar, xjg xjgVar, scg scgVar) {
        this.a = bkaVar;
        this.b = xjgVar;
        this.c = scgVar;
    }

    public final void a(final u9i u9iVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.v4h.run():void");
            }
        });
    }
}
