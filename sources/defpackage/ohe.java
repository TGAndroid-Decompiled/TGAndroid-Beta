package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class ohe {
    public static final ki6 i = new ki6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final ofa a;
    public final ipd b;
    public final zhd c;
    public Long e;
    public fbc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public ohe(Context context, jd4 jd4Var, ofa ofaVar, ipd ipdVar, zhd zhdVar) {
        this.a = ofaVar;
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
