package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;
public final class gt9 implements Runnable {
    public final byte a;
    public final it9 b;
    public final Size c;
    public final int d;
    public final boolean e;
    public final RuntimeException[] f;
    public final CountDownLatch h;

    public gt9(it9 it9Var, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = it9Var;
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
        it9 it9Var = this.b;
        switch (b) {
            case 0:
                it9Var.getClass();
                try {
                    try {
                        it9Var.c = size;
                        it9Var.l = i;
                        it9Var.o = z;
                        SurfaceTexture surfaceTexture = it9Var.x;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = it9Var.E;
                        if (i2 != 0) {
                            it9Var.k(i2, i);
                        }
                        dt9 dt9Var = it9Var.i;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        if (i == it9Var.g) {
                            str = "NEAREST";
                        }
                        sb.append(str);
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        dt9Var.b(sb.toString());
                    } finally {
                    }
                } catch (RuntimeException e) {
                    runtimeExceptionArr[0] = e;
                }
                return;
            default:
                try {
                    try {
                        it9Var.a = size;
                        it9Var.b = size;
                        it9Var.c = size;
                        it9Var.j = i;
                        it9Var.k = i;
                        it9Var.l = i;
                        it9Var.m = z;
                        it9Var.n = z;
                        it9Var.o = z;
                        SurfaceTexture surfaceTexture2 = it9Var.v;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = it9Var.x;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        it9Var.k(it9Var.D, it9Var.k);
                        int i3 = it9Var.E;
                        if (i3 != 0) {
                            it9Var.k(i3, it9Var.l);
                        }
                        st9 st9Var = it9Var.N;
                        if (st9Var != null) {
                            st9Var.c = size;
                            st9Var.d = i;
                            st9Var.v();
                            st9Var.B = false;
                            st9Var.A = 0L;
                        }
                        dt9 dt9Var2 = it9Var.i;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        if (it9Var.j == it9Var.g) {
                            str = "NEAREST";
                        }
                        sb2.append(str);
                        dt9Var2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}
