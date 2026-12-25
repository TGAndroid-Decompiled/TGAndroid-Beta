package defpackage;

import android.opengl.GLES20;
public class lf0 {
    public int a;
    public int b;
    public int c;

    public lf0(String str, String str2) {
        int n = d5a.n(35633, str);
        this.b = n;
        int n2 = d5a.n(35632, str2);
        this.c = n2;
        int m = d5a.m(n, n2);
        this.a = m;
        int glGetUniformLocation = GLES20.glGetUniformLocation(m, "sTexture");
        GLES20.glUseProgram(m);
        GLES20.glUniform1i(glGetUniformLocation, 0);
    }

    public static lf0 a(int i, byte[] bArr) {
        ?? obj = new Object();
        obj.a = bArr;
        obj.b = Math.min(i, bArr.length);
        if (obj.b() == -1590787827) {
            obj.c();
            obj.b();
            int b = obj.b();
            if (!obj.d && b > 0) {
                int b2 = obj.b();
                obj.c();
                int b3 = obj.b();
                obj.b();
                if (!obj.d && b2 >= 0) {
                    long j = obj.c + b2;
                    if (j <= i) {
                        int i2 = (int) j;
                        return new lf0(b3, i2, i - i2);
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final void b() {
        GLES20.glDeleteProgram(this.a);
        GLES20.glDeleteShader(this.b);
        GLES20.glDeleteShader(this.c);
    }

    public lf0(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public lf0() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
    }
}
