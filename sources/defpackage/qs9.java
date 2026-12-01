package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;
public final class qs9 implements Runnable {
    public final byte a;
    public final ss9 b;
    public final Size c;
    public final int d;
    public final boolean e;
    public final RuntimeException[] f;
    public final CountDownLatch h;

    public qs9(ss9 ss9Var, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = ss9Var;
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
        ss9 ss9Var = this.b;
        switch (b) {
            case 0:
                ss9Var.getClass();
                try {
                    try {
                        ss9Var.c = size;
                        ss9Var.l = i;
                        ss9Var.o = z;
                        SurfaceTexture surfaceTexture = ss9Var.x;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = ss9Var.E;
                        if (i2 != 0) {
                            ss9Var.k(i2, i);
                        }
                        ms9 ms9Var = ss9Var.i;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        if (i == ss9Var.g) {
                            str = "NEAREST";
                        }
                        sb.append(str);
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        ms9Var.b(sb.toString());
                    } finally {
                    }
                } catch (RuntimeException e) {
                    runtimeExceptionArr[0] = e;
                }
                return;
            default:
                try {
                    try {
                        ss9Var.a = size;
                        ss9Var.b = size;
                        ss9Var.c = size;
                        ss9Var.j = i;
                        ss9Var.k = i;
                        ss9Var.l = i;
                        ss9Var.m = z;
                        ss9Var.n = z;
                        ss9Var.o = z;
                        SurfaceTexture surfaceTexture2 = ss9Var.v;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = ss9Var.x;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        ss9Var.k(ss9Var.D, ss9Var.k);
                        int i3 = ss9Var.E;
                        if (i3 != 0) {
                            ss9Var.k(i3, ss9Var.l);
                        }
                        ct9 ct9Var = ss9Var.N;
                        if (ct9Var != null) {
                            ct9Var.c = size;
                            ct9Var.d = i;
                            ct9Var.v();
                            ct9Var.B = false;
                            ct9Var.A = 0L;
                        }
                        ms9 ms9Var2 = ss9Var.i;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        if (ss9Var.j == ss9Var.g) {
                            str = "NEAREST";
                        }
                        sb2.append(str);
                        ms9Var2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}
