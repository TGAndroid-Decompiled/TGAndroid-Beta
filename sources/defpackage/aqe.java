package defpackage;

import android.graphics.SurfaceTexture;
public final class aqe implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final bqe c;

    public aqe(bqe bqeVar, boolean z) {
        this.c = bqeVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aqe.run():void");
    }
}
