package defpackage;

import android.graphics.SurfaceTexture;
public final class nkf implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final okf c;

    public nkf(okf okfVar, boolean z) {
        this.c = okfVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nkf.run():void");
    }
}
