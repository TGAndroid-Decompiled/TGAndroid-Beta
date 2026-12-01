package defpackage;

import android.graphics.SurfaceTexture;
public final class uoc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final voc c;

    public uoc(voc vocVar, boolean z) {
        this.c = vocVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uoc.run():void");
    }
}
