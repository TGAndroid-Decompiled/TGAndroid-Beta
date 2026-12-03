package defpackage;

import android.graphics.SurfaceTexture;
public final class rpc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final spc c;

    public rpc(spc spcVar, boolean z) {
        this.c = spcVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rpc.run():void");
    }
}
