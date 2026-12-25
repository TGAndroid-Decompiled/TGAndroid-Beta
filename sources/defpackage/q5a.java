package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
public final class q5a implements Runnable {
    public final byte a;
    public final f6a b;

    public q5a(f6a f6aVar, byte b) {
        this.a = b;
        this.b = f6aVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                f6a f6aVar = this.b;
                y4a y4aVar = f6aVar.c0;
                File file = f6aVar.d0;
                if (y4aVar != null) {
                    try {
                        synchronized (y4aVar) {
                            y4aVar.y = true;
                            try {
                                y4aVar.g();
                            } finally {
                                y4aVar.y = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    hlf.c(y4aVar.a);
                }
                if (file != null) {
                    hlf.c(file);
                    return;
                }
                return;
            case 1:
                f6a f6aVar2 = this.b;
                if (f6aVar2.l0 == 3) {
                    f6aVar2.x();
                    return;
                }
                return;
            case 2:
                f6a f6aVar3 = this.b;
                int i = f6aVar3.l0;
                if (i == 2 || i == 6) {
                    f6aVar3.O = SystemClock.elapsedRealtime();
                    f4a f4aVar = f6aVar3.o;
                    f4aVar.b("recording started: retainedDurationMs=" + f6aVar3.N);
                    f6aVar3.F(3);
                    long j = ((long) f6aVar3.t) - f6aVar3.N;
                    if (j > 0 && !f6aVar3.I) {
                        f6aVar3.i.postDelayed(f6aVar3.f0, j);
                        return;
                    }
                    f6aVar3.I = false;
                    f6aVar3.x();
                    return;
                }
                return;
            default:
                f6a f6aVar4 = this.b;
                f6aVar4.J = false;
                f6aVar4.i0 = false;
                f4a f4aVar2 = f6aVar4.o;
                f4aVar2.b("recording segment stopped: state=" + hd9.B(f6aVar4.l0) + ", retainedDurationMs=" + f6aVar4.N);
                if (f6aVar4.H) {
                    f6aVar4.H = false;
                    f6aVar4.m();
                    return;
                } else if (f6aVar4.F) {
                    f6aVar4.F = false;
                    boolean z = f6aVar4.G;
                    f6aVar4.j.execute(new fp7(f6aVar4, f6aVar4.c0, z, f6aVar4.b0, (byte) 13));
                    return;
                } else if (f6aVar4.l0 == 4) {
                    f6aVar4.f();
                    return;
                } else {
                    return;
                }
        }
    }
}
