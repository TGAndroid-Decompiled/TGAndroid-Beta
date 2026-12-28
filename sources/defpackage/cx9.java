package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.s;
public final class cx9 implements Runnable {
    public final byte a = 1;
    public final ox9 b;
    public final lx9 c;
    public final long d;
    public final File e;
    public final boolean f;
    public final int h;
    public final int n;
    public final h1d r;

    public cx9(ox9 ox9Var, lx9 lx9Var, long j, File file, boolean z, int i, int i2, h1d h1dVar) {
        this.b = ox9Var;
        this.c = lx9Var;
        this.d = j;
        this.e = file;
        this.f = z;
        this.h = i;
        this.n = i2;
        this.r = h1dVar;
    }

    private final void a() {
        ox9 ox9Var = this.b;
        lx9 lx9Var = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        int i = this.h;
        int i2 = this.n;
        h1d h1dVar = this.r;
        synchronized (ox9Var.g) {
            if (!ox9Var.M && !lx9Var.d && !lx9Var.e) {
                lx9Var.e = true;
                ox9Var.e.b(lx9Var.a, file.length(), file);
                ox9Var.i.post(new cx9(ox9Var, lx9Var, j, file, z, i, i2, h1dVar));
            }
        }
    }

    @Override
    public final void run() {
        h1d h1dVar;
        ox9 ox9Var;
        c90 c90Var;
        c90 c90Var2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                ox9 ox9Var2 = this.b;
                lx9 lx9Var = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = this.h;
                int i2 = this.n;
                h1d h1dVar2 = this.r;
                int i3 = ox9Var2.l0;
                if (i3 != 10 && i3 != 9) {
                    ox9Var2.F(8);
                    rv9 rv9Var = ox9Var2.o;
                    StringBuilder sb = new StringBuilder("output completed: generation=");
                    sb.append(lx9Var.a);
                    sb.append(", durationMs=");
                    sb.append(j);
                    sb.append(", size=");
                    sb.append(file.length());
                    String str = ", hasAudio=";
                    sb.append(", hasAudio=");
                    sb.append(z);
                    rv9Var.b(sb.toString());
                    ox9Var2.t("completed");
                    mk4 mk4Var = ox9Var2.d;
                    long j2 = lx9Var.a;
                    s sVar = (s) mk4Var.a;
                    vx5 vx5Var = sVar.e0;
                    if (vx5Var == null) {
                        ox9Var = ox9Var2;
                    } else {
                        sVar.e0 = null;
                        sVar.n0 = true;
                        gfe gfeVar = sVar.c0;
                        if (gfeVar == 0) {
                            h1dVar = h1dVar2;
                            ox9Var = ox9Var2;
                            c90Var2 = null;
                        } else {
                            synchronized (gfeVar) {
                                try {
                                    try {
                                        ffe ffeVar = (ffe) gfeVar.c.get(Long.valueOf(j2));
                                        if (ffeVar != null) {
                                            if (!ffeVar.e) {
                                                h1dVar = h1dVar2;
                                                ox9Var = ox9Var2;
                                                c90Var = new c90(Math.max(ffeVar.c, file.length()), ffeVar.f, ffeVar.g, ffeVar.h, ffeVar.i);
                                            }
                                        }
                                        h1dVar = h1dVar2;
                                        ox9Var = ox9Var2;
                                        c90Var = new c90(file.length(), (p3c) null, (k3c) null, (byte[]) null, (byte[]) null);
                                    } catch (Throwable th) {
                                        th = th;
                                        str = gfeVar;
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                            c90Var2 = c90Var;
                        }
                        daf o = sVar.o(file, j, c90Var2);
                        o.u = !z;
                        o.h = i;
                        o.k = i;
                        o.i = i2;
                        o.l = i2;
                        o.t = h1dVar;
                        uu6 uu6Var = new uu6(0, file.getAbsolutePath(), 0, true, 0, 0);
                        uu6Var.x = vx5Var.c;
                        uu6Var.y = vx5Var.d;
                        sVar.f.M(uu6Var, o, vx5Var.a, vx5Var.b, false, vx5Var.e);
                        gfe gfeVar2 = sVar.c0;
                        if (gfeVar2 != null) {
                            gfeVar2.d(false);
                        }
                        sVar.c0 = null;
                        MediaController.x().W(false);
                        if (sVar.g0) {
                            sVar.g0 = false;
                            sVar.V = null;
                        }
                    }
                    if (ox9Var.L) {
                        ox9Var.A();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public cx9(ox9 ox9Var, lx9 lx9Var, File file, long j, boolean z, int i, int i2, h1d h1dVar) {
        this.b = ox9Var;
        this.c = lx9Var;
        this.e = file;
        this.d = j;
        this.f = z;
        this.h = i;
        this.n = i2;
        this.r = h1dVar;
    }
}
