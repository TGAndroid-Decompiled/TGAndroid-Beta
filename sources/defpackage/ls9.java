package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
public final class ls9 implements Runnable {
    public final byte a;
    public final at9 b;

    public ls9(at9 at9Var, byte b) {
        this.a = b;
        this.b = at9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                at9 at9Var = this.b;
                tr9 tr9Var = at9Var.V;
                File file = at9Var.W;
                if (tr9Var != null) {
                    try {
                        synchronized (tr9Var) {
                            tr9Var.x = true;
                            try {
                                tr9Var.g();
                            } finally {
                                tr9Var.x = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    q2f.c(tr9Var.a);
                }
                if (file != null) {
                    q2f.c(file);
                    return;
                }
                return;
            case 1:
                at9 at9Var2 = this.b;
                if (at9Var2.b0 == 3) {
                    at9Var2.q();
                    return;
                }
                return;
            case 2:
                at9 at9Var3 = this.b;
                int i = at9Var3.b0;
                if (i == 2 || i == 6) {
                    at9Var3.K = SystemClock.elapsedRealtime();
                    kr9 kr9Var = at9Var3.m;
                    kr9Var.b("recording started: retainedDurationMs=" + at9Var3.J);
                    at9Var3.x(3);
                    long j = ((long) at9Var3.r) - at9Var3.J;
                    if (j > 0 && !at9Var3.E) {
                        at9Var3.i.postDelayed(at9Var3.Y, j);
                        return;
                    }
                    at9Var3.E = false;
                    at9Var3.q();
                    return;
                }
                return;
            default:
                at9 at9Var4 = this.b;
                at9Var4.F = false;
                kr9 kr9Var2 = at9Var4.m;
                kr9Var2.b("recording segment stopped: state=" + jl9.A(at9Var4.b0) + ", retainedDurationMs=" + at9Var4.J);
                if (at9Var4.D) {
                    at9Var4.D = false;
                    at9Var4.i();
                    return;
                } else if (at9Var4.B) {
                    at9Var4.B = false;
                    boolean z = at9Var4.C;
                    at9Var4.j.execute(new vd7(at9Var4, at9Var4.V, z, at9Var4.U, (byte) 12));
                    return;
                } else if (at9Var4.b0 == 4) {
                    try {
                        File d = at9Var4.d("round_video_preview_");
                        at9Var4.W = d;
                        at9Var4.O = System.nanoTime();
                        kr9 kr9Var3 = at9Var4.m;
                        kr9Var3.b("preview snapshot started: file=" + d.getName());
                        at9Var4.j.execute(new oq9(at9Var4, at9Var4.V, d, (byte) 3));
                        return;
                    } catch (IOException e) {
                        at9Var4.h(e);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
