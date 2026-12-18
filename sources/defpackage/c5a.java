package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
public final class c5a implements Runnable {
    public final byte a;
    public final r5a b;

    public c5a(r5a r5aVar, byte b) {
        this.a = b;
        this.b = r5aVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                r5a r5aVar = this.b;
                k4a k4aVar = r5aVar.c0;
                File file = r5aVar.d0;
                if (k4aVar != null) {
                    try {
                        synchronized (k4aVar) {
                            k4aVar.y = true;
                            k4aVar.g();
                            k4aVar.y = false;
                        }
                    } catch (IOException unused) {
                    }
                    ckf.c(k4aVar.a);
                }
                if (file != null) {
                    ckf.c(file);
                    return;
                }
                return;
            case 1:
                r5a r5aVar2 = this.b;
                if (r5aVar2.k0 == 3) {
                    r5aVar2.w();
                    return;
                }
                return;
            case 2:
                r5a r5aVar3 = this.b;
                int i = r5aVar3.k0;
                if (i == 2 || i == 6) {
                    r5aVar3.O = SystemClock.elapsedRealtime();
                    r3a r3aVar = r5aVar3.o;
                    r3aVar.b("recording started: retainedDurationMs=" + r5aVar3.N);
                    r5aVar3.D(3);
                    long j = ((long) r5aVar3.t) - r5aVar3.N;
                    if (j > 0 && !r5aVar3.I) {
                        r5aVar3.i.postDelayed(r5aVar3.f0, j);
                        return;
                    }
                    r5aVar3.I = false;
                    r5aVar3.w();
                    return;
                }
                return;
            default:
                r5a r5aVar4 = this.b;
                r5aVar4.J = false;
                r3a r3aVar2 = r5aVar4.o;
                r3aVar2.b("recording segment stopped: state=" + le9.B(r5aVar4.k0) + ", retainedDurationMs=" + r5aVar4.N);
                if (r5aVar4.H) {
                    r5aVar4.H = false;
                    r5aVar4.l();
                    return;
                } else if (r5aVar4.F) {
                    r5aVar4.F = false;
                    boolean z = r5aVar4.G;
                    r5aVar4.j.execute(new ho7(r5aVar4, r5aVar4.c0, z, r5aVar4.b0, (byte) 13));
                    return;
                } else if (r5aVar4.k0 == 4) {
                    try {
                        File f = r5aVar4.f("round_video_preview_");
                        r5aVar4.d0 = f;
                        r5aVar4.V = System.nanoTime();
                        r3a r3aVar3 = r5aVar4.o;
                        r3aVar3.b("preview snapshot started: file=" + f.getName());
                        r5aVar4.j.execute(new es9(r5aVar4, r5aVar4.c0, f, (byte) 10));
                        return;
                    } catch (IOException e) {
                        r5aVar4.k(e);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
