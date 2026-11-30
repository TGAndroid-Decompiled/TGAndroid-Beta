package defpackage;

import android.graphics.SurfaceTexture;
public final class qnc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final rnc c;

    public qnc(rnc rncVar, boolean z) {
        this.c = rncVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qnc.run():void");
    }
}
