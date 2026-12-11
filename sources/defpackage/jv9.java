package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;
public final class jv9 implements Runnable {
    public final byte a;
    public final lv9 b;
    public final Size c;
    public final int d;
    public final boolean e;
    public final RuntimeException[] f;
    public final CountDownLatch h;

    public jv9(lv9 lv9Var, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = lv9Var;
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
        lv9 lv9Var = this.b;
        switch (b) {
            case 0:
                lv9Var.getClass();
                try {
                    try {
                        lv9Var.c = size;
                        lv9Var.l = i;
                        lv9Var.o = z;
                        SurfaceTexture surfaceTexture = lv9Var.x;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = lv9Var.E;
                        if (i2 != 0) {
                            lv9Var.k(i2, i);
                        }
                        gv9 gv9Var = lv9Var.i;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        if (i == lv9Var.g) {
                            str = "NEAREST";
                        }
                        sb.append(str);
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        gv9Var.b(sb.toString());
                    } finally {
                    }
                } catch (RuntimeException e) {
                    runtimeExceptionArr[0] = e;
                }
                return;
            default:
                try {
                    try {
                        lv9Var.a = size;
                        lv9Var.b = size;
                        lv9Var.c = size;
                        lv9Var.j = i;
                        lv9Var.k = i;
                        lv9Var.l = i;
                        lv9Var.m = z;
                        lv9Var.n = z;
                        lv9Var.o = z;
                        SurfaceTexture surfaceTexture2 = lv9Var.v;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = lv9Var.x;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        lv9Var.k(lv9Var.D, lv9Var.k);
                        int i3 = lv9Var.E;
                        if (i3 != 0) {
                            lv9Var.k(i3, lv9Var.l);
                        }
                        vv9 vv9Var = lv9Var.N;
                        if (vv9Var != null) {
                            vv9Var.c = size;
                            vv9Var.d = i;
                            vv9Var.v();
                            vv9Var.B = false;
                            vv9Var.A = 0L;
                        }
                        gv9 gv9Var2 = lv9Var.i;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        if (lv9Var.j == lv9Var.g) {
                            str = "NEAREST";
                        }
                        sb2.append(str);
                        gv9Var2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}
