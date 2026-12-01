package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
public final class nt9 implements Runnable {
    public final byte a;
    public final cu9 b;

    public nt9(cu9 cu9Var, byte b) {
        this.a = b;
        this.b = cu9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                cu9 cu9Var = this.b;
                ws9 ws9Var = cu9Var.V;
                File file = cu9Var.W;
                if (ws9Var != null) {
                    try {
                        synchronized (ws9Var) {
                            ws9Var.x = true;
                            try {
                                ws9Var.g();
                            } finally {
                                ws9Var.x = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    t3f.c(ws9Var.a);
                }
                if (file != null) {
                    t3f.c(file);
                    return;
                }
                return;
            case 1:
                cu9 cu9Var2 = this.b;
                if (cu9Var2.b0 == 3) {
                    cu9Var2.q();
                    return;
                }
                return;
            case 2:
                cu9 cu9Var3 = this.b;
                int i = cu9Var3.b0;
                if (i == 2 || i == 6) {
                    cu9Var3.K = SystemClock.elapsedRealtime();
                    ms9 ms9Var = cu9Var3.m;
                    ms9Var.b("recording started: retainedDurationMs=" + cu9Var3.J);
                    cu9Var3.x(3);
                    long j = ((long) cu9Var3.r) - cu9Var3.J;
                    if (j > 0 && !cu9Var3.E) {
                        cu9Var3.i.postDelayed(cu9Var3.Y, j);
                        return;
                    }
                    cu9Var3.E = false;
                    cu9Var3.q();
                    return;
                }
                return;
            default:
                cu9 cu9Var4 = this.b;
                cu9Var4.F = false;
                ms9 ms9Var2 = cu9Var4.m;
                ms9Var2.b("recording segment stopped: state=" + mm9.A(cu9Var4.b0) + ", retainedDurationMs=" + cu9Var4.J);
                if (cu9Var4.D) {
                    cu9Var4.D = false;
                    cu9Var4.i();
                    return;
                } else if (cu9Var4.B) {
                    cu9Var4.B = false;
                    boolean z = cu9Var4.C;
                    cu9Var4.j.execute(new we7(cu9Var4, cu9Var4.V, z, cu9Var4.U, (byte) 12));
                    return;
                } else if (cu9Var4.b0 == 4) {
                    try {
                        File d = cu9Var4.d("round_video_preview_");
                        cu9Var4.W = d;
                        cu9Var4.O = System.nanoTime();
                        ms9 ms9Var3 = cu9Var4.m;
                        ms9Var3.b("preview snapshot started: file=" + d.getName());
                        cu9Var4.j.execute(new os9(cu9Var4, cu9Var4.V, d, (byte) 2));
                        return;
                    } catch (IOException e) {
                        cu9Var4.h(e);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
