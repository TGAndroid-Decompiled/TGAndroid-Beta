package defpackage;

import android.os.SystemClock;
import org.telegram.utils.twidget.z;
public final class s6d implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public s6d(byte b, Object obj, boolean z) {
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
                    k6d k6dVar = zVar.R;
                    if (k6dVar != null) {
                        if (z) {
                            if (k6dVar.n && k6dVar.m && !k6dVar.o) {
                                z2 = true;
                            }
                            k6dVar.n();
                            if (z2) {
                                if (k6dVar.d != null) {
                                    r9f.n(k6dVar, true);
                                    return;
                                } else {
                                    k6dVar.a();
                                    return;
                                }
                            }
                            return;
                        }
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (elapsedRealtime - k6dVar.C > 60000) {
                            k6dVar.C = elapsedRealtime;
                            k6dVar.B = 0;
                        }
                        if (k6dVar.n) {
                            int i = k6dVar.B;
                            k6dVar.B = i + 1;
                            if (i < 2) {
                                z2 = true;
                            }
                        }
                        k6dVar.n();
                        if (k6dVar.d != null) {
                            r9f.n(k6dVar, z2);
                        } else if (z2) {
                            k6dVar.a();
                        }
                        if (!z2) {
                            k6dVar.g("Widget engine stopped");
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                m18 m18Var = (m18) this.c;
                if (!this.b) {
                    m18Var.N0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
