package defpackage;

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;
public final class ozc {
    public final pzc a;
    public final Surface b;
    public volatile boolean d;
    public volatile nzc e;
    public int f;
    public int g;
    public boolean i;
    public boolean j;
    public volatile boolean c = true;
    public EGLSurface h = EGL14.EGL_NO_SURFACE;
    public int k = -1;
    public float l = -1.0f;

    public ozc(pzc pzcVar, Surface surface, int i) {
        this.a = pzcVar;
        this.b = surface;
        this.g = i;
        this.f = i;
    }
}
