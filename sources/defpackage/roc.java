package defpackage;

import android.graphics.SurfaceTexture;
public final class roc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final soc c;

    public roc(soc socVar, boolean z) {
        this.c = socVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.roc.run():void");
    }
}
