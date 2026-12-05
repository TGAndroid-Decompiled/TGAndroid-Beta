package defpackage;

import android.content.Context;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public final class dje {
    public static final ui6 i = new ui6("ClientCastAnalytics", null);
    public static final boolean j = true;
    public final vga a;
    public final yqd b;
    public final ojd c;
    public Long e;
    public tcc g;
    public byte h = 1;
    public final String d = UUID.randomUUID().toString();
    public final ExecutorService f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());

    public dje(Context context, sd4 sd4Var, vga vgaVar, yqd yqdVar, ojd ojdVar) {
        this.a = vgaVar;
        this.b = yqdVar;
        this.c = ojdVar;
    }

    public final void a(final wgf wgfVar, final int i2) {
        this.f.execute(new Runnable() {
            @Override
            public final void run() {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.vbe.run():void");
            }
        });
    }
}
