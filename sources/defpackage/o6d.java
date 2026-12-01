package defpackage;

import android.os.SystemClock;
import org.telegram.utils.twidget.z;
public final class o6d implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public o6d(byte b, Object obj, boolean z) {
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
                    g6d g6dVar = zVar.R;
                    if (g6dVar != null) {
                        if (z) {
                            if (g6dVar.n && g6dVar.m && !g6dVar.o) {
                                z2 = true;
                            }
                            g6dVar.n();
                            if (z2) {
                                if (g6dVar.d != null) {
                                    n9f.n(g6dVar, true);
                                    return;
                                } else {
                                    g6dVar.a();
                                    return;
                                }
                            }
                            return;
                        }
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (elapsedRealtime - g6dVar.C > 60000) {
                            g6dVar.C = elapsedRealtime;
                            g6dVar.B = 0;
                        }
                        if (g6dVar.n) {
                            int i = g6dVar.B;
                            g6dVar.B = i + 1;
                            if (i < 2) {
                                z2 = true;
                            }
                        }
                        g6dVar.n();
                        if (g6dVar.d != null) {
                            n9f.n(g6dVar, z2);
                        } else if (z2) {
                            g6dVar.a();
                        }
                        if (!z2) {
                            g6dVar.g("Widget engine stopped");
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                i18 i18Var = (i18) this.c;
                if (!this.b) {
                    i18Var.N0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
