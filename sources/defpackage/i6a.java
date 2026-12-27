package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
public final class i6a implements Runnable {
    public final byte a;
    public final y6a b;

    public i6a(y6a y6aVar, byte b) {
        this.a = b;
        this.b = y6aVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                y6a y6aVar = this.b;
                q5a q5aVar = y6aVar.c0;
                File file = y6aVar.d0;
                if (q5aVar != null) {
                    try {
                        synchronized (q5aVar) {
                            q5aVar.y = true;
                            try {
                                q5aVar.g();
                            } finally {
                                q5aVar.y = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    z5h.c(q5aVar.a);
                }
                if (file != null) {
                    z5h.c(file);
                    return;
                }
                return;
            case 1:
                y6a y6aVar2 = this.b;
                if (y6aVar2.l0 == 3) {
                    y6aVar2.x();
                    return;
                }
                return;
            case 2:
                y6a y6aVar3 = this.b;
                int i = y6aVar3.l0;
                if (i == 2 || i == 6) {
                    y6aVar3.O = SystemClock.elapsedRealtime();
                    z4a z4aVar = y6aVar3.o;
                    z4aVar.b("recording started: retainedDurationMs=" + y6aVar3.N);
                    y6aVar3.F(3);
                    long j = ((long) y6aVar3.t) - y6aVar3.N;
                    if (j > 0 && !y6aVar3.I) {
                        y6aVar3.i.postDelayed(y6aVar3.f0, j);
                        return;
                    }
                    y6aVar3.I = false;
                    y6aVar3.x();
                    return;
                }
                return;
            default:
                y6a y6aVar4 = this.b;
                y6aVar4.J = false;
                y6aVar4.i0 = false;
                z4a z4aVar2 = y6aVar4.o;
                z4aVar2.b("recording segment stopped: state=" + de9.B(y6aVar4.l0) + ", retainedDurationMs=" + y6aVar4.N);
                if (y6aVar4.H) {
                    y6aVar4.H = false;
                    y6aVar4.m();
                    return;
                } else if (y6aVar4.F) {
                    y6aVar4.F = false;
                    boolean z = y6aVar4.G;
                    y6aVar4.j.execute(new np7(y6aVar4, y6aVar4.c0, z, y6aVar4.b0, (byte) 13));
                    return;
                } else if (y6aVar4.l0 == 4) {
                    y6aVar4.f();
                    return;
                } else {
                    return;
                }
        }
    }
}
