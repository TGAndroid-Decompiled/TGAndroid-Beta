package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;
public final class tw9 implements Runnable {
    public final byte a;
    public final vw9 b;
    public final Size c;
    public final int d;
    public final boolean e;
    public final RuntimeException[] f;
    public final CountDownLatch h;

    public tw9(vw9 vw9Var, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = vw9Var;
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
        vw9 vw9Var = this.b;
        switch (b) {
            case 0:
                vw9Var.getClass();
                try {
                    try {
                        vw9Var.c = size;
                        vw9Var.l = i;
                        vw9Var.o = z;
                        SurfaceTexture surfaceTexture = vw9Var.x;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = vw9Var.E;
                        if (i2 != 0) {
                            vw9Var.k(i2, i);
                        }
                        qw9 qw9Var = vw9Var.i;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        if (i == vw9Var.g) {
                            str = "NEAREST";
                        }
                        sb.append(str);
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        qw9Var.b(sb.toString());
                    } finally {
                    }
                } catch (RuntimeException e) {
                    runtimeExceptionArr[0] = e;
                }
                return;
            default:
                try {
                    try {
                        vw9Var.a = size;
                        vw9Var.b = size;
                        vw9Var.c = size;
                        vw9Var.j = i;
                        vw9Var.k = i;
                        vw9Var.l = i;
                        vw9Var.m = z;
                        vw9Var.n = z;
                        vw9Var.o = z;
                        SurfaceTexture surfaceTexture2 = vw9Var.v;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = vw9Var.x;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        vw9Var.k(vw9Var.D, vw9Var.k);
                        int i3 = vw9Var.E;
                        if (i3 != 0) {
                            vw9Var.k(i3, vw9Var.l);
                        }
                        fx9 fx9Var = vw9Var.N;
                        if (fx9Var != null) {
                            fx9Var.c = size;
                            fx9Var.d = i;
                            fx9Var.v();
                            fx9Var.B = false;
                            fx9Var.A = 0L;
                        }
                        qw9 qw9Var2 = vw9Var.i;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        if (vw9Var.j == vw9Var.g) {
                            str = "NEAREST";
                        }
                        sb2.append(str);
                        qw9Var2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}
