package defpackage;

import android.graphics.SurfaceTexture;
public final class duc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final euc c;

    public duc(euc eucVar, boolean z) {
        this.c = eucVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.duc.run():void");
    }
}
