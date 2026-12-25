package defpackage;

import android.opengl.EGLDisplay;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
public final class rj3 implements nzc {
    public final byte a;
    public final yj3 b;

    public rj3(yj3 yj3Var, byte b) {
        this.a = b;
        this.b = yj3Var;
    }

    @Override
    public final void run() {
        boolean z;
        long j;
        byte b = this.a;
        yj3 yj3Var = this.b;
        switch (b) {
            case 0:
                qq4 qq4Var = yj3Var.k;
                qr9 qr9Var = yj3Var.v;
                String str = swc.a;
                if (qr9Var.j == 0) {
                    z = true;
                } else {
                    z = false;
                }
                gbc[] gbcVarArr = qr9Var.i;
                if (z) {
                    j = -9223372036854775807L;
                } else {
                    j = gbcVarArr[0].b;
                }
                ConcurrentLinkedQueue concurrentLinkedQueue = qq4Var.k;
                qq4Var.A = j;
                for (int i = 0; i < concurrentLinkedQueue.size(); i++) {
                    qq4Var.u.Y(((gbc) concurrentLinkedQueue.remove()).a);
                }
                if (qr9Var.j != 0) {
                    gbc gbcVar = gbcVarArr[0];
                    qr9Var.c.G0(gbcVar.a, gbcVar.b);
                    if (qr9Var.j > 1) {
                        gbc gbcVar2 = gbcVarArr[1];
                        qr9Var.c.G0(gbcVar2.a, gbcVar2.b);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                yj3Var.c();
                return;
            case 2:
                EGLDisplay eGLDisplay = yj3Var.e;
                l95 l95Var = yj3Var.c;
                boolean z2 = yj3Var.d;
                ArrayList arrayList = yj3Var.l;
                try {
                    try {
                        yj3Var.f.c();
                        qr9 qr9Var2 = yj3Var.v;
                        if (qr9Var2 != null) {
                            qr9Var2.release();
                        }
                        for (int i2 = 0; i2 < arrayList.size(); i2++) {
                            ((r95) arrayList.get(i2)).release();
                        }
                        yj3Var.k.release();
                    } catch (Exception e) {
                        b2e.e("DefaultFrameProcessor", "Error releasing shader program", e);
                    }
                    if (z2) {
                        try {
                            l95Var.N(eGLDisplay);
                            return;
                        } catch (u95 e2) {
                            b2e.e("DefaultFrameProcessor", "Error releasing GL objects", e2);
                            return;
                        }
                    }
                    return;
                } catch (Throwable th) {
                    if (z2) {
                        try {
                            l95Var.N(eGLDisplay);
                        } catch (u95 e3) {
                            b2e.e("DefaultFrameProcessor", "Error releasing GL objects", e3);
                        }
                    }
                    throw th;
                }
            default:
                int i3 = yj3.z;
                yj3Var.c();
                return;
        }
    }
}
