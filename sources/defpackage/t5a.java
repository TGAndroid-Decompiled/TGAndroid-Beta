package defpackage;

import android.graphics.SurfaceTexture;
import android.util.Size;
import java.util.concurrent.CountDownLatch;
public final class t5a implements Runnable {
    public final byte a;
    public final v5a b;
    public final Size c;
    public final int d;
    public final boolean e;
    public final RuntimeException[] f;
    public final CountDownLatch h;

    public t5a(v5a v5aVar, Size size, int i, boolean z, RuntimeException[] runtimeExceptionArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = v5aVar;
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
        v5a v5aVar = this.b;
        switch (b) {
            case 0:
                v5aVar.getClass();
                try {
                    try {
                        v5aVar.m = size;
                        v5aVar.v = i;
                        v5aVar.y = z;
                        SurfaceTexture surfaceTexture = v5aVar.H;
                        if (surfaceTexture != null) {
                            surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        int i2 = v5aVar.O;
                        if (i2 != 0) {
                            v5aVar.z(i2, i);
                        }
                        g5a g5aVar = v5aVar.s;
                        StringBuilder sb = new StringBuilder("GL secondary input configured: input=");
                        sb.append(size);
                        sb.append(", crop=");
                        sb.append(i);
                        sb.append(", filter=");
                        if (i == v5aVar.q) {
                            str = "NEAREST";
                        }
                        sb.append(str);
                        sb.append(", timestampRealtime=");
                        sb.append(z);
                        g5aVar.b(sb.toString());
                    } catch (RuntimeException e) {
                        runtimeExceptionArr[0] = e;
                    }
                    return;
                } finally {
                }
            default:
                try {
                    try {
                        v5aVar.k = size;
                        v5aVar.l = size;
                        v5aVar.m = size;
                        v5aVar.t = i;
                        v5aVar.u = i;
                        v5aVar.v = i;
                        v5aVar.w = z;
                        v5aVar.x = z;
                        v5aVar.y = z;
                        SurfaceTexture surfaceTexture2 = v5aVar.F;
                        if (surfaceTexture2 != null) {
                            surfaceTexture2.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        SurfaceTexture surfaceTexture3 = v5aVar.H;
                        if (surfaceTexture3 != null) {
                            surfaceTexture3.setDefaultBufferSize(size.getWidth(), size.getHeight());
                        }
                        v5aVar.z(v5aVar.N, v5aVar.u);
                        int i3 = v5aVar.O;
                        if (i3 != 0) {
                            v5aVar.z(i3, v5aVar.v);
                        }
                        e6a e6aVar = v5aVar.X;
                        if (e6aVar != null) {
                            e6aVar.D(size, i);
                        }
                        g5a g5aVar2 = v5aVar.s;
                        StringBuilder sb2 = new StringBuilder("GL input updated: input=");
                        sb2.append(size);
                        sb2.append(", crop=");
                        sb2.append(i);
                        sb2.append(", filter=");
                        if (v5aVar.t == v5aVar.q) {
                            str = "NEAREST";
                        }
                        sb2.append(str);
                        g5aVar2.b(sb2.toString());
                    } catch (RuntimeException e2) {
                        runtimeExceptionArr[0] = e2;
                    }
                    return;
                } finally {
                }
        }
    }
}
