package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;
public final class mu9 implements Runnable {
    public final byte a;
    public final ou9 b;
    public final Size c;
    public final int d;
    public final boolean e;
    public final RuntimeException[] f;
    public final CountDownLatch h;

    public mu9(ou9 ou9Var, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = ou9Var;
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
        ou9 ou9Var = this.b;
        switch (b) {
            case 0:
                ou9Var.getClass();
                try {
                    try {
                        ou9Var.c = size;
                        ou9Var.l = i;
                        ou9Var.o = z;
                        SurfaceTexture surfaceTexture = ou9Var.x;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = ou9Var.E;
                        if (i2 != 0) {
                            ou9Var.k(i2, i);
                        }
                        ju9 ju9Var = ou9Var.i;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        if (i == ou9Var.g) {
                            str = "NEAREST";
                        }
                        sb.append(str);
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        ju9Var.b(sb.toString());
                    } finally {
                    }
                } catch (RuntimeException e) {
                    runtimeExceptionArr[0] = e;
                }
                return;
            default:
                try {
                    try {
                        ou9Var.a = size;
                        ou9Var.b = size;
                        ou9Var.c = size;
                        ou9Var.j = i;
                        ou9Var.k = i;
                        ou9Var.l = i;
                        ou9Var.m = z;
                        ou9Var.n = z;
                        ou9Var.o = z;
                        SurfaceTexture surfaceTexture2 = ou9Var.v;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = ou9Var.x;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        ou9Var.k(ou9Var.D, ou9Var.k);
                        int i3 = ou9Var.E;
                        if (i3 != 0) {
                            ou9Var.k(i3, ou9Var.l);
                        }
                        yu9 yu9Var = ou9Var.N;
                        if (yu9Var != null) {
                            yu9Var.c = size;
                            yu9Var.d = i;
                            yu9Var.v();
                            yu9Var.B = false;
                            yu9Var.A = 0L;
                        }
                        ju9 ju9Var2 = ou9Var.i;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        if (ou9Var.j == ou9Var.g) {
                            str = "NEAREST";
                        }
                        sb2.append(str);
                        ju9Var2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}
