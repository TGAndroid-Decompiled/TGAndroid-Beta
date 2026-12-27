package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.s;
public final class k6a implements Runnable {
    public final byte a = 1;
    public final y6a b;
    public final u6a c;
    public final long d;
    public final File e;
    public final boolean f;
    public final int h;
    public final int n;
    public final dgc r;

    public k6a(y6a y6aVar, u6a u6aVar, long j, File file, boolean z, int i, int i2, dgc dgcVar) {
        this.b = y6aVar;
        this.c = u6aVar;
        this.d = j;
        this.e = file;
        this.f = z;
        this.h = i;
        this.n = i2;
        this.r = dgcVar;
    }

    private final void a() {
        y6a y6aVar = this.b;
        u6a u6aVar = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        int i = this.h;
        int i2 = this.n;
        dgc dgcVar = this.r;
        synchronized (y6aVar.g) {
            if (!y6aVar.M && !u6aVar.d && !u6aVar.e) {
                u6aVar.e = true;
                ((und) y6aVar.e).b(u6aVar.a, file.length(), file);
                y6aVar.i.post(new k6a(y6aVar, u6aVar, j, file, z, i, i2, dgcVar));
            }
        }
    }

    @Override
    public final void run() {
        dgc dgcVar;
        y6a y6aVar;
        tnd tndVar;
        tnd tndVar2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                y6a y6aVar2 = this.b;
                u6a u6aVar = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = this.h;
                int i2 = this.n;
                dgc dgcVar2 = this.r;
                int i3 = y6aVar2.l0;
                if (i3 != 10 && i3 != 9) {
                    y6aVar2.F(8);
                    z4a z4aVar = y6aVar2.o;
                    StringBuilder sb = new StringBuilder("output completed: generation=");
                    sb.append(u6aVar.a);
                    sb.append(", durationMs=");
                    sb.append(j);
                    sb.append(", size=");
                    sb.append(file.length());
                    String str = ", hasAudio=";
                    sb.append(", hasAudio=");
                    sb.append(z);
                    z4aVar.b(sb.toString());
                    y6aVar2.t("completed");
                    hk3 hk3Var = y6aVar2.d;
                    long j2 = u6aVar.a;
                    s sVar = (s) hk3Var.b;
                    j36 j36Var = sVar.e0;
                    if (j36Var == null) {
                        y6aVar = y6aVar2;
                    } else {
                        sVar.e0 = null;
                        sVar.n0 = true;
                        und undVar = sVar.c0;
                        if (undVar == 0) {
                            dgcVar = dgcVar2;
                            y6aVar = y6aVar2;
                            tndVar2 = null;
                        } else {
                            synchronized (undVar) {
                                try {
                                    try {
                                        snd sndVar = (snd) undVar.c.get(Long.valueOf(j2));
                                        if (sndVar != null) {
                                            if (!sndVar.e) {
                                                dgcVar = dgcVar2;
                                                y6aVar = y6aVar2;
                                                tndVar = new tnd(Math.max(sndVar.c, file.length()), sndVar.f, sndVar.g, sndVar.h, sndVar.i);
                                            }
                                        }
                                        dgcVar = dgcVar2;
                                        y6aVar = y6aVar2;
                                        tndVar = new tnd(file.length(), null, null, null, null);
                                    } catch (Throwable th) {
                                        th = th;
                                        str = undVar;
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                            tndVar2 = tndVar;
                        }
                        sje o = sVar.o(file, j, tndVar2);
                        o.u = !z;
                        o.h = i;
                        o.k = i;
                        o.i = i2;
                        o.l = i2;
                        o.t = dgcVar;
                        t17 t17Var = new t17(0, file.getAbsolutePath(), 0, true, 0, 0);
                        t17Var.x = j36Var.c;
                        t17Var.y = j36Var.d;
                        sVar.f.K(t17Var, o, j36Var.a, j36Var.b, false, j36Var.e);
                        und undVar2 = sVar.c0;
                        if (undVar2 != null) {
                            undVar2.d(false);
                        }
                        sVar.c0 = null;
                        MediaController.x().W(false);
                        if (sVar.g0) {
                            sVar.g0 = false;
                            sVar.V = null;
                        }
                    }
                    if (y6aVar.L) {
                        y6aVar.A();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public k6a(y6a y6aVar, u6a u6aVar, File file, long j, boolean z, int i, int i2, dgc dgcVar) {
        this.b = y6aVar;
        this.c = u6aVar;
        this.e = file;
        this.d = j;
        this.f = z;
        this.h = i;
        this.n = i2;
        this.r = dgcVar;
    }
}
