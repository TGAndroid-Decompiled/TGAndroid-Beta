package defpackage;

import android.graphics.SurfaceTexture;
public final class smc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final tmc c;

    public smc(tmc tmcVar, boolean z) {
        this.c = tmcVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.smc.run():void");
    }
}
