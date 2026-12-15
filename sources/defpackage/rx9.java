package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
public final class rx9 implements Runnable {
    public final byte a;
    public final gy9 b;

    public rx9(gy9 gy9Var, byte b) {
        this.a = b;
        this.b = gy9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                gy9 gy9Var = this.b;
                ax9 ax9Var = gy9Var.V;
                File file = gy9Var.W;
                if (ax9Var != null) {
                    try {
                        synchronized (ax9Var) {
                            ax9Var.x = true;
                            try {
                                ax9Var.g();
                            } finally {
                                ax9Var.x = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    j9f.c(ax9Var.a);
                }
                if (file != null) {
                    j9f.c(file);
                    return;
                }
                return;
            case 1:
                gy9 gy9Var2 = this.b;
                if (gy9Var2.b0 == 3) {
                    gy9Var2.q();
                    return;
                }
                return;
            case 2:
                gy9 gy9Var3 = this.b;
                int i = gy9Var3.b0;
                if (i == 2 || i == 6) {
                    gy9Var3.K = SystemClock.elapsedRealtime();
                    rw9 rw9Var = gy9Var3.m;
                    rw9Var.b("recording started: retainedDurationMs=" + gy9Var3.J);
                    gy9Var3.x(3);
                    long j = ((long) gy9Var3.r) - gy9Var3.J;
                    if (j > 0 && !gy9Var3.E) {
                        gy9Var3.i.postDelayed(gy9Var3.Y, j);
                        return;
                    }
                    gy9Var3.E = false;
                    gy9Var3.q();
                    return;
                }
                return;
            default:
                gy9 gy9Var4 = this.b;
                gy9Var4.F = false;
                rw9 rw9Var2 = gy9Var4.m;
                rw9Var2.b("recording segment stopped: state=" + qs9.A(gy9Var4.b0) + ", retainedDurationMs=" + gy9Var4.J);
                if (gy9Var4.D) {
                    gy9Var4.D = false;
                    gy9Var4.i();
                    return;
                } else if (gy9Var4.B) {
                    gy9Var4.B = false;
                    boolean z = gy9Var4.C;
                    gy9Var4.j.execute(new oi7(gy9Var4, gy9Var4.V, z, gy9Var4.U, (byte) 13));
                    return;
                } else if (gy9Var4.b0 == 4) {
                    try {
                        File d = gy9Var4.d("round_video_preview_");
                        gy9Var4.W = d;
                        gy9Var4.O = System.nanoTime();
                        rw9 rw9Var3 = gy9Var4.m;
                        rw9Var3.b("preview snapshot started: file=" + d.getName());
                        gy9Var4.j.execute(new fq9(gy9Var4, gy9Var4.V, d, (byte) 7));
                        return;
                    } catch (IOException e) {
                        gy9Var4.h(e);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
