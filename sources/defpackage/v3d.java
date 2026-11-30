package defpackage;

import android.os.SystemClock;
import org.telegram.utils.twidget.z;
public final class v3d implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;

    public v3d(byte b, Object obj, boolean z) {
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
                    n3d n3dVar = zVar.R;
                    if (n3dVar != null) {
                        if (z) {
                            if (n3dVar.n && n3dVar.m && !n3dVar.o) {
                                z2 = true;
                            }
                            n3dVar.n();
                            if (z2) {
                                if (n3dVar.d != null) {
                                    w6f.n(n3dVar, true);
                                    return;
                                } else {
                                    n3dVar.a();
                                    return;
                                }
                            }
                            return;
                        }
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        if (elapsedRealtime - n3dVar.C > 60000) {
                            n3dVar.C = elapsedRealtime;
                            n3dVar.B = 0;
                        }
                        if (n3dVar.n) {
                            int i = n3dVar.B;
                            n3dVar.B = i + 1;
                            if (i < 2) {
                                z2 = true;
                            }
                        }
                        n3dVar.n();
                        if (n3dVar.d != null) {
                            w6f.n(n3dVar, z2);
                        } else if (z2) {
                            n3dVar.a();
                        }
                        if (!z2) {
                            n3dVar.g("Widget engine stopped");
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            default:
                az7 az7Var = (az7) this.c;
                if (!this.b) {
                    az7Var.H0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
