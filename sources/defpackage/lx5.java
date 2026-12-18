package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
public final class lx5 implements ny {
    public final Context a;
    public final j04 b;
    public final kb3 c;
    public final my d;
    public final boolean e;
    public final ScheduledExecutorService f;
    public g9a g;
    public byte h;
    public volatile byte i;

    public lx5(Context context, j04 j04Var, my myVar, kb3 kb3Var, boolean z) {
        boolean z2;
        if (j04Var.d != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        nif.q(z2);
        nif.q(j04Var.e != -2147483647);
        this.a = context;
        this.b = j04Var;
        this.d = myVar;
        this.c = kb3Var;
        this.e = z;
        this.f = Executors.newSingleThreadScheduledExecutor();
        this.h = (byte) 0;
    }

    public final void a(final Bitmap bitmap, final ew4 ew4Var) {
        try {
            g9a g9aVar = this.g;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (g9aVar == null) {
                this.g = this.d.d(ew4Var);
                this.f.schedule(new Runnable(this) {
                    public final lx5 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        ew4 ew4Var2 = ew4Var;
                        Bitmap bitmap2 = bitmap;
                        lx5 lx5Var = this.b;
                        switch (b) {
                            case 0:
                                lx5Var.a(bitmap2, ew4Var2);
                                return;
                            default:
                                lx5Var.a(bitmap2, ew4Var2);
                                return;
                        }
                    }
                }, 10L, timeUnit);
                return;
            }
            j04 j04Var = this.b;
            int e = g9aVar.e(bitmap, new gx2(j04Var.e, 0, j04Var.d));
            if (e != 1) {
                if (e != 2) {
                    if (e == 3) {
                        this.i = (byte) 100;
                        return;
                    }
                    throw new IllegalStateException();
                }
                this.f.schedule(new Runnable(this) {
                    public final lx5 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        ew4 ew4Var2 = ew4Var;
                        Bitmap bitmap2 = bitmap;
                        lx5 lx5Var = this.b;
                        switch (b) {
                            case 0:
                                lx5Var.a(bitmap2, ew4Var2);
                                return;
                            default:
                                lx5Var.a(bitmap2, ew4Var2);
                                return;
                        }
                    }
                }, 10L, timeUnit);
                return;
            }
            this.i = (byte) 100;
            this.g.f();
        } catch (RuntimeException e2) {
            this.d.a(td4.a(1000, e2));
        } catch (td4 e3) {
            this.d.a(e3);
        }
    }

    @Override
    public final int b(z40 z40Var) {
        if (this.h == 2) {
            z40Var.a = this.i;
        }
        return this.h;
    }

    @Override
    public final yz5 e() {
        return mp9.h;
    }

    @Override
    public final void release() {
        this.h = (byte) 0;
        this.f.shutdownNow();
    }

    @Override
    public final void start() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lx5.start():void");
    }
}
