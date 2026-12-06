package defpackage;

import android.graphics.SurfaceTexture;
public final class prc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final qrc c;

    public prc(qrc qrcVar, boolean z) {
        this.c = qrcVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.prc.run():void");
    }
}
