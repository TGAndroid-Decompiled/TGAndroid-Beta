package defpackage;

import android.opengl.EGL14;
import android.opengl.EGLSurface;
import android.view.Surface;
public final class g2d {
    public final h2d a;
    public final Surface b;
    public volatile boolean d;
    public volatile f2d e;
    public int f;
    public int g;
    public boolean i;
    public boolean j;
    public volatile boolean c = true;
    public EGLSurface h = EGL14.EGL_NO_SURFACE;
    public int k = -1;
    public float l = -1.0f;

    public g2d(h2d h2dVar, Surface surface, int i) {
        this.a = h2dVar;
        this.b = surface;
        this.g = i;
        this.f = i;
    }
}
