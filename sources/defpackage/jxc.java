package defpackage;

import android.graphics.SurfaceTexture;
public final class jxc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final kxc c;

    public jxc(kxc kxcVar, boolean z) {
        this.c = kxcVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jxc.run():void");
    }
}
