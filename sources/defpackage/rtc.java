package defpackage;

import android.graphics.SurfaceTexture;
public final class rtc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final stc c;

    public rtc(stc stcVar, boolean z) {
        this.c = stcVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rtc.run():void");
    }
}
