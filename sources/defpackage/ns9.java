package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;
public final class ns9 implements Runnable {
    public final byte a;
    public final ps9 b;
    public final Size c;
    public final int d;
    public final boolean e;
    public final RuntimeException[] f;
    public final CountDownLatch h;

    public ns9(ps9 ps9Var, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = ps9Var;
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
        ps9 ps9Var = this.b;
        switch (b) {
            case 0:
                ps9Var.getClass();
                try {
                    try {
                        ps9Var.c = size;
                        ps9Var.l = i;
                        ps9Var.o = z;
                        SurfaceTexture surfaceTexture = ps9Var.x;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = ps9Var.E;
                        if (i2 != 0) {
                            ps9Var.k(i2, i);
                        }
                        js9 js9Var = ps9Var.i;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        if (i == ps9Var.g) {
                            str = "NEAREST";
                        }
                        sb.append(str);
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        js9Var.b(sb.toString());
                    } finally {
                    }
                } catch (RuntimeException e) {
                    runtimeExceptionArr[0] = e;
                }
                return;
            default:
                try {
                    try {
                        ps9Var.a = size;
                        ps9Var.b = size;
                        ps9Var.c = size;
                        ps9Var.j = i;
                        ps9Var.k = i;
                        ps9Var.l = i;
                        ps9Var.m = z;
                        ps9Var.n = z;
                        ps9Var.o = z;
                        SurfaceTexture surfaceTexture2 = ps9Var.v;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = ps9Var.x;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        ps9Var.k(ps9Var.D, ps9Var.k);
                        int i3 = ps9Var.E;
                        if (i3 != 0) {
                            ps9Var.k(i3, ps9Var.l);
                        }
                        zs9 zs9Var = ps9Var.N;
                        if (zs9Var != null) {
                            zs9Var.c = size;
                            zs9Var.d = i;
                            zs9Var.v();
                            zs9Var.B = false;
                            zs9Var.A = 0L;
                        }
                        js9 js9Var2 = ps9Var.i;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        if (ps9Var.j == ps9Var.g) {
                            str = "NEAREST";
                        }
                        sb2.append(str);
                        js9Var2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}
