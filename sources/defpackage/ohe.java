package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class ohe {
    public static final ii6 i = new ii6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final nfa a;
    public final ipd b;
    public final zhd c;
    public Long e;
    public ebc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public ohe(Context context, id4 id4Var, nfa nfaVar, ipd ipdVar, zhd zhdVar) {
        this.a = nfaVar;
        this.b = ipdVar;
        this.c = zhdVar;
    }

    public final void a(final gff gffVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.fae.run():void");
            }
        });
    }
}
