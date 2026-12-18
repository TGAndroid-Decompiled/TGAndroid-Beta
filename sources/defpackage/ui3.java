package defpackage;

import android.content.Context;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.Pair;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
public final class ui3 implements ryc {
    public final boolean a;
    public final lu4 b;
    public final ScheduledExecutorService c;
    public final rh d;
    public final byte e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public ui3(boolean z, lu4 lu4Var, ScheduledExecutorService scheduledExecutorService, rh rhVar, int i, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = lu4Var;
        this.c = scheduledExecutorService;
        this.d = rhVar;
        this.e = i;
        this.f = z2;
        this.g = z3;
        this.h = z4;
    }

    @Override
    public final tyc a(Context context, rp2 rp2Var, boolean z, mk2 mk2Var) {
        return c(context, rp2Var, z, bu3.a, mk2Var);
    }

    public final DefaultVideoFrameProcessor$Factory$Builder b() {
        ?? obj = new Object();
        obj.a = this.c;
        obj.b = this.b;
        obj.c = this.d;
        obj.d = this.e;
        obj.e = this.f;
        obj.f = !this.a;
        obj.g = this.g;
        obj.h = this.h;
        return obj;
    }

    public final wi3 c(final Context context, final rp2 rp2Var, final boolean z, final Executor executor, final syc sycVar) {
        boolean z2;
        ScheduledExecutorService scheduledExecutorService;
        final boolean z3;
        ScheduledExecutorService scheduledExecutorService2 = this.c;
        if (scheduledExecutorService2 == null) {
            String str = ovc.a;
            scheduledExecutorService = Executors.newSingleThreadExecutor(new hv2("Effect:DefaultVideoFrameProcessor:GlThread", (byte) 1));
            z2 = true;
        } else {
            z2 = false;
            scheduledExecutorService = scheduledExecutorService2;
        }
        final pyc pycVar = new pyc(scheduledExecutorService, z2, new ni3(sycVar, (byte) 1));
        e85 e85Var = this.b;
        if (e85Var != null && scheduledExecutorService2 != null) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (e85Var == null) {
            e85Var = new o97((byte) 21);
        }
        final e85 e85Var2 = e85Var;
        try {
            return (wi3) scheduledExecutorService.submit(new Callable() {
                @Override
                public final Object call() {
                    int[] iArr;
                    Pair create;
                    yq9 yq9Var;
                    e85 e85Var3 = e85Var2;
                    ui3 ui3Var = ui3.this;
                    boolean z4 = ui3Var.f;
                    rh rhVar = ui3Var.d;
                    byte b = ui3Var.e;
                    boolean z5 = ui3Var.a;
                    boolean z6 = ui3Var.g;
                    boolean z7 = ui3Var.h;
                    int i = wi3.z;
                    EGLDisplay p = c0e.p();
                    rp2 rp2Var2 = rp2Var;
                    boolean h = rp2.h(rp2Var2);
                    if (h) {
                        iArr = c0e.b;
                    } else {
                        iArr = c0e.a;
                    }
                    try {
                        EGLContext b2 = e85Var3.b(p, 3, iArr);
                        create = Pair.create(b2, e85Var3.z(b2, p));
                    } catch (n85 unused) {
                        EGLContext b3 = e85Var3.b(p, 2, iArr);
                        create = Pair.create(b3, e85Var3.z(b3, p));
                    }
                    qp2 a = rp2Var2.a();
                    a.c = 1;
                    a.e = null;
                    rp2 a2 = a.a();
                    if (!h) {
                        a2 = rp2Var2;
                    }
                    syc sycVar2 = sycVar;
                    ni3 ni3Var = new ni3(sycVar2, (byte) 0);
                    Pair pair = create;
                    Context context2 = context;
                    pyc pycVar2 = pycVar;
                    Executor executor2 = executor;
                    t16 t16Var = new t16(context2, a2, e85Var3, pycVar2, executor2, ni3Var, z5, z6, z7);
                    boolean z8 = z;
                    mp4 mp4Var = new mp4(context2, p, (EGLContext) pair.first, (EGLSurface) pair.second, rp2Var2, pycVar2, executor2, sycVar2, rhVar, b, z8);
                    if (z4) {
                        yq9Var = new yq9(context2, h);
                    } else {
                        yq9Var = null;
                    }
                    return new wi3(context2, e85Var3, z3, p, t16Var, pycVar2, sycVar2, executor2, mp4Var, z8, rp2Var2, yq9Var);
                }
            }).get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new kyc(e);
        } catch (ExecutionException e2) {
            throw new kyc(e2);
        }
    }
}
