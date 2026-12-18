package defpackage;

import android.opengl.EGLDisplay;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
public final class oi3 implements oyc {
    public final byte a;
    public final wi3 b;

    public oi3(wi3 wi3Var, byte b) {
        this.a = b;
        this.b = wi3Var;
    }

    @Override
    public final void run() {
        boolean z;
        long j;
        byte b = this.a;
        wi3 wi3Var = this.b;
        switch (b) {
            case 0:
                mp4 mp4Var = wi3Var.k;
                yq9 yq9Var = wi3Var.v;
                String str = ovc.a;
                if (yq9Var.j == 0) {
                    z = true;
                } else {
                    z = false;
                }
                pac[] pacVarArr = yq9Var.i;
                if (z) {
                    j = -9223372036854775807L;
                } else {
                    j = pacVarArr[0].b;
                }
                ConcurrentLinkedQueue concurrentLinkedQueue = mp4Var.k;
                mp4Var.A = j;
                for (int i = 0; i < concurrentLinkedQueue.size(); i++) {
                    mp4Var.u.g0(((pac) concurrentLinkedQueue.remove()).a);
                }
                if (yq9Var.j != 0) {
                    pac pacVar = pacVarArr[0];
                    yq9Var.c.Z0(pacVar.a, pacVar.b);
                    if (yq9Var.j > 1) {
                        pac pacVar2 = pacVarArr[1];
                        yq9Var.c.Z0(pacVar2.a, pacVar2.b);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                wi3Var.c();
                return;
            case 2:
                EGLDisplay eGLDisplay = wi3Var.e;
                e85 e85Var = wi3Var.c;
                boolean z2 = wi3Var.d;
                ArrayList arrayList = wi3Var.l;
                try {
                    try {
                        wi3Var.f.c();
                        yq9 yq9Var2 = wi3Var.v;
                        if (yq9Var2 != null) {
                            yq9Var2.release();
                        }
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((k85) arrayList.get(i2)).release();
                        }
                        wi3Var.k.release();
                    } catch (Exception e) {
                        v0e.e("DefaultFrameProcessor", "Error releasing shader program", e);
                    }
                    if (z2) {
                        try {
                            e85Var.A(eGLDisplay);
                            return;
                        } catch (n85 e2) {
                            v0e.e("DefaultFrameProcessor", "Error releasing GL objects", e2);
                            return;
                        }
                    }
                    return;
                } catch (Throwable th) {
                    if (z2) {
                        try {
                            e85Var.A(eGLDisplay);
                        } catch (n85 e3) {
                            v0e.e("DefaultFrameProcessor", "Error releasing GL objects", e3);
                        }
                    }
                    throw th;
                }
            default:
                int i3 = wi3.z;
                wi3Var.c();
                return;
        }
    }
}
