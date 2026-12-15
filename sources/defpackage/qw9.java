package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;
public final class qw9 implements Runnable {
    public final byte a;
    public final sw9 b;
    public final Size c;
    public final int d;
    public final boolean e;
    public final RuntimeException[] f;
    public final CountDownLatch h;

    public qw9(sw9 sw9Var, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = sw9Var;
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
        sw9 sw9Var = this.b;
        switch (b) {
            case 0:
                sw9Var.getClass();
                try {
                    try {
                        sw9Var.c = size;
                        sw9Var.l = i;
                        sw9Var.o = z;
                        SurfaceTexture surfaceTexture = sw9Var.x;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = sw9Var.E;
                        if (i2 != 0) {
                            sw9Var.k(i2, i);
                        }
                        nw9 nw9Var = sw9Var.i;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        if (i == sw9Var.g) {
                            str = "NEAREST";
                        }
                        sb.append(str);
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        nw9Var.b(sb.toString());
                    } finally {
                    }
                } catch (RuntimeException e) {
                    runtimeExceptionArr[0] = e;
                }
                return;
            default:
                try {
                    try {
                        sw9Var.a = size;
                        sw9Var.b = size;
                        sw9Var.c = size;
                        sw9Var.j = i;
                        sw9Var.k = i;
                        sw9Var.l = i;
                        sw9Var.m = z;
                        sw9Var.n = z;
                        sw9Var.o = z;
                        SurfaceTexture surfaceTexture2 = sw9Var.v;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = sw9Var.x;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        sw9Var.k(sw9Var.D, sw9Var.k);
                        int i3 = sw9Var.E;
                        if (i3 != 0) {
                            sw9Var.k(i3, sw9Var.l);
                        }
                        cx9 cx9Var = sw9Var.N;
                        if (cx9Var != null) {
                            cx9Var.c = size;
                            cx9Var.d = i;
                            cx9Var.v();
                            cx9Var.B = false;
                            cx9Var.A = 0L;
                        }
                        nw9 nw9Var2 = sw9Var.i;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        if (sw9Var.j == sw9Var.g) {
                            str = "NEAREST";
                        }
                        sb2.append(str);
                        nw9Var2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}
