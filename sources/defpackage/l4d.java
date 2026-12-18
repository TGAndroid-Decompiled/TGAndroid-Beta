package defpackage;

import android.graphics.SurfaceTexture;
public final class l4d implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final m4d c;

    public l4d(m4d m4dVar, boolean z) {
        this.c = m4dVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l4d.run():void");
    }
}
