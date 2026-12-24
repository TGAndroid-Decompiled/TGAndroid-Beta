package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
public final class sy5 implements nz {
    public final Context a;
    public final q14 b;
    public final oc3 c;
    public final mz d;
    public final boolean e;
    public final ScheduledExecutorService f;
    public uaa g;
    public byte h;
    public volatile byte i;

    public sy5(Context context, q14 q14Var, mz mzVar, oc3 oc3Var, boolean z) {
        boolean z2;
        if (q14Var.d != -9223372036854775807L) {
            z2 = true;
        } else {
            z2 = false;
        }
        alf.q(z2);
        alf.q(q14Var.e != -2147483647);
        this.a = context;
        this.b = q14Var;
        this.d = mzVar;
        this.c = oc3Var;
        this.e = z;
        this.f = Executors.newSingleThreadScheduledExecutor();
        this.h = (byte) 0;
    }

    public final void a(final Bitmap bitmap, final ix4 ix4Var) {
        try {
            uaa uaaVar = this.g;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (uaaVar == null) {
                this.g = this.d.d(ix4Var);
                this.f.schedule(new Runnable(this) {
                    public final sy5 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        ix4 ix4Var2 = ix4Var;
                        Bitmap bitmap2 = bitmap;
                        sy5 sy5Var = this.b;
                        switch (b) {
                            case 0:
                                sy5Var.a(bitmap2, ix4Var2);
                                return;
                            default:
                                sy5Var.a(bitmap2, ix4Var2);
                                return;
                        }
                    }
                }, 10L, timeUnit);
                return;
            }
            q14 q14Var = this.b;
            int e = uaaVar.e(bitmap, new jy2(q14Var.e, 0, q14Var.d));
            if (e != 1) {
                if (e != 2) {
                    if (e == 3) {
                        this.i = (byte) 100;
                        return;
                    }
                    throw new IllegalStateException();
                }
                this.f.schedule(new Runnable(this) {
                    public final sy5 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r4;
                        ix4 ix4Var2 = ix4Var;
                        Bitmap bitmap2 = bitmap;
                        sy5 sy5Var = this.b;
                        switch (b) {
                            case 0:
                                sy5Var.a(bitmap2, ix4Var2);
                                return;
                            default:
                                sy5Var.a(bitmap2, ix4Var2);
                                return;
                        }
                    }
                }, 10L, timeUnit);
                return;
            }
            this.i = (byte) 100;
            this.g.f();
        } catch (RuntimeException e2) {
            this.d.a(xe4.a(1000, e2));
        } catch (xe4 e3) {
            this.d.a(e3);
        }
    }

    @Override
    public final int b(z50 z50Var) {
        if (this.h == 2) {
            z50Var.a = this.i;
        }
        return this.h;
    }

    @Override
    public final f16 e() {
        return er9.h;
    }

    @Override
    public final void release() {
        this.h = (byte) 0;
        this.f.shutdownNow();
    }

    @Override
    public final void start() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sy5.start():void");
    }
}
