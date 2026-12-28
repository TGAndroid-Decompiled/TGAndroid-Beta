package defpackage;

import android.graphics.SurfaceTexture;
public final class pgf implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final qgf c;

    public pgf(qgf qgfVar, boolean z) {
        this.c = qgfVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pgf.run():void");
    }
}
