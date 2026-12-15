package defpackage;

import android.graphics.SurfaceTexture;
public final class buc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final cuc c;

    public buc(cuc cucVar, boolean z) {
        this.c = cucVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.buc.run():void");
    }
}
