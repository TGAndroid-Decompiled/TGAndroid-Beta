package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
public final class pp5 implements sy {
    public final Context a;
    public final tw3 b;
    public final v73 c;
    public final ry d;
    public final boolean e;
    public final ScheduledExecutorService f;
    public sw9 g;
    public byte h;
    public volatile byte i;

    public pp5(Context context, tw3 tw3Var, ry ryVar, v73 v73Var, boolean z) {
        boolean z2;
        if (tw3Var.d != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        a7i.q(z2);
        a7i.q(tw3Var.e != -2147483647);
        this.a = context;
        this.b = tw3Var;
        this.d = ryVar;
        this.c = v73Var;
        this.e = z;
        this.f = Executors.newSingleThreadScheduledExecutor();
        this.h = (byte) 0;
    }

    public final void a(final Bitmap bitmap, final qq4 qq4Var) {
        try {
            sw9 sw9Var = this.g;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (sw9Var == null) {
                this.g = this.d.d(qq4Var);
                this.f.schedule(new Runnable(this) {
                    public final pp5 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        qq4 qq4Var2 = qq4Var;
                        Bitmap bitmap2 = bitmap;
                        pp5 pp5Var = this.b;
                        switch (b) {
                            case 0:
                                pp5Var.a(bitmap2, qq4Var2);
                                return;
                            default:
                                pp5Var.a(bitmap2, qq4Var2);
                                return;
                        }
                    }
                }, 10L, timeUnit);
                return;
            }
            tw3 tw3Var = this.b;
            int e = sw9Var.e(bitmap, new vt2(tw3Var.e, 0, tw3Var.d));
            if (e != 1) {
                if (e != 2) {
                    if (e == 3) {
                        this.i = (byte) 100;
                        return;
                    }
                    throw new IllegalStateException();
                }
                this.f.schedule(new Runnable(this) {
                    public final pp5 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        qq4 qq4Var2 = qq4Var;
                        Bitmap bitmap2 = bitmap;
                        pp5 pp5Var = this.b;
                        switch (b) {
                            case 0:
                                pp5Var.a(bitmap2, qq4Var2);
                                return;
                            default:
                                pp5Var.a(bitmap2, qq4Var2);
                                return;
                        }
                    }
                }, 10L, timeUnit);
                return;
            }
            this.i = (byte) 100;
            this.g.f();
        } catch (b94 e2) {
            this.d.a(e2);
        } catch (RuntimeException e3) {
            this.d.a(b94.a(1000, e3));
        }
    }

    @Override
    public final int b(d50 d50Var) {
        if (this.h == 2) {
            d50Var.a = this.i;
        }
        return this.h;
    }

    @Override
    public final zr5 e() {
        return be9.h;
    }

    @Override
    public final void release() {
        this.h = (byte) 0;
        this.f.shutdownNow();
    }

    @Override
    public final void start() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pp5.start():void");
    }
}
