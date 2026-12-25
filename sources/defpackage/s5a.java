package defpackage;

import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.tl.TL_videomessage;
import org.telegram.ui.Components.s;
public final class s5a implements Runnable {
    public final byte a = 1;
    public final f6a b;
    public final b6a c;
    public final long d;
    public final File e;
    public final boolean f;
    public final int h;
    public final int n;
    public final TL_videomessage.TL_videoMessageDisplayMetadata r;

    public s5a(f6a f6aVar, b6a b6aVar, long j, File file, boolean z, int i, int i2, TL_videomessage.TL_videoMessageDisplayMetadata tL_videoMessageDisplayMetadata) {
        this.b = f6aVar;
        this.c = b6aVar;
        this.d = j;
        this.e = file;
        this.f = z;
        this.h = i;
        this.n = i2;
        this.r = tL_videoMessageDisplayMetadata;
    }

    private final void a() {
        f6a f6aVar = this.b;
        b6a b6aVar = this.c;
        File file = this.e;
        long j = this.d;
        boolean z = this.f;
        int i = this.h;
        int i2 = this.n;
        TL_videomessage.TL_videoMessageDisplayMetadata tL_videoMessageDisplayMetadata = this.r;
        synchronized (f6aVar.g) {
            if (!f6aVar.M && !b6aVar.d && !b6aVar.e) {
                b6aVar.e = true;
                ((j3c) f6aVar.e).b(b6aVar.a, file.length(), file);
                f6aVar.i.post(new s5a(f6aVar, b6aVar, j, file, z, i, i2, tL_videoMessageDisplayMetadata));
            }
        }
    }

    @Override
    public final void run() {
        TL_videomessage.TL_videoMessageDisplayMetadata tL_videoMessageDisplayMetadata;
        f6a f6aVar;
        i3c i3cVar;
        i3c i3cVar2;
        switch (this.a) {
            case 0:
                a();
                return;
            default:
                f6a f6aVar2 = this.b;
                b6a b6aVar = this.c;
                long j = this.d;
                File file = this.e;
                boolean z = this.f;
                int i = this.h;
                int i2 = this.n;
                TL_videomessage.TL_videoMessageDisplayMetadata tL_videoMessageDisplayMetadata2 = this.r;
                int i3 = f6aVar2.l0;
                if (i3 != 10 && i3 != 9) {
                    f6aVar2.F(8);
                    f4a f4aVar = f6aVar2.o;
                    StringBuilder sb = new StringBuilder("output completed: generation=");
                    sb.append(b6aVar.a);
                    sb.append(", durationMs=");
                    sb.append(j);
                    sb.append(", size=");
                    sb.append(file.length());
                    String str = ", hasAudio=";
                    sb.append(", hasAudio=");
                    sb.append(z);
                    f4aVar.b(sb.toString());
                    f6aVar2.t("completed");
                    mo4 mo4Var = f6aVar2.d;
                    long j2 = b6aVar.a;
                    s sVar = (s) mo4Var.b;
                    o36 o36Var = sVar.e0;
                    if (o36Var == null) {
                        f6aVar = f6aVar2;
                    } else {
                        sVar.e0 = null;
                        sVar.n0 = true;
                        j3c j3cVar = sVar.c0;
                        if (j3cVar == 0) {
                            tL_videoMessageDisplayMetadata = tL_videoMessageDisplayMetadata2;
                            f6aVar = f6aVar2;
                            i3cVar2 = null;
                        } else {
                            synchronized (j3cVar) {
                                try {
                                    try {
                                        h3c h3cVar = (h3c) j3cVar.c.get(Long.valueOf(j2));
                                        if (h3cVar != null) {
                                            if (!h3cVar.e) {
                                                tL_videoMessageDisplayMetadata = tL_videoMessageDisplayMetadata2;
                                                f6aVar = f6aVar2;
                                                i3cVar = new i3c(Math.max(h3cVar.c, file.length()), h3cVar.f, h3cVar.g, h3cVar.h, h3cVar.i);
                                            }
                                        }
                                        tL_videoMessageDisplayMetadata = tL_videoMessageDisplayMetadata2;
                                        f6aVar = f6aVar2;
                                        i3cVar = new i3c(file.length(), null, null, null, null);
                                    } catch (Throwable th) {
                                        th = th;
                                        str = j3cVar;
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            }
                            i3cVar2 = i3cVar;
                        }
                        bzc o = sVar.o(file, j, i3cVar2);
                        o.u = !z;
                        o.h = i;
                        o.k = i;
                        o.i = i2;
                        o.l = i2;
                        o.t = tL_videoMessageDisplayMetadata;
                        l17 l17Var = new l17(0, file.getAbsolutePath(), 0, true, 0, 0);
                        l17Var.x = o36Var.c;
                        l17Var.y = o36Var.d;
                        sVar.f.L(l17Var, o, o36Var.a, o36Var.b, false, o36Var.e);
                        j3c j3cVar2 = sVar.c0;
                        if (j3cVar2 != null) {
                            j3cVar2.d(false);
                        }
                        sVar.c0 = null;
                        MediaController.x().W(false);
                        if (sVar.g0) {
                            sVar.g0 = false;
                            sVar.V = null;
                        }
                    }
                    if (f6aVar.L) {
                        f6aVar.A();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public s5a(f6a f6aVar, b6a b6aVar, File file, long j, boolean z, int i, int i2, TL_videomessage.TL_videoMessageDisplayMetadata tL_videoMessageDisplayMetadata) {
        this.b = f6aVar;
        this.c = b6aVar;
        this.e = file;
        this.d = j;
        this.f = z;
        this.h = i;
        this.n = i2;
        this.r = tL_videoMessageDisplayMetadata;
    }
}
