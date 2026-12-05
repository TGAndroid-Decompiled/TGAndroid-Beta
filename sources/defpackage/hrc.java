package defpackage;

import android.graphics.SurfaceTexture;
public final class hrc implements Runnable {
    public SurfaceTexture a;
    public final boolean b;
    public final irc c;

    public hrc(irc ircVar, boolean z) {
        this.c = ircVar;
        this.b = z;
    }

    public final synchronized void a(SurfaceTexture surfaceTexture) {
        this.a = surfaceTexture;
    }

    @Override
    public final synchronized void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hrc.run():void");
    }
}
