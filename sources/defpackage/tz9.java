package defpackage;

import android.opengl.GLES20;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
public final class tz9 {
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
    public final FloatBuffer l;

    public tz9() {
        int n = hy9.n(35633, "attribute vec2 aSheet;\nuniform float uCos;\nuniform float uSin;\nuniform vec2 uScale;\nvarying vec2 vSheet;\nvoid main() {\n    float z = aSheet.x * uSin;\n    float w = (3.4 - z) / 3.4;\n    gl_Position = vec4(aSheet.x * uCos * uScale.x, aSheet.y * uScale.y, 0.0, w);\n    vSheet = aSheet;\n}\n");
        int n2 = hy9.n(35632, "#extension GL_OES_standard_derivatives : enable\n#ifdef GL_FRAGMENT_PRECISION_HIGH\nprecision highp float;\n#else\nprecision mediump float;\n#endif\nvarying vec2 vSheet;\nuniform sampler2D uFace;\nuniform sampler2D uFaceOver;\nuniform float uOver;\nuniform float uMirror;\nuniform float uShade;\nuniform float uShaped;\nuniform sampler2D uRadii;\nfloat shapeSample(sampler2D t, float k) {\n    vec2 rg = texture2D(t, vec2((k + 0.5) / 512.0, 0.5)).rg;\n    return (rg.r * 65280.0 + rg.g * 255.0) / 65535.0;\n}\nfloat shapeRadius(sampler2D t, vec2 p) {\n    float u = fract(atan(p.y, p.x) / 6.28318531 + 1.0);\n    float x = u * 512.0 - 0.5;\n    float i = floor(x);\n    float f = x - i;\n    float r0 = shapeSample(t, i - 1.0), r1 = shapeSample(t, i), r2 = shapeSample(t, i + 1.0), r3 = shapeSample(t, i + 2.0);\n    return 0.5 * (2.0 * r1 + (r2 - r0) * f + (2.0 * r0 - 5.0 * r1 + 4.0 * r2 - r3) * f * f + (3.0 * r1 - r0 - 3.0 * r2 + r3) * f * f * f);\n}\nvoid main() {\n    vec2 p = vec2(vSheet.x, -vSheet.y);\n    float r = uShaped > 0.5 ? shapeRadius(uRadii, p) : 1.0;\n    float m = length(p) - r;\n    float aa = max(fwidth(m), 1e-4);\n    float a = 1.0 - smoothstep(-aa, aa, m);\n    if (a <= 0.0) discard;\n    vec2 uv = vec2(0.5 + 0.5 * vSheet.x * uMirror, 0.5 + 0.5 * vSheet.y);\n    vec3 c = texture2D(uFace, uv).rgb;\n    if (uOver > 0.0) c = mix(c, texture2D(uFaceOver, uv).rgb, uOver);\n    c *= uShade;\n    gl_FragColor = vec4(c * a, a);\n}\n");
        int glCreateProgram = GLES20.glCreateProgram();
        this.a = glCreateProgram;
        GLES20.glAttachShader(glCreateProgram, n);
        GLES20.glAttachShader(glCreateProgram, n2);
        GLES20.glBindAttribLocation(glCreateProgram, 0, "aSheet");
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        if (iArr[0] != 0) {
            this.b = GLES20.glGetUniformLocation(glCreateProgram, "uCos");
            this.c = GLES20.glGetUniformLocation(glCreateProgram, "uSin");
            this.d = GLES20.glGetUniformLocation(glCreateProgram, "uScale");
            this.e = GLES20.glGetUniformLocation(glCreateProgram, "uFace");
            this.f = GLES20.glGetUniformLocation(glCreateProgram, "uFaceOver");
            this.g = GLES20.glGetUniformLocation(glCreateProgram, "uOver");
            this.h = GLES20.glGetUniformLocation(glCreateProgram, "uMirror");
            this.i = GLES20.glGetUniformLocation(glCreateProgram, "uShade");
            this.j = GLES20.glGetUniformLocation(glCreateProgram, "uShaped");
            this.k = GLES20.glGetUniformLocation(glCreateProgram, "uRadii");
            FloatBuffer m = h50.m(ByteBuffer.allocateDirect(32));
            this.l = m;
            m.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f}).position(0);
            return;
        }
        String glGetProgramInfoLog = GLES20.glGetProgramInfoLog(glCreateProgram);
        GLES20.glDeleteProgram(glCreateProgram);
        rfe.b(h50.i("Unable to link turn program: ", glGetProgramInfoLog));
        throw null;
    }
}
