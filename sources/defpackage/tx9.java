package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
public final class tx9 implements Runnable {
    public final byte a;
    public final iy9 b;

    public tx9(iy9 iy9Var, byte b) {
        this.a = b;
        this.b = iy9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                iy9 iy9Var = this.b;
                cx9 cx9Var = iy9Var.V;
                File file = iy9Var.W;
                if (cx9Var != null) {
                    try {
                        synchronized (cx9Var) {
                            cx9Var.x = true;
                            try {
                                cx9Var.g();
                            } finally {
                                cx9Var.x = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    l9f.c(cx9Var.a);
                }
                if (file != null) {
                    l9f.c(file);
                    return;
                }
                return;
            case 1:
                iy9 iy9Var2 = this.b;
                if (iy9Var2.b0 == 3) {
                    iy9Var2.q();
                    return;
                }
                return;
            case 2:
                iy9 iy9Var3 = this.b;
                int i = iy9Var3.b0;
                if (i == 2 || i == 6) {
                    iy9Var3.K = SystemClock.elapsedRealtime();
                    tw9 tw9Var = iy9Var3.m;
                    tw9Var.b("recording started: retainedDurationMs=" + iy9Var3.J);
                    iy9Var3.x(3);
                    long j = ((long) iy9Var3.r) - iy9Var3.J;
                    if (j > 0 && !iy9Var3.E) {
                        iy9Var3.i.postDelayed(iy9Var3.Y, j);
                        return;
                    }
                    iy9Var3.E = false;
                    iy9Var3.q();
                    return;
                }
                return;
            default:
                iy9 iy9Var4 = this.b;
                iy9Var4.F = false;
                tw9 tw9Var2 = iy9Var4.m;
                tw9Var2.b("recording segment stopped: state=" + ss9.A(iy9Var4.b0) + ", retainedDurationMs=" + iy9Var4.J);
                if (iy9Var4.D) {
                    iy9Var4.D = false;
                    iy9Var4.i();
                    return;
                } else if (iy9Var4.B) {
                    iy9Var4.B = false;
                    boolean z = iy9Var4.C;
                    iy9Var4.j.execute(new qi7(iy9Var4, iy9Var4.V, z, iy9Var4.U, (byte) 13));
                    return;
                } else if (iy9Var4.b0 == 4) {
                    try {
                        File d = iy9Var4.d("round_video_preview_");
                        iy9Var4.W = d;
                        iy9Var4.O = System.nanoTime();
                        tw9 tw9Var3 = iy9Var4.m;
                        tw9Var3.b("preview snapshot started: file=" + d.getName());
                        iy9Var4.j.execute(new hq9(iy9Var4, iy9Var4.V, d, (byte) 7));
                        return;
                    } catch (IOException e) {
                        iy9Var4.h(e);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
