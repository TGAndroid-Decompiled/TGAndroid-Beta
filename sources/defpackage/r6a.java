package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
public final class r6a implements Runnable {
    public final byte a;
    public final f7a b;

    public r6a(f7a f7aVar, byte b) {
        this.a = b;
        this.b = f7aVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                f7a f7aVar = this.b;
                z5a z5aVar = f7aVar.c0;
                File file = f7aVar.d0;
                if (z5aVar != null) {
                    try {
                        synchronized (z5aVar) {
                            z5aVar.y = true;
                            z5aVar.g();
                            z5aVar.y = false;
                        }
                    } catch (IOException unused) {
                    }
                    pmf.c(z5aVar.a);
                }
                if (file != null) {
                    pmf.c(file);
                    return;
                }
                return;
            case 1:
                f7a f7aVar2 = this.b;
                if (f7aVar2.k0 == 3) {
                    f7aVar2.w();
                    return;
                }
                return;
            case 2:
                f7a f7aVar3 = this.b;
                int i = f7aVar3.k0;
                if (i == 2 || i == 6) {
                    f7aVar3.O = SystemClock.elapsedRealtime();
                    g5a g5aVar = f7aVar3.o;
                    g5aVar.b("recording started: retainedDurationMs=" + f7aVar3.N);
                    f7aVar3.D(3);
                    long j = ((long) f7aVar3.t) - f7aVar3.N;
                    if (j > 0 && !f7aVar3.I) {
                        f7aVar3.i.postDelayed(f7aVar3.f0, j);
                        return;
                    }
                    f7aVar3.I = false;
                    f7aVar3.w();
                    return;
                }
                return;
            default:
                f7a f7aVar4 = this.b;
                f7aVar4.J = false;
                g5a g5aVar2 = f7aVar4.o;
                g5aVar2.b("recording segment stopped: state=" + dg9.B(f7aVar4.k0) + ", retainedDurationMs=" + f7aVar4.N);
                if (f7aVar4.H) {
                    f7aVar4.H = false;
                    f7aVar4.l();
                    return;
                } else if (f7aVar4.F) {
                    f7aVar4.F = false;
                    boolean z = f7aVar4.G;
                    f7aVar4.j.execute(new sp7(f7aVar4, f7aVar4.c0, z, f7aVar4.b0, (byte) 13));
                    return;
                } else if (f7aVar4.k0 == 4) {
                    try {
                        File f = f7aVar4.f("round_video_preview_");
                        f7aVar4.d0 = f;
                        f7aVar4.V = System.nanoTime();
                        g5a g5aVar3 = f7aVar4.o;
                        g5aVar3.b("preview snapshot started: file=" + f.getName());
                        f7aVar4.j.execute(new dd9(f7aVar4, f7aVar4.c0, f, (byte) 15));
                        return;
                    } catch (IOException e) {
                        f7aVar4.k(e);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
