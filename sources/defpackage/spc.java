package defpackage;

import android.graphics.SurfaceTexture;
public final class spc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final tpc c;

    public spc(tpc tpcVar, boolean z) {
        this.c = tpcVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.spc.run():void");
    }
}
