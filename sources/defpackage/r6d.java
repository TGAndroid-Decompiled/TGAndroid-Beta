package defpackage;

import android.os.SystemClock;
import org.telegram.utils.twidget.z;
public final class r6d implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public r6d(byte b, Object obj, boolean z) {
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
                    j6d j6dVar = zVar.R;
                    if (j6dVar != null) {
                        if (z) {
                            if (j6dVar.n && j6dVar.m && !j6dVar.o) {
                                z2 = true;
                            }
                            j6dVar.n();
                            if (z2) {
                                if (j6dVar.d != null) {
                                    q9f.n(j6dVar, true);
                                    return;
                                } else {
                                    j6dVar.a();
                                    return;
                                }
                            }
                            return;
                        }
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (elapsedRealtime - j6dVar.C > 60000) {
                            j6dVar.C = elapsedRealtime;
                            j6dVar.B = 0;
                        }
                        if (j6dVar.n) {
                            int i = j6dVar.B;
                            j6dVar.B = i + 1;
                            if (i < 2) {
                                z2 = true;
                            }
                        }
                        j6dVar.n();
                        if (j6dVar.d != null) {
                            q9f.n(j6dVar, z2);
                        } else if (z2) {
                            j6dVar.a();
                        }
                        if (!z2) {
                            j6dVar.g("Widget engine stopped");
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                l18 l18Var = (l18) this.c;
                if (!this.b) {
                    l18Var.N0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
