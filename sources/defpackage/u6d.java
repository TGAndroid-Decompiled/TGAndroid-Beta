package defpackage;

import android.graphics.SurfaceTexture;
public final class u6d implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final v6d c;

    public u6d(v6d v6dVar, boolean z) {
        this.c = v6dVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u6d.run():void");
    }
}
