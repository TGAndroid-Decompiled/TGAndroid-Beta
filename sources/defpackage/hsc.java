package defpackage;

import android.graphics.SurfaceTexture;
public final class hsc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final isc c;

    public hsc(isc iscVar, boolean z) {
        this.c = iscVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hsc.run():void");
    }
}
