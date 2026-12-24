package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
public final class oz9 implements Runnable {
    public final byte a;
    public final c0a b;

    public oz9(c0a c0aVar, byte b) {
        this.a = b;
        this.b = c0aVar;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c0a c0aVar = this.b;
                xy9 xy9Var = c0aVar.V;
                File file = c0aVar.W;
                if (xy9Var != null) {
                    try {
                        synchronized (xy9Var) {
                            xy9Var.x = true;
                            xy9Var.g();
                            xy9Var.x = false;
                        }
                    } catch (IOException unused) {
                    }
                    qcf.c(xy9Var.a);
                }
                if (file != null) {
                    qcf.c(file);
                    return;
                }
                return;
            case 1:
                c0a c0aVar2 = this.b;
                if (c0aVar2.b0 == 3) {
                    c0aVar2.q();
                    return;
                }
                return;
            case 2:
                c0a c0aVar3 = this.b;
                int i = c0aVar3.b0;
                if (i == 2 || i == 6) {
                    c0aVar3.K = SystemClock.elapsedRealtime();
                    oy9 oy9Var = c0aVar3.m;
                    oy9Var.b("recording started: retainedDurationMs=" + c0aVar3.J);
                    c0aVar3.x(3);
                    long j = ((long) c0aVar3.r) - c0aVar3.J;
                    if (j > 0 && !c0aVar3.E) {
                        c0aVar3.i.postDelayed(c0aVar3.Y, j);
                        return;
                    }
                    c0aVar3.E = false;
                    c0aVar3.q();
                    return;
                }
                return;
            default:
                c0a c0aVar4 = this.b;
                c0aVar4.F = false;
                oy9 oy9Var2 = c0aVar4.m;
                oy9Var2.b("recording segment stopped: state=" + nu9.A(c0aVar4.b0) + ", retainedDurationMs=" + c0aVar4.J);
                if (c0aVar4.D) {
                    c0aVar4.D = false;
                    c0aVar4.i();
                    return;
                } else if (c0aVar4.B) {
                    c0aVar4.B = false;
                    boolean z = c0aVar4.C;
                    c0aVar4.j.execute(new sj7(c0aVar4, c0aVar4.V, z, c0aVar4.U, (byte) 13));
                    return;
                } else if (c0aVar4.b0 == 4) {
                    try {
                        File d = c0aVar4.d("round_video_preview_");
                        c0aVar4.W = d;
                        c0aVar4.O = System.nanoTime();
                        oy9 oy9Var3 = c0aVar4.m;
                        oy9Var3.b("preview snapshot started: file=" + d.getName());
                        c0aVar4.j.execute(new za9(c0aVar4, c0aVar4.V, d, (byte) 13));
                        return;
                    } catch (IOException e) {
                        c0aVar4.h(e);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
