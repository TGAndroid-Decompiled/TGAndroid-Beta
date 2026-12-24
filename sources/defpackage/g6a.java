package defpackage;

import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
public final class g6a {
    public static final float[] s = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final FloatBuffer l = y50.m(ByteBuffer.allocateDirect(32));
    public final FloatBuffer m;
    public final float[] n;
    public final float[] o;
    public final FloatBuffer[] p;
    public final int[] q;
    public int r;

    public g6a() {
        FloatBuffer m = y50.m(ByteBuffer.allocateDirect(32));
        this.m = m;
        float[] fArr = new float[16];
        this.n = fArr;
        this.o = new float[8];
        this.p = new FloatBuffer[4];
        this.q = new int[4];
        int d = d("#extension GL_OES_EGL_image_external : require\n#ifdef GL_FRAGMENT_PRECISION_HIGH\nprecision highp float;\n#else\nprecision mediump float;\n#endif\nvarying vec2 vTextureCoord;\nvarying vec2 vLocal;\nuniform samplerExternalOES sTexture;\nuniform float uEdge;\nuniform float uAlpha;\nuniform float uMorph;\nuniform float uRim;\nuniform sampler2D uRadii;\nfloat shapeSample(sampler2D t, float k) {\n    vec2 rg = texture2D(t, vec2((k + 0.5) / 512.0, 0.5)).rg;\n    return (rg.r * 65280.0 + rg.g * 255.0) / 65535.0;\n}\nfloat shapeRadius(sampler2D t, vec2 p) {\n    float u = fract(atan(p.y, p.x) / 6.28318531 + 1.0);\n    float x = u * 512.0 - 0.5;\n    float i = floor(x);\n    float f = x - i;\n    float r0 = shapeSample(t, i - 1.0), r1 = shapeSample(t, i), r2 = shapeSample(t, i + 1.0), r3 = shapeSample(t, i + 2.0);\n    return 0.5 * (2.0 * r1 + (r2 - r0) * f + (2.0 * r0 - 5.0 * r1 + 4.0 * r2 - r3) * f * f + (3.0 * r1 - r0 - 3.0 * r2 + r3) * f * f * f);\n}\nvoid main() {\n    vec3 c = texture2D(sTexture, vTextureCoord).rgb;\n    float a = 1.0;\n    if (uEdge > 0.0) {\n        float r = uMorph > 0.0 ? mix(1.0, shapeRadius(uRadii, vec2(vLocal.x, -vLocal.y)), uMorph) : 1.0;\n        float d = length(vLocal) / r;\n        a = 1.0 - smoothstep(1.0 - uEdge, 1.0, d);\n        float rim = smoothstep(1.0 - uEdge * 3.5, 1.0 - uEdge, d) * (1.0 - smoothstep(1.0 - uEdge, 1.0, d));\n        c = mix(c, vec3(1.0), rim * 0.17 * uRim);\n    }\n    a *= uAlpha;\n    gl_FragColor = vec4(c * a, a);\n}\n");
        this.a = d;
        this.c = GLES20.glGetUniformLocation(d, "uTextureMatrix");
        this.d = GLES20.glGetUniformLocation(d, "uEdge");
        this.e = GLES20.glGetUniformLocation(d, "uAlpha");
        this.f = GLES20.glGetUniformLocation(d, "sTexture");
        this.g = GLES20.glGetUniformLocation(d, "uMorph");
        this.i = GLES20.glGetUniformLocation(d, "uRim");
        this.h = GLES20.glGetUniformLocation(d, "uRadii");
        int d2 = d("precision mediump float;\nvarying vec2 vTextureCoord;\nvarying vec2 vLocal;\nuniform float uAlpha;\nvoid main() {\n    float d = length(vLocal);\n    float f = 1.0 - smoothstep(0.55, 1.0, d);\n    float a = f * f * uAlpha;\n    gl_FragColor = vec4(0.0, 0.0, 0.0, a);\n}\n");
        this.b = d2;
        this.j = GLES20.glGetUniformLocation(d2, "uAlpha");
        this.k = GLES20.glGetUniformLocation(d2, "uTextureMatrix");
        Matrix.setIdentityM(fArr, 0);
        m.put(s).position(0);
    }

    public static int d(String str) {
        int n = e6a.n(35633, "uniform mat4 uTextureMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nattribute vec2 aLocal;\nvarying vec2 vTextureCoord;\nvarying vec2 vLocal;\nvoid main() {\n    gl_Position = aPosition;\n    vTextureCoord = (uTextureMatrix * vec4(aTextureCoord.xy, 0.0, 1.0)).xy;\n    vLocal = aLocal;\n}\n");
        int n2 = e6a.n(35632, str);
        int glCreateProgram = GLES20.glCreateProgram();
        GLES20.glAttachShader(glCreateProgram, n);
        GLES20.glAttachShader(glCreateProgram, n2);
        GLES20.glBindAttribLocation(glCreateProgram, 0, "aPosition");
        GLES20.glBindAttribLocation(glCreateProgram, 1, "aTextureCoord");
        GLES20.glBindAttribLocation(glCreateProgram, 2, "aLocal");
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateProgram;
        }
        String glGetProgramInfoLog = GLES20.glGetProgramInfoLog(glCreateProgram);
        GLES20.glDeleteProgram(glCreateProgram);
        w5c.h(y50.i("Unable to link PiP program: ", glGetProgramInfoLog));
        return 0;
    }

    public final void a(FloatBuffer floatBuffer) {
        GLES20.glEnableVertexAttribArray(0);
        GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) this.l);
        floatBuffer.position(0);
        GLES20.glEnableVertexAttribArray(1);
        GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) floatBuffer);
        GLES20.glEnableVertexAttribArray(2);
        GLES20.glVertexAttribPointer(2, 2, 5126, false, 8, (Buffer) this.m);
    }

    public final FloatBuffer b(int i, int i2, Size size, boolean z) {
        int height = ((((size.getHeight() + (size.getWidth() * 31)) * 31) + i) * 31) + (i2 << 1) + (z ? 1 : 0);
        int i3 = 0;
        while (true) {
            FloatBuffer[] floatBufferArr = this.p;
            int length = floatBufferArr.length;
            int[] iArr = this.q;
            if (i3 < length) {
                FloatBuffer floatBuffer = floatBufferArr[i3];
                if (floatBuffer != null && iArr[i3] == height) {
                    return floatBuffer;
                }
                i3++;
            } else {
                int i4 = this.r;
                this.r = (i4 + 1) % floatBufferArr.length;
                FloatBuffer j = e6a.j(i, i2, size, z);
                floatBufferArr[i4] = j;
                iArr[i4] = height;
                return j;
            }
        }
    }

    public final void c(int i, float[] fArr, Size size, int i2, int i3, float f, float f2, float f3, float f4, boolean z, int i4, int i5, int i6, float f5) {
        float f6;
        float f7;
        float max;
        float f8;
        float f9;
        if (f4 <= 0.001f || f3 <= 0.001f) {
            return;
        }
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glViewport(0, 0, i4, i5);
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(1, 771);
        boolean z2 = f3 >= 1.0f;
        float f10 = (f * 2.0f) - 1.0f;
        float f11 = 1.0f - (f2 * 2.0f);
        float f12 = 2.0f * f3;
        if (!z || z2) {
            f6 = 1.0f;
        } else {
            GLES20.glUseProgram(this.b);
            e(f10, f11 - (0.06f * f12), f12 * 1.1f);
            a(b(i2, i3, size, false));
            GLES20.glUniformMatrix4fv(this.k, 1, false, this.n, 0);
            f6 = 1.0f;
            GLES20.glUniform1f(this.j, (1.0f - Math.max(0.0f, Math.min(1.0f, f5))) * 0.24f * f4);
            GLES20.glDrawArrays(5, 0, 4);
        }
        GLES20.glUseProgram(this.a);
        if (z2) {
            e(0.0f, 0.0f, f6);
        } else {
            e(f10, f11, f12);
        }
        a(b(i2, i3, size, e6a.B(fArr)));
        GLES20.glUniformMatrix4fv(this.c, 1, false, fArr, 0);
        if (z2) {
            f7 = 1.0f;
            max = 0.0f;
        } else {
            f7 = 1.0f;
            max = Math.max(0.004f, 1.5f / Math.max(1.0f, i4 * f3));
        }
        GLES20.glUniform1f(this.d, max);
        GLES20.glUniform1f(this.e, f4);
        if (i6 != 0) {
            f8 = 0.0f;
            f9 = Math.max(0.0f, Math.min(f7, f5));
        } else {
            f8 = 0.0f;
            f9 = 0.0f;
        }
        GLES20.glUniform1f(this.g, f9);
        GLES20.glUniform1f(this.i, f7 - Math.max(f8, Math.min(f7, f5)));
        GLES20.glActiveTexture(33985);
        GLES20.glBindTexture(3553, i6);
        GLES20.glUniform1i(this.h, 1);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(36197, i);
        GLES20.glUniform1i(this.f, 0);
        GLES20.glDrawArrays(5, 0, 4);
        GLES20.glDisable(3042);
        GLES20.glDisableVertexAttribArray(2);
    }

    public final void e(float f, float f2, float f3) {
        float f4 = f - f3;
        float[] fArr = this.o;
        fArr[0] = f4;
        float f5 = f2 - f3;
        fArr[1] = f5;
        float f6 = f + f3;
        fArr[2] = f6;
        fArr[3] = f5;
        fArr[4] = f4;
        float f7 = f2 + f3;
        fArr[5] = f7;
        fArr[6] = f6;
        fArr[7] = f7;
        FloatBuffer floatBuffer = this.l;
        floatBuffer.position(0);
        floatBuffer.put(fArr).position(0);
    }
}
