package defpackage;

import android.os.SystemClock;
import org.telegram.utils.twidget.z;
public final class q7d implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public q7d(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                z zVar = (z) this.c;
                boolean z = this.b;
                if (!zVar.A && zVar.v != 0) {
                    zVar.v = 0L;
                    boolean z2 = false;
                    zVar.o.set(false);
                    zVar.U = "Widget engine stopped";
                    i7d i7dVar = zVar.R;
                    if (i7dVar != null) {
                        if (z) {
                            if (i7dVar.n && i7dVar.m && !i7dVar.o) {
                                z2 = true;
                            }
                            i7dVar.n();
                            if (z2) {
                                if (i7dVar.d != null) {
                                    qaf.k(i7dVar, true);
                                    return;
                                } else {
                                    i7dVar.a();
                                    return;
                                }
                            }
                            return;
                        }
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (elapsedRealtime - i7dVar.C > 60000) {
                            i7dVar.C = elapsedRealtime;
                            i7dVar.B = 0;
                        }
                        if (i7dVar.n) {
                            int i = i7dVar.B;
                            i7dVar.B = i + 1;
                            if (i < 2) {
                                z2 = true;
                            }
                        }
                        i7dVar.n();
                        if (i7dVar.d != null) {
                            qaf.k(i7dVar, z2);
                        } else if (z2) {
                            i7dVar.a();
                        }
                        if (!z2) {
                            i7dVar.g("Widget engine stopped");
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                b28 b28Var = (b28) this.c;
                if (!this.b) {
                    b28Var.R0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
