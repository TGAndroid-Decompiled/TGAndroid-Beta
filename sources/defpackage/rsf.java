package defpackage;

import android.graphics.SurfaceTexture;
public final class rsf implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final ssf c;

    public rsf(ssf ssfVar, boolean z) {
        this.c = ssfVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rsf.run():void");
    }
}
