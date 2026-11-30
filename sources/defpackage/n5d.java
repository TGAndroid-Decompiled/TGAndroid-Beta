package defpackage;

import android.os.SystemClock;
import org.telegram.utils.twidget.z;
public final class n5d implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public n5d(byte b, Object obj, boolean z) {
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
                    f5d f5dVar = zVar.R;
                    if (f5dVar != null) {
                        if (z) {
                            if (f5dVar.n && f5dVar.m && !f5dVar.o) {
                                z2 = true;
                            }
                            f5dVar.n();
                            if (z2) {
                                if (f5dVar.d != null) {
                                    o8f.n(f5dVar, true);
                                    return;
                                } else {
                                    f5dVar.a();
                                    return;
                                }
                            }
                            return;
                        }
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (elapsedRealtime - f5dVar.C > 60000) {
                            f5dVar.C = elapsedRealtime;
                            f5dVar.B = 0;
                        }
                        if (f5dVar.n) {
                            int i = f5dVar.B;
                            f5dVar.B = i + 1;
                            if (i < 2) {
                                z2 = true;
                            }
                        }
                        f5dVar.n();
                        if (f5dVar.d != null) {
                            o8f.n(f5dVar, z2);
                        } else if (z2) {
                            f5dVar.a();
                        }
                        if (!z2) {
                            f5dVar.g("Widget engine stopped");
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                h08 h08Var = (h08) this.c;
                if (!this.b) {
                    h08Var.N0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
