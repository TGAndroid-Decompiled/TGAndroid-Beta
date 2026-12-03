package defpackage;

import android.os.SystemClock;
import java.io.File;
import java.io.IOException;
public final class du9 implements Runnable {
    public final byte a;
    public final su9 b;

    public du9(su9 su9Var, byte b) {
        this.a = b;
        this.b = su9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                su9 su9Var = this.b;
                mt9 mt9Var = su9Var.V;
                File file = su9Var.W;
                if (mt9Var != null) {
                    try {
                        synchronized (mt9Var) {
                            mt9Var.x = true;
                            try {
                                mt9Var.g();
                            } finally {
                                mt9Var.x = false;
                            }
                        }
                    } catch (IOException unused) {
                    }
                    r4f.c(mt9Var.a);
                }
                if (file != null) {
                    r4f.c(file);
                    return;
                }
                return;
            case 1:
                su9 su9Var2 = this.b;
                if (su9Var2.b0 == 3) {
                    su9Var2.q();
                    return;
                }
                return;
            case 2:
                su9 su9Var3 = this.b;
                int i = su9Var3.b0;
                if (i == 2 || i == 6) {
                    su9Var3.K = SystemClock.elapsedRealtime();
                    dt9 dt9Var = su9Var3.m;
                    dt9Var.b("recording started: retainedDurationMs=" + su9Var3.J);
                    su9Var3.x(3);
                    long j = ((long) su9Var3.r) - su9Var3.J;
                    if (j > 0 && !su9Var3.E) {
                        su9Var3.i.postDelayed(su9Var3.Y, j);
                        return;
                    }
                    su9Var3.E = false;
                    su9Var3.q();
                    return;
                }
                return;
            default:
                su9 su9Var4 = this.b;
                su9Var4.F = false;
                dt9 dt9Var2 = su9Var4.m;
                dt9Var2.b("recording segment stopped: state=" + cn9.A(su9Var4.b0) + ", retainedDurationMs=" + su9Var4.J);
                if (su9Var4.D) {
                    su9Var4.D = false;
                    su9Var4.i();
                    return;
                } else if (su9Var4.B) {
                    su9Var4.B = false;
                    boolean z = su9Var4.C;
                    su9Var4.j.execute(new pf7(su9Var4, su9Var4.V, z, su9Var4.U, (byte) 12));
                    return;
                } else if (su9Var4.b0 == 4) {
                    try {
                        File d = su9Var4.d("round_video_preview_");
                        su9Var4.W = d;
                        su9Var4.O = System.nanoTime();
                        dt9 dt9Var3 = su9Var4.m;
                        dt9Var3.b("preview snapshot started: file=" + d.getName());
                        su9Var4.j.execute(new hs9(su9Var4, su9Var4.V, d, (byte) 3));
                        return;
                    } catch (IOException e) {
                        su9Var4.h(e);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
