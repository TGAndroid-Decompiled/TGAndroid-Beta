package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.tl.TL_videomessage;
import org.telegram.ui.Components.s;
public final class t6a implements Runnable {
    public final byte a = 1;
    public final f7a b;
    public final b7a c;
    public final long d;
    public final File e;
    public final boolean f;
    public final int h;
    public final int n;
    public final TL_videomessage.TL_videoMessageDisplayMetadata r;

    public t6a(f7a f7aVar, b7a b7aVar, long j, File file, boolean z, int i, int i2, TL_videomessage.TL_videoMessageDisplayMetadata tL_videoMessageDisplayMetadata) {
        this.b = f7aVar;
        this.c = b7aVar;
        this.d = j;
        this.e = file;
        this.f = z;
        this.h = i;
        this.n = i2;
        this.r = tL_videoMessageDisplayMetadata;
    }

    private final void a() {
        f7a f7aVar = this.b;
        b7a b7aVar = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        int i = this.h;
        int i2 = this.n;
        TL_videomessage.TL_videoMessageDisplayMetadata tL_videoMessageDisplayMetadata = this.r;
        synchronized (f7aVar.g) {
            if (!f7aVar.M && !b7aVar.d && !b7aVar.e) {
                b7aVar.e = true;
                ((p4c) f7aVar.e).b(b7aVar.a, file.length(), file);
                f7aVar.i.post(new t6a(f7aVar, b7aVar, j, file, z, i, i2, tL_videoMessageDisplayMetadata));
            }
        }
    }

    @Override
    public final void run() {
        TL_videomessage.TL_videoMessageDisplayMetadata tL_videoMessageDisplayMetadata;
        f7a f7aVar;
        o4c o4cVar;
        o4c o4cVar2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                f7a f7aVar2 = this.b;
                b7a b7aVar = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = this.h;
                int i2 = this.n;
                TL_videomessage.TL_videoMessageDisplayMetadata tL_videoMessageDisplayMetadata2 = this.r;
                int i3 = f7aVar2.k0;
                if (i3 != 10 && i3 != 9) {
                    f7aVar2.D(8);
                    g5a g5aVar = f7aVar2.o;
                    StringBuilder sb = new StringBuilder("output completed: generation=");
                    sb.append(b7aVar.a);
                    sb.append(", durationMs=");
                    sb.append(j);
                    sb.append(", size=");
                    sb.append(file.length());
                    String str = ", hasAudio=";
                    sb.append(", hasAudio=");
                    sb.append(z);
                    g5aVar.b(sb.toString());
                    f7aVar2.s("completed");
                    oo4 oo4Var = f7aVar2.d;
                    long j2 = b7aVar.a;
                    s sVar = (s) oo4Var.b;
                    s36 s36Var = sVar.e0;
                    if (s36Var == null) {
                        f7aVar = f7aVar2;
                    } else {
                        sVar.e0 = null;
                        sVar.n0 = true;
                        p4c p4cVar = sVar.c0;
                        if (p4cVar == 0) {
                            tL_videoMessageDisplayMetadata = tL_videoMessageDisplayMetadata2;
                            f7aVar = f7aVar2;
                            o4cVar2 = null;
                        } else {
                            synchronized (p4cVar) {
                                try {
                                    try {
                                        n4c n4cVar = (n4c) p4cVar.c.get(Long.valueOf(j2));
                                        if (n4cVar != null) {
                                            if (!n4cVar.e) {
                                                tL_videoMessageDisplayMetadata = tL_videoMessageDisplayMetadata2;
                                                f7aVar = f7aVar2;
                                                o4cVar = new o4c(Math.max(n4cVar.c, file.length()), n4cVar.f, n4cVar.g, n4cVar.h, n4cVar.i);
                                            }
                                        }
                                        tL_videoMessageDisplayMetadata = tL_videoMessageDisplayMetadata2;
                                        f7aVar = f7aVar2;
                                        o4cVar = new o4c(file.length(), null, null, null, null);
                                    } catch (Throwable th) {
                                        th = th;
                                        str = p4cVar;
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                            o4cVar2 = o4cVar;
                        }
                        n0d o = sVar.o(file, j, o4cVar2);
                        o.u = !z;
                        o.h = i;
                        o.k = i;
                        o.i = i2;
                        o.l = i2;
                        o.t = tL_videoMessageDisplayMetadata;
                        a27 a27Var = new a27(0, file.getAbsolutePath(), 0, true, 0, 0);
                        a27Var.x = s36Var.c;
                        a27Var.y = s36Var.d;
                        sVar.f.L(a27Var, o, s36Var.a, s36Var.b, false, s36Var.e);
                        p4c p4cVar2 = sVar.c0;
                        if (p4cVar2 != null) {
                            p4cVar2.d(false);
                        }
                        sVar.c0 = null;
                        MediaController.x().W(false);
                        if (sVar.g0) {
                            sVar.g0 = false;
                            sVar.V = null;
                        }
                    }
                    if (f7aVar.L) {
                        f7aVar.y();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public t6a(f7a f7aVar, b7a b7aVar, File file, long j, boolean z, int i, int i2, TL_videomessage.TL_videoMessageDisplayMetadata tL_videoMessageDisplayMetadata) {
        this.b = f7aVar;
        this.c = b7aVar;
        this.e = file;
        this.d = j;
        this.f = z;
        this.h = i;
        this.n = i2;
        this.r = tL_videoMessageDisplayMetadata;
    }
}
