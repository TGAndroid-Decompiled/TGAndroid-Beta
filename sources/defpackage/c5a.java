package defpackage;

import android.opengl.GLES20;
public final class c5a extends xi0 {
    public final d5a h;
    public final yg0 i;
    public final d7a j;
    public final m11[] k;
    public final float[] l;
    public final float[] m;
    public final float[] n;
    public int o;
    public int p;
    public int q;

    public c5a(d5a d5aVar) {
        super(1, false);
        this.j = new d7a();
        this.k = new m11[]{new m11((byte) 2), new m11((byte) 2)};
        this.l = new float[4];
        this.m = new float[4];
        this.n = new float[3];
        this.h = d5aVar;
        try {
            yg0 yg0Var = new yg0("attribute vec4 aPosition;\nuniform vec4 uWindow;\nvarying vec2 vLocal;\nvoid main() {\n  vLocal = aPosition.xy;\n  vec2 p = uWindow.xy + aPosition.xy * uWindow.z;\n  gl_Position = vec4(p.x * 2.0 - 1.0, 1.0 - p.y * 2.0, 0.0, 1.0);\n}\n", "#ifdef GL_FRAGMENT_PRECISION_HIGH\nprecision highp float;\n#else\nprecision mediump float;\n#endif\nuniform sampler2D uTexSampler;\nuniform sampler2D uRadii;\nuniform vec4 uSource;\nuniform float uAlpha;\nuniform float uEdge;\nuniform float uRim;\nuniform float uShadow;\nvarying vec2 vLocal;\nfloat shapeSample(float k) {\n  vec2 rg = texture2D(uRadii, vec2((k + 0.5) / 512.0, 0.5)).rg;\n  return (rg.r * 65280.0 + rg.g * 255.0) / 65535.0;\n}\nfloat shapeRadius(vec2 p) {\n  float u = fract(atan(p.y, p.x) / 6.28318531 + 1.0);\n  float x = u * 512.0 - 0.5;\n  float i = floor(x);\n  float f = x - i;\n  float r0 = shapeSample(i - 1.0), r1 = shapeSample(i), r2 = shapeSample(i + 1.0), r3 = shapeSample(i + 2.0);\n  return 0.5 * (2.0 * r1 + (r2 - r0) * f + (2.0 * r0 - 5.0 * r1 + 4.0 * r2 - r3) * f * f + (3.0 * r1 - r0 - 3.0 * r2 + r3) * f * f * f);\n}\nvoid main() {\n  vec2 p = vLocal * 2.0 - 1.0;\n  float d = length(p);\n  if (uShadow > 0.0) {\n    float s = 1.0 - smoothstep(0.55, 1.0, d);\n    gl_FragColor = vec4(0.0, 0.0, 0.0, s * s * uShadow);\n    return;\n  }\n  float q = d / max(shapeRadius(p), 1e-3);\n  float a = (1.0 - smoothstep(1.0 - uEdge, 1.0, q)) * uAlpha;\n  if (a <= 0.0) discard;\n  vec2 frame = uSource.xy + vLocal * uSource.zw;\n  vec3 color = texture2D(uTexSampler, vec2(frame.x, 1.0 - frame.y)).rgb;\n  float rim = smoothstep(1.0 - uEdge * 3.5, 1.0 - uEdge, q) * (1.0 - smoothstep(1.0 - uEdge, 1.0, q));\n  color = mix(color, vec3(1.0), rim * uRim);\n  gl_FragColor = vec4(color * a, a);\n}\n");
            this.i = yg0Var;
            yg0Var.f("aPosition", new float[]{0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f});
        } catch (q95 e) {
            throw new ake(e);
        }
    }

    @Override
    public final w5b a(int i, int i2) {
        this.o = i;
        this.p = i2;
        float f = this.h.a.f;
        int min = Math.min(i, i2);
        if (f < 1.0f) {
            min = Math.min(min, Math.max(16, ((int) Math.ceil((min * f) / 16.0f)) << 4));
        }
        this.q = Math.min(1280, min);
        int i3 = this.q;
        return new w5b(i3, i3);
    }

    @Override
    public final void h(int i, long j) {
        int i2;
        long j2 = j / 1000;
        long j3 = this.h.b;
        if (j3 > 0) {
            j2 %= j3;
        }
        this.h.a.e(Math.max(0L, j2), this.j);
        try {
            float f = 0.0f;
            if (this.h.c) {
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
                GLES20.glClear(16384);
            }
            GLES20.glUseProgram(this.i.a);
            ylf.d();
            this.i.j(i, 0, "uTexSampler");
            int i3 = 3042;
            GLES20.glEnable(3042);
            int i4 = 1;
            GLES20.glBlendFunc(1, 771);
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            while (true) {
                d7a d7aVar = this.j;
                if (i5 < d7aVar.e) {
                    int i8 = d7aVar.c[i5];
                    c7a c7aVar = d7aVar.b[i8];
                    float f2 = d7aVar.d[i5];
                    if (i8 == 0) {
                        i2 = i7;
                    } else {
                        i2 = i6;
                    }
                    int i9 = i3;
                    int i10 = i4;
                    if (i2 == 0 && c7aVar.i > f) {
                        float f3 = c7aVar.g / 2.0f;
                        float f4 = 1.1f * f3;
                        float[] fArr = this.l;
                        fArr[0] = c7aVar.e - f4;
                        fArr[i10] = ((f3 * 0.06f) + c7aVar.f) - f4;
                        fArr[2] = f4 * 2.0f;
                        this.i.h("uWindow", fArr);
                        this.i.g("uShadow", c7aVar.i * 0.24f * f2);
                        this.i.b();
                        GLES20.glDrawArrays(5, 0, 4);
                    }
                    if (i8 == 0) {
                        i7 = i10;
                    } else {
                        i6 = i10;
                    }
                    f = 0.0f;
                    this.i.g("uShadow", 0.0f);
                    this.i.j(this.k[i8].h(c7aVar.h), i10, "uRadii");
                    float[] fArr2 = this.l;
                    float f5 = c7aVar.e;
                    float f6 = c7aVar.g;
                    float f7 = f6 / 2.0f;
                    fArr2[0] = f5 - f7;
                    fArr2[1] = c7aVar.f - f7;
                    fArr2[2] = f6;
                    this.i.h("uWindow", fArr2);
                    float[] fArr3 = this.m;
                    float[] fArr4 = this.n;
                    c7aVar.a(this.o, this.p, fArr4);
                    float f8 = fArr4[0];
                    float f9 = this.o;
                    fArr3[0] = f8 / f9;
                    float f10 = fArr4[1];
                    float f11 = this.p;
                    fArr3[1] = f10 / f11;
                    fArr3[2] = fArr4[2] / f9;
                    fArr3[3] = fArr4[2] / f11;
                    this.i.h("uSource", this.m);
                    this.i.g("uAlpha", f2);
                    this.i.g("uEdge", Math.max(0.004f, 1.5f / Math.max(1.0f, (c7aVar.g * this.q) / 2.0f)));
                    this.i.g("uRim", c7aVar.i * 0.17f);
                    this.i.b();
                    GLES20.glDrawArrays(5, 0, 4);
                    i5++;
                    i3 = i9;
                    i4 = 1;
                } else {
                    GLES20.glDisable(i3);
                    ylf.d();
                    return;
                }
            }
        } catch (q95 e) {
            throw new ake(e, j);
        }
    }

    @Override
    public final void release() {
        m11[] m11VarArr;
        try {
            this.a.b();
            try {
                this.i.c();
                for (m11 m11Var : this.k) {
                    int i = m11Var.a;
                    if (i != 0) {
                        GLES20.glDeleteTextures(1, new int[]{i}, 0);
                        m11Var.a = 0;
                    }
                    m11Var.b = false;
                }
            } catch (q95 e) {
                throw new ake(e);
            }
        } catch (q95 e2) {
            throw new ake(e2);
        }
    }
}
