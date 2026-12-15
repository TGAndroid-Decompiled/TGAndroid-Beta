package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;
public final class uw9 implements Runnable {
    public final byte a;
    public final ww9 b;
    public final Size c;
    public final int d;
    public final boolean e;
    public final RuntimeException[] f;
    public final CountDownLatch h;

    public uw9(ww9 ww9Var, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = ww9Var;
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
        ww9 ww9Var = this.b;
        switch (b) {
            case 0:
                ww9Var.getClass();
                try {
                    try {
                        ww9Var.c = size;
                        ww9Var.l = i;
                        ww9Var.o = z;
                        SurfaceTexture surfaceTexture = ww9Var.x;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = ww9Var.E;
                        if (i2 != 0) {
                            ww9Var.k(i2, i);
                        }
                        rw9 rw9Var = ww9Var.i;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        if (i == ww9Var.g) {
                            str = "NEAREST";
                        }
                        sb.append(str);
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        rw9Var.b(sb.toString());
                    } finally {
                    }
                } catch (RuntimeException e) {
                    runtimeExceptionArr[0] = e;
                }
                return;
            default:
                try {
                    try {
                        ww9Var.a = size;
                        ww9Var.b = size;
                        ww9Var.c = size;
                        ww9Var.j = i;
                        ww9Var.k = i;
                        ww9Var.l = i;
                        ww9Var.m = z;
                        ww9Var.n = z;
                        ww9Var.o = z;
                        SurfaceTexture surfaceTexture2 = ww9Var.v;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = ww9Var.x;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        ww9Var.k(ww9Var.D, ww9Var.k);
                        int i3 = ww9Var.E;
                        if (i3 != 0) {
                            ww9Var.k(i3, ww9Var.l);
                        }
                        gx9 gx9Var = ww9Var.N;
                        if (gx9Var != null) {
                            gx9Var.c = size;
                            gx9Var.d = i;
                            gx9Var.v();
                            gx9Var.B = false;
                            gx9Var.A = 0L;
                        }
                        rw9 rw9Var2 = ww9Var.i;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        if (ww9Var.j == ww9Var.g) {
                            str = "NEAREST";
                        }
                        sb2.append(str);
                        rw9Var2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}
