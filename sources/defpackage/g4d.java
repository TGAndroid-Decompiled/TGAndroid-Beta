package defpackage;

import android.os.SystemClock;
import org.telegram.utils.twidget.z;
public final class g4d implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public g4d(byte b, Object obj, boolean z) {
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
                    y3d y3dVar = zVar.R;
                    if (y3dVar != null) {
                        if (z) {
                            if (y3dVar.n && y3dVar.m && !y3dVar.o) {
                                z2 = true;
                            }
                            y3dVar.n();
                            if (z2) {
                                if (y3dVar.d != null) {
                                    i7f.l(y3dVar, true);
                                    return;
                                } else {
                                    y3dVar.a();
                                    return;
                                }
                            }
                            return;
                        }
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (elapsedRealtime - y3dVar.C > 60000) {
                            y3dVar.C = elapsedRealtime;
                            y3dVar.B = 0;
                        }
                        if (y3dVar.n) {
                            int i = y3dVar.B;
                            y3dVar.B = i + 1;
                            if (i < 2) {
                                z2 = true;
                            }
                        }
                        y3dVar.n();
                        if (y3dVar.d != null) {
                            i7f.l(y3dVar, z2);
                        } else if (z2) {
                            y3dVar.a();
                        }
                        if (!z2) {
                            y3dVar.g("Widget engine stopped");
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                mz7 mz7Var = (mz7) this.c;
                if (!this.b) {
                    mz7Var.N0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
