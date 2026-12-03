package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
public final class eu9 implements Runnable {
    public final byte a;
    public final tu9 b;

    public eu9(tu9 tu9Var, byte b) {
        this.a = b;
        this.b = tu9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                tu9 tu9Var = this.b;
                nt9 nt9Var = tu9Var.V;
                File file = tu9Var.W;
                if (nt9Var != null) {
                    try {
                        synchronized (nt9Var) {
                            nt9Var.x = true;
                            try {
                                nt9Var.g();
                            } finally {
                                nt9Var.x = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    r4f.c(nt9Var.a);
                }
                if (file != null) {
                    r4f.c(file);
                    return;
                }
                return;
            case 1:
                tu9 tu9Var2 = this.b;
                if (tu9Var2.b0 == 3) {
                    tu9Var2.q();
                    return;
                }
                return;
            case 2:
                tu9 tu9Var3 = this.b;
                int i = tu9Var3.b0;
                if (i == 2 || i == 6) {
                    tu9Var3.K = SystemClock.elapsedRealtime();
                    et9 et9Var = tu9Var3.m;
                    et9Var.b("recording started: retainedDurationMs=" + tu9Var3.J);
                    tu9Var3.x(3);
                    long j = ((long) tu9Var3.r) - tu9Var3.J;
                    if (j > 0 && !tu9Var3.E) {
                        tu9Var3.i.postDelayed(tu9Var3.Y, j);
                        return;
                    }
                    tu9Var3.E = false;
                    tu9Var3.q();
                    return;
                }
                return;
            default:
                tu9 tu9Var4 = this.b;
                tu9Var4.F = false;
                et9 et9Var2 = tu9Var4.m;
                et9Var2.b("recording segment stopped: state=" + ep9.A(tu9Var4.b0) + ", retainedDurationMs=" + tu9Var4.J);
                if (tu9Var4.D) {
                    tu9Var4.D = false;
                    tu9Var4.i();
                    return;
                } else if (tu9Var4.B) {
                    tu9Var4.B = false;
                    boolean z = tu9Var4.C;
                    tu9Var4.j.execute(new rf7(tu9Var4, tu9Var4.V, z, tu9Var4.U, (byte) 12));
                    return;
                } else if (tu9Var4.b0 == 4) {
                    try {
                        File d = tu9Var4.d("round_video_preview_");
                        tu9Var4.W = d;
                        tu9Var4.O = System.nanoTime();
                        et9 et9Var3 = tu9Var4.m;
                        et9Var3.b("preview snapshot started: file=" + d.getName());
                        tu9Var4.j.execute(new is9(tu9Var4, tu9Var4.V, d, (byte) 3));
                        return;
                    } catch (IOException e) {
                        tu9Var4.h(e);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
