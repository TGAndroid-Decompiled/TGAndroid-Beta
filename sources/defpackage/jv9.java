package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
public final class jv9 implements Runnable {
    public final byte a;
    public final yv9 b;

    public jv9(yv9 yv9Var, byte b) {
        this.a = b;
        this.b = yv9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                yv9 yv9Var = this.b;
                su9 su9Var = yv9Var.V;
                File file = yv9Var.W;
                if (su9Var != null) {
                    try {
                        synchronized (su9Var) {
                            su9Var.x = true;
                            try {
                                su9Var.g();
                            } finally {
                                su9Var.x = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    l6f.c(su9Var.a);
                }
                if (file != null) {
                    l6f.c(file);
                    return;
                }
                return;
            case 1:
                yv9 yv9Var2 = this.b;
                if (yv9Var2.b0 == 3) {
                    yv9Var2.q();
                    return;
                }
                return;
            case 2:
                yv9 yv9Var3 = this.b;
                int i = yv9Var3.b0;
                if (i == 2 || i == 6) {
                    yv9Var3.K = SystemClock.elapsedRealtime();
                    ju9 ju9Var = yv9Var3.m;
                    ju9Var.b("recording started: retainedDurationMs=" + yv9Var3.J);
                    yv9Var3.x(3);
                    long j = ((long) yv9Var3.r) - yv9Var3.J;
                    if (j > 0 && !yv9Var3.E) {
                        yv9Var3.i.postDelayed(yv9Var3.Y, j);
                        return;
                    }
                    yv9Var3.E = false;
                    yv9Var3.q();
                    return;
                }
                return;
            default:
                yv9 yv9Var4 = this.b;
                yv9Var4.F = false;
                ju9 ju9Var2 = yv9Var4.m;
                ju9Var2.b("recording segment stopped: state=" + io9.A(yv9Var4.b0) + ", retainedDurationMs=" + yv9Var4.J);
                if (yv9Var4.D) {
                    yv9Var4.D = false;
                    yv9Var4.i();
                    return;
                } else if (yv9Var4.B) {
                    yv9Var4.B = false;
                    boolean z = yv9Var4.C;
                    yv9Var4.j.execute(new ag7(yv9Var4, yv9Var4.V, z, yv9Var4.U, (byte) 14));
                    return;
                } else if (yv9Var4.b0 == 4) {
                    try {
                        File d = yv9Var4.d("round_video_preview_");
                        yv9Var4.W = d;
                        yv9Var4.O = System.nanoTime();
                        ju9 ju9Var3 = yv9Var4.m;
                        ju9Var3.b("preview snapshot started: file=" + d.getName());
                        yv9Var4.j.execute(new ts9(yv9Var4, yv9Var4.V, d, (byte) 4));
                        return;
                    } catch (IOException e) {
                        yv9Var4.h(e);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
