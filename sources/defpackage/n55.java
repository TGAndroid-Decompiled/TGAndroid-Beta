package defpackage;

import android.opengl.GLES20;
public final class n55 {
    public static final n55 e = new n55(-1, -1, -1, -1);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public n55(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final void a() {
        int i = this.a;
        if (i != -1) {
            GLES20.glDeleteTextures(1, new int[]{i}, 0);
            agg.d();
        }
        int i2 = this.b;
        if (i2 != -1) {
            GLES20.glDeleteFramebuffers(1, new int[]{i2}, 0);
            agg.d();
        }
    }
}
