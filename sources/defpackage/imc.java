package defpackage;

import android.graphics.SurfaceTexture;
public final class imc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final jmc c;

    public imc(jmc jmcVar, boolean z) {
        this.c = jmcVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.imc.run():void");
    }
}
