package defpackage;

import android.opengl.EGLDisplay;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
public final class kj3 implements eke {
    public final byte a;
    public final rj3 b;

    public kj3(rj3 rj3Var, byte b) {
        this.a = b;
        this.b = rj3Var;
    }

    @Override
    public final void run() {
        boolean z;
        long j;
        byte b = this.a;
        rj3 rj3Var = this.b;
        switch (b) {
            case 0:
                jq4 jq4Var = rj3Var.k;
                ks9 ks9Var = rj3Var.v;
                String str = ghe.a;
                if (ks9Var.j == 0) {
                    z = true;
                } else {
                    z = false;
                }
                vvd[] vvdVarArr = ks9Var.i;
                if (z) {
                    j = -9223372036854775807L;
                } else {
                    j = vvdVarArr[0].b;
                }
                ConcurrentLinkedQueue concurrentLinkedQueue = jq4Var.k;
                jq4Var.A = j;
                for (int i = 0; i < concurrentLinkedQueue.size(); i++) {
                    jq4Var.u.M(((vvd) concurrentLinkedQueue.remove()).a);
                }
                if (ks9Var.j != 0) {
                    vvd vvdVar = vvdVarArr[0];
                    ks9Var.c.H0(vvdVar.a, vvdVar.b);
                    if (ks9Var.j > 1) {
                        vvd vvdVar2 = vvdVarArr[1];
                        ks9Var.c.H0(vvdVar2.a, vvdVar2.b);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                rj3Var.c();
                return;
            case 2:
                EGLDisplay eGLDisplay = rj3Var.e;
                h95 h95Var = rj3Var.c;
                boolean z2 = rj3Var.d;
                ArrayList arrayList = rj3Var.l;
                try {
                    try {
                        rj3Var.f.c();
                        ks9 ks9Var2 = rj3Var.v;
                        if (ks9Var2 != null) {
                            ks9Var2.release();
                        }
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((n95) arrayList.get(i2)).release();
                        }
                        rj3Var.k.release();
                    } catch (Exception e) {
                        rmf.e("DefaultFrameProcessor", "Error releasing shader program", e);
                    }
                    if (z2) {
                        try {
                            h95Var.H(eGLDisplay);
                            return;
                        } catch (q95 e2) {
                            rmf.e("DefaultFrameProcessor", "Error releasing GL objects", e2);
                            return;
                        }
                    }
                    return;
                } catch (Throwable th) {
                    if (z2) {
                        try {
                            h95Var.H(eGLDisplay);
                        } catch (q95 e3) {
                            rmf.e("DefaultFrameProcessor", "Error releasing GL objects", e3);
                        }
                    }
                    throw th;
                }
            default:
                int i3 = rj3.z;
                rj3Var.c();
                return;
        }
    }
}
