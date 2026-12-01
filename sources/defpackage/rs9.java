package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;
public final class rs9 implements Runnable {
    public final byte a;
    public final ts9 b;
    public final Size c;
    public final int d;
    public final boolean e;
    public final RuntimeException[] f;
    public final CountDownLatch h;

    public rs9(ts9 ts9Var, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = ts9Var;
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
        ts9 ts9Var = this.b;
        switch (b) {
            case 0:
                ts9Var.getClass();
                try {
                    try {
                        ts9Var.c = size;
                        ts9Var.l = i;
                        ts9Var.o = z;
                        SurfaceTexture surfaceTexture = ts9Var.x;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = ts9Var.E;
                        if (i2 != 0) {
                            ts9Var.k(i2, i);
                        }
                        os9 os9Var = ts9Var.i;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        if (i == ts9Var.g) {
                            str = "NEAREST";
                        }
                        sb.append(str);
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        os9Var.b(sb.toString());
                    } finally {
                    }
                } catch (RuntimeException e) {
                    runtimeExceptionArr[0] = e;
                }
                return;
            default:
                try {
                    try {
                        ts9Var.a = size;
                        ts9Var.b = size;
                        ts9Var.c = size;
                        ts9Var.j = i;
                        ts9Var.k = i;
                        ts9Var.l = i;
                        ts9Var.m = z;
                        ts9Var.n = z;
                        ts9Var.o = z;
                        SurfaceTexture surfaceTexture2 = ts9Var.v;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = ts9Var.x;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        ts9Var.k(ts9Var.D, ts9Var.k);
                        int i3 = ts9Var.E;
                        if (i3 != 0) {
                            ts9Var.k(i3, ts9Var.l);
                        }
                        dt9 dt9Var = ts9Var.N;
                        if (dt9Var != null) {
                            dt9Var.c = size;
                            dt9Var.d = i;
                            dt9Var.v();
                            dt9Var.B = false;
                            dt9Var.A = 0L;
                        }
                        os9 os9Var2 = ts9Var.i;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        if (ts9Var.j == ts9Var.g) {
                            str = "NEAREST";
                        }
                        sb2.append(str);
                        os9Var2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}
