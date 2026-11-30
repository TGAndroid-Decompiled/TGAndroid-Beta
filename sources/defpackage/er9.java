package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
public final class er9 implements Runnable {
    public final byte a;
    public final tr9 b;

    public er9(tr9 tr9Var, byte b) {
        this.a = b;
        this.b = tr9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                tr9 tr9Var = this.b;
                lq9 lq9Var = tr9Var.V;
                File file = tr9Var.W;
                if (lq9Var != null) {
                    try {
                        synchronized (lq9Var) {
                            lq9Var.x = true;
                            try {
                                lq9Var.g();
                            } finally {
                                lq9Var.x = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    u0f.c(lq9Var.a);
                }
                if (file != null) {
                    u0f.c(file);
                    return;
                }
                return;
            case 1:
                tr9 tr9Var2 = this.b;
                if (tr9Var2.b0 == 3) {
                    tr9Var2.q();
                    return;
                }
                return;
            case 2:
                tr9 tr9Var3 = this.b;
                int i = tr9Var3.b0;
                if (i == 2 || i == 6) {
                    tr9Var3.K = SystemClock.elapsedRealtime();
                    cq9 cq9Var = tr9Var3.m;
                    cq9Var.b("recording started: retainedDurationMs=" + tr9Var3.J);
                    tr9Var3.x(3);
                    long j = ((long) tr9Var3.r) - tr9Var3.J;
                    if (j > 0 && !tr9Var3.E) {
                        tr9Var3.i.postDelayed(tr9Var3.Y, j);
                        return;
                    }
                    tr9Var3.E = false;
                    tr9Var3.q();
                    return;
                }
                return;
            default:
                tr9 tr9Var4 = this.b;
                tr9Var4.F = false;
                cq9 cq9Var2 = tr9Var4.m;
                cq9Var2.b("recording segment stopped: state=" + ck9.A(tr9Var4.b0) + ", retainedDurationMs=" + tr9Var4.J);
                if (tr9Var4.D) {
                    tr9Var4.D = false;
                    tr9Var4.i();
                    return;
                } else if (tr9Var4.B) {
                    tr9Var4.B = false;
                    boolean z = tr9Var4.C;
                    tr9Var4.j.execute(new tc7(tr9Var4, tr9Var4.V, z, tr9Var4.U, (byte) 12));
                    return;
                } else if (tr9Var4.b0 == 4) {
                    try {
                        File d = tr9Var4.d("round_video_preview_");
                        tr9Var4.W = d;
                        tr9Var4.O = System.nanoTime();
                        cq9 cq9Var3 = tr9Var4.m;
                        cq9Var3.b("preview snapshot started: file=" + d.getName());
                        tr9Var4.j.execute(new hp9(tr9Var4, tr9Var4.V, d, (byte) 3));
                        return;
                    } catch (IOException e) {
                        tr9Var4.h(e);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
