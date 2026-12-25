package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;
public final class s4a implements Runnable {
    public final byte a;
    public final u4a b;
    public final Size c;
    public final int d;
    public final boolean e;
    public final RuntimeException[] f;
    public final CountDownLatch h;

    public s4a(u4a u4aVar, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = u4aVar;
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
        u4a u4aVar = this.b;
        switch (b) {
            case 0:
                u4aVar.getClass();
                try {
                    try {
                        u4aVar.m = size;
                        u4aVar.v = i;
                        u4aVar.y = z;
                        SurfaceTexture surfaceTexture = u4aVar.H;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = u4aVar.O;
                        if (i2 != 0) {
                            u4aVar.B(i2, i);
                        }
                        f4a f4aVar = u4aVar.s;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        if (i == u4aVar.q) {
                            str = "NEAREST";
                        }
                        sb.append(str);
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        f4aVar.b(sb.toString());
                    } catch (RuntimeException e) {
                        runtimeExceptionArr[0] = e;
                    }
                    return;
                } finally {
                }
            default:
                try {
                    try {
                        u4aVar.k = size;
                        u4aVar.l = size;
                        u4aVar.m = size;
                        u4aVar.t = i;
                        u4aVar.u = i;
                        u4aVar.v = i;
                        u4aVar.w = z;
                        u4aVar.x = z;
                        u4aVar.y = z;
                        SurfaceTexture surfaceTexture2 = u4aVar.F;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = u4aVar.H;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        u4aVar.B(u4aVar.N, u4aVar.u);
                        int i3 = u4aVar.O;
                        if (i3 != 0) {
                            u4aVar.B(i3, u4aVar.v);
                        }
                        d5a d5aVar = u4aVar.X;
                        if (d5aVar != null) {
                            d5aVar.D(size, i);
                        }
                        f4a f4aVar2 = u4aVar.s;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        if (u4aVar.t == u4aVar.q) {
                            str = "NEAREST";
                        }
                        sb2.append(str);
                        f4aVar2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}
