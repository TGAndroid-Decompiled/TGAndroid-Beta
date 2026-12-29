package defpackage;

import android.opengl.GLES20;
import android.util.Size;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
public final class hy9 {
    public static wn2 K;
    public static wn2 L;
    public static final String M = l(1.75f, 4);
    public static final String N = l(4.0f, 9);
    public long D;
    public boolean E;
    public boolean F;
    public qe0 H;
    public int I;
    public final short a;
    public final int b;
    public final short c;
    public final int d;
    public final int e;
    public Size f;
    public int g;
    public final boolean h;
    public final boolean i;
    public final dy9 j;
    public final qe0 k;
    public final fy9 l;
    public final ey9 m;
    public final gy9 n;
    public final dy9 o;
    public final dy9 p;
    public final qe0 q;
    public final FloatBuffer r;
    public final FloatBuffer s;
    public FloatBuffer t;
    public FloatBuffer u;
    public int v;
    public final int[] x;
    public int y;
    public final int[] w = new int[10];
    public boolean z = false;
    public boolean A = true;
    public boolean B = false;
    public boolean C = true;
    public float G = -1.0f;
    public final ByteBuffer J = ByteBuffer.allocateDirect(4096);

    public hy9(int r41, int r42, android.util.Size r43, int r44, boolean r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hy9.<init>(int, int, android.util.Size, int, boolean):void");
    }

    public static void A(float[] fArr, int i, float f, float f2) {
        fArr[i] = f;
        fArr[i + 1] = f2;
        fArr[i + 2] = 0.0f;
    }

    public static boolean B(float[] fArr) {
        if (Math.abs(fArr[1]) > Math.abs(fArr[0])) {
            return true;
        }
        return false;
    }

    public static void c(int i) {
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i);
    }

    public static FloatBuffer i(float[] fArr) {
        FloatBuffer m = h50.m(ByteBuffer.allocateDirect(fArr.length << 2));
        m.put(fArr).position(0);
        return m;
    }

    public static FloatBuffer j(Size size, int i, boolean z, int i2) {
        int width;
        int height;
        int min = Math.min(i, Math.min(size.getWidth(), size.getHeight()));
        if (z) {
            width = size.getHeight();
            height = size.getWidth();
        } else {
            width = size.getWidth();
            height = size.getHeight();
        }
        float f = min;
        float f2 = f / (width * 2.0f);
        float f3 = f / (height * 2.0f);
        float[] fArr = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        float[] fArr2 = new float[8];
        for (int i3 = 0; i3 < 4; i3++) {
            int i4 = i3 << 1;
            float f4 = fArr[i4];
            int i5 = i4 + 1;
            float f5 = fArr[i5];
            if (i2 != 90) {
                if (i2 != 180) {
                    if (i2 == 270) {
                        f5 = -f5;
                    }
                } else {
                    f4 = -f4;
                    f5 = -f5;
                }
                fArr2[i4] = (f4 * f2) + 0.5f;
                fArr2[i5] = (f5 * f3) + 0.5f;
            } else {
                f4 = -f4;
            }
            float f6 = f5;
            f5 = f4;
            f4 = f6;
            fArr2[i4] = (f4 * f2) + 0.5f;
            fArr2[i5] = (f5 * f3) + 0.5f;
        }
        return i(fArr2);
    }

    public static String l(float f, int i) {
        double d;
        float f2;
        float A;
        int i2 = -i;
        double d2 = 0.0d;
        while (true) {
            d = 2.0d;
            if (i2 > i) {
                break;
            }
            double d3 = f;
            d2 += Math.exp((-(i2 * i2)) / ((2.0d * d3) * d3));
            i2++;
        }
        StringBuilder sb = new StringBuilder(4096);
        sb.append("precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform vec2 texOffset;\nvoid main() {\n    vec3 color = texture2D(sTexture, vTextureCoord).rgb * ");
        sb.append(Float.toString((float) (1.0d / d2)));
        sb.append(";\n");
        int i3 = 1;
        while (i3 <= i) {
            double d4 = f;
            double d5 = d4 * d * d4;
            float exp = (float) (Math.exp((-(i3 * i3)) / d5) / d2);
            int i4 = i3 + 1;
            if (i4 <= i) {
                f2 = (float) (Math.exp((-(i4 * i4)) / d5) / d2);
            } else {
                f2 = 0.0f;
            }
            float f3 = exp + f2;
            if (f2 == 0.0f) {
                A = i3;
            } else {
                A = h50.A(i4, f2, i3 * exp, f3);
            }
            sb.append("    color += (texture2D(sTexture, vTextureCoord + texOffset * ");
            sb.append(Float.toString(A));
            sb.append(").rgb + texture2D(sTexture, vTextureCoord - texOffset * ");
            sb.append(Float.toString(A));
            sb.append(").rgb) * ");
            sb.append(Float.toString(f3));
            sb.append(";\n");
            i3 += 2;
            d = 2.0d;
        }
        sb.append("    gl_FragColor = vec4(color, 1.0);\n}\n");
        return sb.toString();
    }

    public static int m(int i, int i2) {
        int glCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(glCreateProgram, i);
        GLES20.glAttachShader(glCreateProgram, i2);
        GLES20.glBindAttribLocation(glCreateProgram, 0, "aPosition");
        GLES20.glBindAttribLocation(glCreateProgram, 1, "aTextureCoord");
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateProgram;
        }
        String glGetProgramInfoLog = GLES20.glGetProgramInfoLog(glCreateProgram);
        GLES20.glDeleteProgram(glCreateProgram);
        rfe.b(h50.i("Unable to link program: ", glGetProgramInfoLog));
        return 0;
    }

    public static int n(int i, String str) {
        int glCreateShader = GLES20.glCreateShader(i);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        String glGetShaderInfoLog = GLES20.glGetShaderInfoLog(glCreateShader);
        GLES20.glDeleteShader(glCreateShader);
        rfe.b(h50.i("Unable to compile shader: ", glGetShaderInfoLog));
        return 0;
    }

    public static void y(float f, float f2, float f3, float f4, int i, float[] fArr) {
        fArr[i] = f;
        fArr[i + 1] = f4;
        fArr[i + 2] = f3;
        fArr[i + 3] = f4;
        fArr[i + 4] = f;
        fArr[i + 5] = f2;
        fArr[i + 6] = f;
        fArr[i + 7] = f2;
        fArr[i + 8] = f3;
        fArr[i + 9] = f4;
        fArr[i + 10] = f3;
        fArr[i + 11] = f2;
    }

    public static void z(float[] fArr, int i, float f, float f2, float f3) {
        A(fArr, i, f, -1.0f);
        A(fArr, i + 3, f2, -1.0f);
        A(fArr, i + 6, f, f3);
        A(fArr, i + 9, f, f3);
        A(fArr, i + 12, f2, -1.0f);
        A(fArr, i + 15, f2, f3);
    }

    public final void C() {
        this.t = j(this.f, this.g, false, this.v);
        this.u = j(this.f, this.g, true, this.v);
    }

    public final void D(Size size, int i) {
        this.f = size;
        this.g = i;
        C();
        this.E = false;
        this.D = 0L;
    }

    public final void a(int i, int i2) {
        GLES20.glBindFramebuffer(36160, this.w[i]);
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, this.x[i2], 0);
        int glCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
        if (glCheckFramebufferStatus == 36053) {
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
            GLES20.glClear(16384);
            return;
        }
        wa5.p(Integer.toHexString(glCheckFramebufferStatus), "Incomplete framebuffer: 0x");
    }

    public final void b(dy9 dy9Var, float[] fArr) {
        FloatBuffer floatBuffer;
        GLES20.glUseProgram(dy9Var.a);
        this.r.position(0);
        GLES20.glVertexAttribPointer(0, 3, 5126, false, 12, (Buffer) this.r);
        if (B(fArr)) {
            floatBuffer = this.u;
        } else {
            floatBuffer = this.t;
        }
        FloatBuffer floatBuffer2 = floatBuffer;
        floatBuffer2.position(0);
        GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) floatBuffer2);
        GLES20.glUniformMatrix4fv(dy9Var.d, 1, false, fArr, 0);
    }

    public final void d(qe0 qe0Var, int i, int i2) {
        GLES20.glUseProgram(qe0Var.a);
        this.r.position(i2);
        GLES20.glVertexAttribPointer(0, 3, 5126, false, 12, (Buffer) this.r);
        this.s.position(i);
        GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) this.s);
    }

    public final void e(int i, int i2) {
        GLES20.glActiveTexture(i + 33984);
        GLES20.glBindTexture(3553, this.x[i2]);
    }

    public final void f(float[] fArr, int i, boolean z) {
        GLES20.glDisable(3042);
        if (z) {
            int i2 = this.b;
            s(i, fArr, 4, i2, i2);
            return;
        }
        int[] iArr = this.x;
        GLES20.glBindTexture(3553, iArr[5]);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int i3 = this.b;
        s(i, fArr, 2, i3, i3);
        GLES20.glBindFramebuffer(36160, this.w[3]);
        short s = this.c;
        GLES20.glViewport(0, 0, s, s);
        d(this.k, 0, 0);
        e(0, 4);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glBindTexture(3553, iArr[5]);
        GLES20.glGenerateMipmap(3553);
        GLES20.glTexParameteri(3553, 10241, 9987);
    }

    public final void g(float[] fArr, int i, boolean z) {
        int i2;
        GLES20.glDisable(3042);
        int[] iArr = this.x;
        if (!z) {
            GLES20.glBindTexture(3553, iArr[5]);
            GLES20.glTexParameteri(3553, 10241, 9729);
            i2 = 2;
        } else {
            i2 = 4;
        }
        int i3 = this.b;
        s(i, fArr, i2, i3, i3);
        if (z) {
            boolean z2 = this.A;
            this.C = z2;
            if (this.h) {
                v(i, fArr, z2 ? 1 : 0, 0.0f);
                boolean z3 = this.C;
                q(0.020833334f, 0.0f, z3 ? 1 : 0, 6);
                q(0.0f, 0.020833334f, 8, z3 ? 1 : 0);
            }
            this.G = -1.0f;
            this.F = true;
            return;
        }
        GLES20.glBindFramebuffer(36160, this.w[3]);
        short s = this.c;
        GLES20.glViewport(0, 0, s, s);
        d(this.k, 0, 0);
        e(0, 4);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glBindTexture(3553, iArr[5]);
        GLES20.glGenerateMipmap(3553);
        GLES20.glTexParameteri(3553, 10241, 9987);
        int i4 = this.e;
        float f = 1.0f / i4;
        u(5, f, 9, i4, 0.0f, i4);
        int i5 = this.e;
        u(11, 0.0f, 8, i5, f, i5);
        this.B = this.z;
        this.C = this.A;
        this.F = false;
        this.G = -1.0f;
    }

    public final void h(int i) {
        GLES20.glBindTexture(3553, this.x[i]);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
    }

    public final void k(int i, int i2, int i3) {
        h(i);
        GLES20.glTexImage2D(3553, 0, 6408, i2, i3, 0, 6408, 5121, null);
    }

    public final int o(int i, float[] fArr) {
        GLES20.glDisable(3042);
        s(i, fArr, 7, 32, 32);
        ByteBuffer byteBuffer = this.J;
        byteBuffer.rewind();
        GLES20.glReadPixels(0, 0, 32, 32, 6408, 5121, this.J);
        int i2 = 0;
        for (int i3 = 0; i3 < 4096; i3 += 4) {
            i2 = Math.max(i2, Math.max(byteBuffer.get(i3) & 255, Math.max(byteBuffer.get(i3 + 1) & 255, byteBuffer.get(i3 + 2) & 255)));
        }
        this.G = -1.0f;
        return i2;
    }

    public final void p(int i, float[] fArr, long j, int i2, int i3) {
        int i4;
        float f;
        GLES20.glDisable(3042);
        if (this.h) {
            boolean z = this.A;
            if (this.E) {
                long j2 = this.D;
                if (j2 != 0) {
                    long j3 = j - j2;
                    if (j3 > 0 && j3 <= 100000000) {
                        f = (float) Math.exp((-j3) / 2.8E8d);
                        i4 = i;
                        v(i4, fArr, z ? 1 : 0, f);
                        boolean z2 = this.A;
                        q(0.020833334f, 0.0f, z2 ? 1 : 0, 6);
                        q(0.0f, 0.020833334f, 8, z2 ? 1 : 0);
                        boolean z3 = this.z;
                        boolean z4 = this.A;
                        this.z = z4;
                        this.A = z3;
                        this.E = true;
                        this.D = j;
                        GLES20.glBindFramebuffer(36160, 0);
                        GLES20.glViewport(0, 0, i2, i3);
                        b(this.m, fArr);
                        c(i4);
                        e(1, z4 ? 1 : 0);
                        e(2, 2);
                        GLES20.glDrawArrays(5, 0, 4);
                    }
                }
            }
            i4 = i;
            f = 0.0f;
            v(i4, fArr, z ? 1 : 0, f);
            boolean z22 = this.A;
            q(0.020833334f, 0.0f, z22 ? 1 : 0, 6);
            q(0.0f, 0.020833334f, 8, z22 ? 1 : 0);
            boolean z32 = this.z;
            boolean z42 = this.A;
            this.z = z42;
            this.A = z32;
            this.E = true;
            this.D = j;
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glViewport(0, 0, i2, i3);
            b(this.m, fArr);
            c(i4);
            e(1, z42 ? 1 : 0);
            e(2, 2);
            GLES20.glDrawArrays(5, 0, 4);
        } else {
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glViewport(0, 0, i2, i3);
            b(this.j, fArr);
            c(i);
            GLES20.glDrawArrays(5, 0, 4);
        }
        x();
    }

    public final void q(float f, float f2, int i, int i2) {
        GLES20.glBindFramebuffer(36160, this.w[i2]);
        GLES20.glViewport(0, 0, 48, 48);
        dy9 dy9Var = this.o;
        d(dy9Var, 0, 0);
        e(0, i);
        GLES20.glUniform2f(dy9Var.d, f, f2);
        GLES20.glDrawArrays(5, 0, 4);
    }

    public final void r(float f) {
        if (Math.abs(this.G - f) < 0.2f) {
            return;
        }
        float f2 = f / (this.a * 9);
        int i = this.d;
        u(6, f2, 7, i, 0.0f, i);
        int i2 = this.d;
        u(9, 0.0f, 5, i2, f2, i2);
        this.G = f;
    }

    public final void s(int i, float[] fArr, int i2, int i3, int i4) {
        GLES20.glBindFramebuffer(36160, this.w[i2]);
        GLES20.glViewport(0, 0, i3, i4);
        b(this.j, fArr);
        c(i);
        GLES20.glDrawArrays(5, 0, 4);
    }

    public final void t(float f, float f2, float f3, int i, int i2) {
        float f4;
        float max;
        if (this.F) {
            r(Math.min(f, 9.0f));
        }
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, i, i2);
        GLES20.glDisable(3042);
        gy9 gy9Var = this.n;
        d(gy9Var, 0, 0);
        e(0, 4);
        e(1, 5);
        e(2, 6);
        e(3, 7);
        if (this.h) {
            e(4, this.B ? 1 : 0);
            e(5, this.C ? 1 : 0);
            e(6, 2);
        }
        short s = this.a;
        float max2 = (Math.max(0.0f, f) * 0.625f) / s;
        GLES20.glUniform2f(gy9Var.d, max2, max2);
        int i3 = gy9Var.e;
        short s2 = this.c;
        float min = Math.min(8.0f, (float) (Math.log(((Math.max(1.0f, f) * 0.625f) * s2) / f4) / 0.6931471805599453d)) + 1.25f;
        if (this.i) {
            max = Math.max(0.0f, min);
        } else {
            max = Math.max(0.0f, min - ((float) (Math.log(s2 / s) / 0.6931471805599453d)));
        }
        GLES20.glUniform1f(i3, max);
        GLES20.glUniform1f(gy9Var.f, Math.max(0.0f, Math.min(1.0f, f / 2.0f)));
        GLES20.glUniform1f(gy9Var.g, f2);
        GLES20.glUniform1f(gy9Var.h, f3);
        GLES20.glDrawArrays(5, 0, 4);
        x();
    }

    public final void u(int i, float f, int i2, int i3, float f2, int i4) {
        GLES20.glBindFramebuffer(36160, this.w[i2]);
        GLES20.glViewport(0, 0, i3, i4);
        dy9 dy9Var = this.p;
        d(dy9Var, 0, 0);
        e(0, i);
        GLES20.glUniform2f(dy9Var.d, f, f2);
        GLES20.glDrawArrays(5, 0, 4);
    }

    public final void v(int i, float[] fArr, int i2, float f) {
        float width;
        int height;
        GLES20.glBindFramebuffer(36160, this.w[i2]);
        GLES20.glViewport(0, 0, 48, 48);
        fy9 fy9Var = this.l;
        b(fy9Var, fArr);
        c(i);
        e(1, this.z ? 1 : 0);
        boolean B = B(fArr);
        int min = Math.min(this.g, Math.min(this.f.getWidth(), this.f.getHeight()));
        Size size = this.f;
        if (B) {
            width = size.getHeight();
            height = this.f.getWidth();
        } else {
            width = size.getWidth();
            height = this.f.getHeight();
        }
        float f2 = min;
        float f3 = ((f2 / width) / 48.0f) * 0.45f;
        float f4 = ((f2 / height) / 48.0f) * 0.45f;
        GLES20.glUniform2f(fy9Var.e, fArr[0] * f3, fArr[1] * f3);
        GLES20.glUniform2f(fy9Var.f, fArr[4] * f4, fArr[5] * f4);
        GLES20.glUniform1f(fy9Var.g, f);
        GLES20.glDrawArrays(5, 0, 4);
    }

    public final void w(tz9 tz9Var, float f, float f2, float f3, int i, int i2, int i3, boolean z) {
        int i4;
        float pow;
        boolean z2;
        float f4;
        float f5;
        int i5;
        float f6;
        float f7;
        float f8;
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, i2, i3);
        if (z) {
            GLES20.glClearColor(0.06f, 0.06f, 0.06f, 1.0f);
        } else {
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        }
        GLES20.glEnable(3089);
        GLES20.glScissor(0, 0, i2, i3);
        GLES20.glClear(16384);
        GLES20.glDisable(3089);
        int[] iArr = this.x;
        int i6 = iArr[5];
        int i7 = iArr[10];
        int i8 = iArr[6];
        tz9Var.getClass();
        float min = Math.min(Math.max(f, 0.0f), 1.0f);
        if (min < 0.5f) {
            i4 = i6;
            pow = mob.C(min, 4.0f, min, min);
        } else {
            i4 = i6;
            pow = 1.0f - (((float) Math.pow((min * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
        }
        double d = pow * 3.1415927f;
        float cos = (float) Math.cos(d);
        float sin = (float) Math.sin(d);
        if (cos >= 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        float min2 = Math.min(i2, i3);
        float cos2 = (float) Math.cos(d);
        float sin2 = (float) Math.sin(d);
        float f9 = 1.0f;
        int i9 = 0;
        while (i9 <= 64) {
            float f10 = sin2;
            f9 = Math.max(f9, (3.4f / (3.4f - (((i9 / 32.0f) - 1.0f) * f10))) * ((float) Math.hypot(f7 * f8, (float) Math.sqrt(Math.max(0.0f, 1.0f - (f7 * f7))))));
            i9++;
            min2 = min2;
            cos2 = cos2;
            sin2 = f10;
        }
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, i2, i3);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(1, 771);
        GLES20.glUseProgram(tz9Var.a);
        GLES20.glEnableVertexAttribArray(0);
        GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) tz9Var.l);
        GLES20.glUniform1f(tz9Var.b, cos);
        GLES20.glUniform1f(tz9Var.c, sin);
        float f11 = (1.0f / f9) * min2;
        GLES20.glUniform2f(tz9Var.d, f11 / i2, f11 / i3);
        int i10 = tz9Var.h;
        if (z2) {
            f4 = 1.0f;
        } else {
            f4 = -1.0f;
        }
        GLES20.glUniform1f(i10, f4);
        GLES20.glUniform1f(tz9Var.i, (Math.abs(cos) * 0.22f) + 0.78f);
        int i11 = tz9Var.g;
        if (z2) {
            f5 = f2;
        } else {
            f5 = f3;
        }
        GLES20.glUniform1f(i11, f5);
        GLES20.glActiveTexture(33984);
        if (z2) {
            i5 = i4;
        } else {
            i5 = i7;
        }
        GLES20.glBindTexture(3553, i5);
        GLES20.glUniform1i(tz9Var.e, 0);
        GLES20.glActiveTexture(33986);
        if (!z2) {
            i7 = i8;
        }
        GLES20.glBindTexture(3553, i7);
        GLES20.glUniform1i(tz9Var.f, 2);
        int i12 = tz9Var.j;
        if (i != 0) {
            f6 = 1.0f;
        } else {
            f6 = 0.0f;
        }
        GLES20.glUniform1f(i12, f6);
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, i);
        GLES20.glUniform1i(tz9Var.k, 1);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glActiveTexture(33984);
        GLES20.glDisable(3042);
        if (z) {
            x();
        }
    }

    public final void x() {
        qe0 qe0Var;
        if (this.h && (qe0Var = this.q) != null) {
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(770, 771);
            int i = this.y;
            this.y = i + 1;
            d(qe0Var, ((i % 27) * 24) + 8, 12);
            e(0, 3);
            GLES20.glDrawArrays(4, 0, 12);
            GLES20.glDisable(3042);
        }
    }
}
