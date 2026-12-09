package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;
public final class tv9 implements Runnable {
    public final byte a;
    public final vv9 b;
    public final Size c;
    public final int d;
    public final boolean e;
    public final RuntimeException[] f;
    public final CountDownLatch h;

    public tv9(vv9 vv9Var, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = vv9Var;
        this.c = size;
        this.d = i;
        this.e = z;
        this.f = runtimeExceptionArr;
        this.h = countDownLatch;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = "LINEAR";
        CountDownLatch countDownLatch = this.h;
        RuntimeException[] runtimeExceptionArr = this.f;
        boolean z = this.e;
        int i = this.d;
        Size size = this.c;
        vv9 vv9Var = this.b;
        switch (b) {
            case 0:
                vv9Var.getClass();
                try {
                    try {
                        vv9Var.c = size;
                        vv9Var.l = i;
                        vv9Var.o = z;
                        SurfaceTexture surfaceTexture = vv9Var.x;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = vv9Var.E;
                        if (i2 != 0) {
                            vv9Var.k(i2, i);
                        }
                        qv9 qv9Var = vv9Var.i;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        if (i == vv9Var.g) {
                            str = "NEAREST";
                        }
                        sb.append(str);
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        qv9Var.b(sb.toString());
                    } finally {
                    }
                } catch (RuntimeException e) {
                    runtimeExceptionArr[0] = e;
                }
                return;
            default:
                try {
                    try {
                        vv9Var.a = size;
                        vv9Var.b = size;
                        vv9Var.c = size;
                        vv9Var.j = i;
                        vv9Var.k = i;
                        vv9Var.l = i;
                        vv9Var.m = z;
                        vv9Var.n = z;
                        vv9Var.o = z;
                        SurfaceTexture surfaceTexture2 = vv9Var.v;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = vv9Var.x;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        vv9Var.k(vv9Var.D, vv9Var.k);
                        int i3 = vv9Var.E;
                        if (i3 != 0) {
                            vv9Var.k(i3, vv9Var.l);
                        }
                        fw9 fw9Var = vv9Var.N;
                        if (fw9Var != null) {
                            fw9Var.c = size;
                            fw9Var.d = i;
                            fw9Var.v();
                            fw9Var.B = false;
                            fw9Var.A = 0L;
                        }
                        qv9 qv9Var2 = vv9Var.i;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        if (vv9Var.j == vv9Var.g) {
                            str = "NEAREST";
                        }
                        sb2.append(str);
                        qv9Var2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}
