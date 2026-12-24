package defpackage;

import android.opengl.EGLDisplay;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
public final class tj3 implements z0d {
    public final byte a;
    public final ak3 b;

    public tj3(ak3 ak3Var, byte b) {
        this.a = b;
        this.b = ak3Var;
    }

    @Override
    public final void run() {
        boolean z;
        long j;
        byte b = this.a;
        ak3 ak3Var = this.b;
        switch (b) {
            case 0:
                sq4 sq4Var = ak3Var.k;
                qs9 qs9Var = ak3Var.v;
                String str = ayc.a;
                if (qs9Var.j == 0) {
                    z = true;
                } else {
                    z = false;
                }
                rcc[] rccVarArr = qs9Var.i;
                if (z) {
                    j = -9223372036854775807L;
                } else {
                    j = rccVarArr[0].b;
                }
                ConcurrentLinkedQueue concurrentLinkedQueue = sq4Var.k;
                sq4Var.A = j;
                for (int i = 0; i < concurrentLinkedQueue.size(); i++) {
                    sq4Var.u.Z(((rcc) concurrentLinkedQueue.remove()).a);
                }
                if (qs9Var.j != 0) {
                    rcc rccVar = rccVarArr[0];
                    qs9Var.c.H0(rccVar.a, rccVar.b);
                    if (qs9Var.j > 1) {
                        rcc rccVar2 = rccVarArr[1];
                        qs9Var.c.H0(rccVar2.a, rccVar2.b);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ak3Var.c();
                return;
            case 2:
                EGLDisplay eGLDisplay = ak3Var.e;
                n95 n95Var = ak3Var.c;
                boolean z2 = ak3Var.d;
                ArrayList arrayList = ak3Var.l;
                try {
                    try {
                        ak3Var.f.c();
                        qs9 qs9Var2 = ak3Var.v;
                        if (qs9Var2 != null) {
                            qs9Var2.release();
                        }
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((t95) arrayList.get(i2)).release();
                        }
                        ak3Var.k.release();
                    } catch (Exception e) {
                        j3e.e("DefaultFrameProcessor", "Error releasing shader program", e);
                    }
                    if (z2) {
                        try {
                            n95Var.N(eGLDisplay);
                            return;
                        } catch (w95 e2) {
                            j3e.e("DefaultFrameProcessor", "Error releasing GL objects", e2);
                            return;
                        }
                    }
                    return;
                } catch (Throwable th) {
                    if (z2) {
                        try {
                            n95Var.N(eGLDisplay);
                        } catch (w95 e3) {
                            j3e.e("DefaultFrameProcessor", "Error releasing GL objects", e3);
                        }
                    }
                    throw th;
                }
            default:
                int i3 = ak3.z;
                ak3Var.c();
                return;
        }
    }
}
