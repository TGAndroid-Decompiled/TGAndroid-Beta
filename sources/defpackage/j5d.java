package defpackage;

import android.graphics.SurfaceTexture;
public final class j5d implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final k5d c;

    public j5d(k5d k5dVar, boolean z) {
        this.c = k5dVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j5d.run():void");
    }
}
