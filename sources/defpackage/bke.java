package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class bke {
    public static final ek6 i = new ek6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final bia a;
    public final vrd b;
    public final nkd c;
    public Long e;
    public tdc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public bke(Context context, ae4 ae4Var, bia biaVar, vrd vrdVar, nkd nkdVar) {
        this.a = biaVar;
        this.b = vrdVar;
        this.c = nkdVar;
    }

    public final void a(final vhf vhfVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.tce.run():void");
            }
        });
    }
}
