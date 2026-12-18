package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.tl.TL_videomessage;
import org.telegram.ui.Components.s;
public final class f5a implements Runnable {
    public final byte a = 1;
    public final r5a b;
    public final n5a c;
    public final long d;
    public final File e;
    public final boolean f;
    public final int h;
    public final TL_videomessage.TL_videoMessageDisplayMetadata n;

    public f5a(r5a r5aVar, n5a n5aVar, long j, File file, boolean z, int i, TL_videomessage.TL_videoMessageDisplayMetadata tL_videoMessageDisplayMetadata) {
        this.b = r5aVar;
        this.c = n5aVar;
        this.d = j;
        this.e = file;
        this.f = z;
        this.h = i;
        this.n = tL_videoMessageDisplayMetadata;
    }

    private final void a() {
        r5a r5aVar = this.b;
        n5a n5aVar = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        int i = this.h;
        TL_videomessage.TL_videoMessageDisplayMetadata tL_videoMessageDisplayMetadata = this.n;
        synchronized (r5aVar.g) {
            if (!r5aVar.M && !n5aVar.d && !n5aVar.e) {
                n5aVar.e = true;
                ((o2c) r5aVar.e).b(n5aVar.a, file.length(), file);
                r5aVar.i.post(new f5a(r5aVar, n5aVar, j, file, z, i, tL_videoMessageDisplayMetadata));
            }
        }
    }

    @Override
    public final void run() {
        n2c n2cVar;
        n2c n2cVar2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                r5a r5aVar = this.b;
                n5a n5aVar = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = this.h;
                TL_videomessage.TL_videoMessageDisplayMetadata tL_videoMessageDisplayMetadata = this.n;
                int i2 = r5aVar.k0;
                if (i2 != 10 && i2 != 9) {
                    r5aVar.D(8);
                    r3a r3aVar = r5aVar.o;
                    StringBuilder sb = new StringBuilder("output completed: generation=");
                    sb.append(n5aVar.a);
                    sb.append(", durationMs=");
                    sb.append(j);
                    sb.append(", size=");
                    sb.append(file.length());
                    String str = ", hasAudio=";
                    sb.append(", hasAudio=");
                    sb.append(z);
                    r3aVar.b(sb.toString());
                    r5aVar.s("completed");
                    kn4 kn4Var = r5aVar.d;
                    long j2 = n5aVar.a;
                    s sVar = (s) kn4Var.a;
                    l26 l26Var = sVar.e0;
                    if (l26Var != null) {
                        sVar.e0 = null;
                        sVar.n0 = true;
                        o2c o2cVar = sVar.c0;
                        if (o2cVar == 0) {
                            n2cVar2 = null;
                        } else {
                            synchronized (o2cVar) {
                                try {
                                    try {
                                        m2c m2cVar = (m2c) o2cVar.c.get(Long.valueOf(j2));
                                        if (m2cVar != null && !m2cVar.e) {
                                            n2cVar = new n2c(Math.max(m2cVar.c, file.length()), m2cVar.f, m2cVar.g, m2cVar.h, m2cVar.i);
                                        } else {
                                            n2cVar = new n2c(file.length(), null, null, null, null);
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        str = o2cVar;
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                            n2cVar2 = n2cVar;
                        }
                        byc o = sVar.o(file, j, n2cVar2);
                        o.u = !z;
                        o.h = i;
                        o.k = i;
                        o.i = i;
                        o.l = i;
                        o.t = tL_videoMessageDisplayMetadata;
                        p07 p07Var = new p07(0, file.getAbsolutePath(), 0, true, 0, 0);
                        p07Var.x = l26Var.c;
                        p07Var.y = l26Var.d;
                        sVar.f.K(p07Var, o, l26Var.a, l26Var.b, false, l26Var.e);
                        o2c o2cVar2 = sVar.c0;
                        if (o2cVar2 != null) {
                            o2cVar2.d(false);
                        }
                        sVar.c0 = null;
                        MediaController.x().W(false);
                        if (sVar.g0) {
                            sVar.g0 = false;
                            sVar.V = null;
                        }
                    }
                    if (r5aVar.L) {
                        r5aVar.y();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public f5a(r5a r5aVar, n5a n5aVar, File file, long j, boolean z, int i, TL_videomessage.TL_videoMessageDisplayMetadata tL_videoMessageDisplayMetadata) {
        this.b = r5aVar;
        this.c = n5aVar;
        this.e = file;
        this.d = j;
        this.f = z;
        this.h = i;
        this.n = tL_videoMessageDisplayMetadata;
    }
}
