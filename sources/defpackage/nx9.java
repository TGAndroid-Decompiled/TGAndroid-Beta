package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
public final class nx9 implements Runnable {
    public final byte a;
    public final cy9 b;

    public nx9(cy9 cy9Var, byte b) {
        this.a = b;
        this.b = cy9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                cy9 cy9Var = this.b;
                ww9 ww9Var = cy9Var.V;
                File file = cy9Var.W;
                if (ww9Var != null) {
                    try {
                        synchronized (ww9Var) {
                            ww9Var.x = true;
                            try {
                                ww9Var.g();
                            } finally {
                                ww9Var.x = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    x8f.c(ww9Var.a);
                }
                if (file != null) {
                    x8f.c(file);
                    return;
                }
                return;
            case 1:
                cy9 cy9Var2 = this.b;
                if (cy9Var2.b0 == 3) {
                    cy9Var2.q();
                    return;
                }
                return;
            case 2:
                cy9 cy9Var3 = this.b;
                int i = cy9Var3.b0;
                if (i == 2 || i == 6) {
                    cy9Var3.K = SystemClock.elapsedRealtime();
                    nw9 nw9Var = cy9Var3.m;
                    nw9Var.b("recording started: retainedDurationMs=" + cy9Var3.J);
                    cy9Var3.x(3);
                    long j = ((long) cy9Var3.r) - cy9Var3.J;
                    if (j > 0 && !cy9Var3.E) {
                        cy9Var3.i.postDelayed(cy9Var3.Y, j);
                        return;
                    }
                    cy9Var3.E = false;
                    cy9Var3.q();
                    return;
                }
                return;
            default:
                cy9 cy9Var4 = this.b;
                cy9Var4.F = false;
                nw9 nw9Var2 = cy9Var4.m;
                nw9Var2.b("recording segment stopped: state=" + ms9.A(cy9Var4.b0) + ", retainedDurationMs=" + cy9Var4.J);
                if (cy9Var4.D) {
                    cy9Var4.D = false;
                    cy9Var4.i();
                    return;
                } else if (cy9Var4.B) {
                    cy9Var4.B = false;
                    boolean z = cy9Var4.C;
                    cy9Var4.j.execute(new ki7(cy9Var4, cy9Var4.V, z, cy9Var4.U, (byte) 13));
                    return;
                } else if (cy9Var4.b0 == 4) {
                    try {
                        File d = cy9Var4.d("round_video_preview_");
                        cy9Var4.W = d;
                        cy9Var4.O = System.nanoTime();
                        nw9 nw9Var3 = cy9Var4.m;
                        nw9Var3.b("preview snapshot started: file=" + d.getName());
                        cy9Var4.j.execute(new aq9(cy9Var4, cy9Var4.V, d, (byte) 7));
                        return;
                    } catch (IOException e) {
                        cy9Var4.h(e);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
