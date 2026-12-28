package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class j8h {
    public static final el6 i = new el6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final hia a;
    public final dgg b;
    public final y8g c;
    public Long e;
    public o0f g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public j8h(Context context, hf4 hf4Var, hia hiaVar, dgg dggVar, y8g y8gVar) {
        this.a = hiaVar;
        this.b = dggVar;
        this.c = y8gVar;
    }

    public final void a(final b6i b6iVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.b1h.run():void");
            }
        });
    }
}
