package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;
public final class pq9 implements Runnable {
    public final byte a;
    public final rq9 b;
    public final Size c;
    public final int d;
    public final boolean e;
    public final RuntimeException[] f;
    public final CountDownLatch h;

    public pq9(rq9 rq9Var, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = rq9Var;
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
        rq9 rq9Var = this.b;
        switch (b) {
            case 0:
                rq9Var.getClass();
                try {
                    try {
                        rq9Var.c = size;
                        rq9Var.l = i;
                        rq9Var.o = z;
                        SurfaceTexture surfaceTexture = rq9Var.x;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = rq9Var.E;
                        if (i2 != 0) {
                            rq9Var.k(i2, i);
                        }
                        mq9 mq9Var = rq9Var.i;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        if (i == rq9Var.g) {
                            str = "NEAREST";
                        }
                        sb.append(str);
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        mq9Var.b(sb.toString());
                    } finally {
                    }
                } catch (RuntimeException e) {
                    runtimeExceptionArr[0] = e;
                }
                return;
            default:
                try {
                    try {
                        rq9Var.a = size;
                        rq9Var.b = size;
                        rq9Var.c = size;
                        rq9Var.j = i;
                        rq9Var.k = i;
                        rq9Var.l = i;
                        rq9Var.m = z;
                        rq9Var.n = z;
                        rq9Var.o = z;
                        SurfaceTexture surfaceTexture2 = rq9Var.v;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = rq9Var.x;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        rq9Var.k(rq9Var.D, rq9Var.k);
                        int i3 = rq9Var.E;
                        if (i3 != 0) {
                            rq9Var.k(i3, rq9Var.l);
                        }
                        br9 br9Var = rq9Var.N;
                        if (br9Var != null) {
                            br9Var.c = size;
                            br9Var.d = i;
                            br9Var.v();
                            br9Var.B = false;
                            br9Var.A = 0L;
                        }
                        mq9 mq9Var2 = rq9Var.i;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        if (rq9Var.j == rq9Var.g) {
                            str = "NEAREST";
                        }
                        sb2.append(str);
                        mq9Var2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}
