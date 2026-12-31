package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import java.util.HashMap;
import java.util.Random;
public final class r39 {
    public static final float S;
    public static final float T;
    public static Bitmap U;
    public long A;
    public float B;
    public float C;
    public long E;
    public boolean F;
    public boolean G;
    public Bitmap H;
    public Bitmap J;
    public float[] L;
    public float[] M;
    public float[] N;
    public float[] O;
    public int[] P;
    public int[] Q;
    public short[] R;
    public int l;
    public q39 m;
    public q39 n;
    public long p;
    public boolean[] s;
    public PorterDuffColorFilter z;
    public final float[] a = new float[2400];
    public final float[] b = new float[2400];
    public final float[] c = new float[2400];
    public final float[] d = new float[2400];
    public final float[] e = new float[2400];
    public final float[] f = new float[2400];
    public final float[] g = new float[2400];
    public final float[] h = new float[2400];
    public final float[] i = new float[2400];
    public final float[] j = new float[2400];
    public final byte[] k = new byte[2400];
    public float o = 1.0f;
    public int q = 0;
    public final RectF r = new RectF();
    public final Paint t = new Paint(3);
    public final Paint u = new Paint(1);
    public final Rect v = new Rect();
    public final RectF w = new RectF();
    public final Random x = new Random();
    public int y = -16777216;
    public float D = -1.0f;
    public final Paint I = new Paint(3);
    public final Paint K = new Paint(3);

    static {
        float f;
        float f2;
        int i = 0;
        int i2 = 0;
        while (true) {
            f = 0.5f;
            if (i2 > 1000) {
                break;
            }
            float f3 = i2 / 1000.0f;
            if (p(f3 * 0.467f) >= 0.5f) {
                f = f3;
                break;
            }
            i2++;
        }
        while (true) {
            f2 = 0.8f;
            if (i > 1000) {
                break;
            }
            float f4 = i / 1000.0f;
            if (p(f4 * 0.467f) >= 0.8f) {
                f2 = f4;
                break;
            }
            i++;
        }
        S = f;
        T = f2;
    }

    public static synchronized Bitmap b() {
        Bitmap bitmap;
        synchronized (r39.class) {
            if (U == null) {
                U = Bitmap.createBitmap(384, 48, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(U);
                Paint paint = new Paint(1);
                paint.setColor(-1);
                RectF rectF = new RectF();
                for (int i = 0; i < 8; i++) {
                    int i2 = i * 48;
                    rectF.set(i2 + 1.5f, 1.5f, (i2 + 48) - 1.5f, 46.5f);
                    float f = (1.0f - ((i * 0.7f) / 7.0f)) * 22.5f;
                    canvas.drawRoundRect(rectF, f, f, paint);
                }
            }
            bitmap = U;
        }
        return bitmap;
    }

    public static q39 c(String str, int i, x54 x54Var, float f, ColorDrawable colorDrawable) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(q44.a, x54Var);
            hashMap.put(q44.c, 0);
            cre creVar = new cre((byte) 0);
            if (colorDrawable != null) {
                creVar.g = colorDrawable;
            }
            q39 q39Var = new q39();
            Bitmap a = creVar.a(str, i, i, hashMap, null, f, 0, -1);
            q39Var.b = a.getWidth();
            int i2 = ((b01) t44.b(str, x54Var, hashMap).f).b;
            q39Var.e = i2;
            q39Var.f = (q39Var.b - 32.0f) / i2;
            int i3 = i2 * i2;
            q39Var.g = new boolean[i3];
            q39Var.h = new float[i3];
            Random random = new Random(str.hashCode());
            for (int i4 = 0; i4 < q39Var.e; i4++) {
                for (int i5 = 0; i5 < q39Var.e; i5++) {
                    float f2 = i5 + 0.5f;
                    float f3 = q39Var.f;
                    int i6 = (int) ((f2 * f3) + 16.0f);
                    int w = (int) loa.w(i4, 0.5f, f3, 16.0f);
                    boolean z = false;
                    for (int i7 = -1; i7 <= 1 && !z; i7++) {
                        if (Color.alpha(a.getPixel(Math.max(0, Math.min(q39Var.b - 1, ((int) (i7 * q39Var.f * 0.3f)) + i6)), w)) > 40) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    boolean[] zArr = q39Var.g;
                    int i8 = (q39Var.e * i4) + i5;
                    zArr[i8] = z;
                    q39Var.h[i8] = random.nextFloat();
                }
            }
            Bitmap b = b();
            int i9 = q39Var.b;
            q39Var.d = i9 + 2;
            q39Var.a = Bitmap.createBitmap(Math.max(i9, b.getWidth()), q39Var.d + b.getHeight(), Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(q39Var.a);
            canvas.drawBitmap(a, 0.0f, 0.0f, (Paint) null);
            canvas.drawBitmap(b, 0.0f, q39Var.d, (Paint) null);
            a.recycle();
            q39Var.a.prepareToDraw();
            Rect rect = q39Var.c;
            int i10 = q39Var.b;
            rect.set(0, 0, i10, i10);
            int i11 = creVar.e;
            q39Var.k = i11;
            int round = Math.round(i11 / q39Var.f) + 2;
            int i12 = (q39Var.e - round) / 2;
            q39Var.i = i12;
            q39Var.j = i12 + round;
            return q39Var;
        } catch (Exception unused) {
            return null;
        }
    }

    public static int d(float f) {
        return Math.max(0, Math.min(255, Math.round(f * 255.0f)));
    }

    public static float h(q39 q39Var, float f) {
        float f2 = 1.0f - f;
        float f3 = f2 * f2;
        return loa.w(q39Var.e, 6.0f, 1.0f - (((f2 * 0.45f) + 0.55f) * f3), -1.5f);
    }

    public static boolean i(q39 q39Var, int i, int i2) {
        if (i >= 7 || i2 >= 7) {
            int i3 = q39Var.e;
            if (i < i3 - 7 || i2 >= 7) {
                if (i < 7 && i2 >= i3 - 7) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public static float j(float f) {
        if (f <= 0.0031308f) {
            return f * 12.92f;
        }
        return (((float) Math.pow(f, 0.4166666567325592d)) * 1.055f) - 0.055f;
    }

    public static int k(float f, int i, int i2) {
        if (f <= 0.0f) {
            return i;
        }
        if (f >= 1.0f) {
            return i2;
        }
        float q = q(Color.red(i) / 255.0f);
        float q2 = q(Color.green(i) / 255.0f);
        float q3 = q(Color.blue(i) / 255.0f);
        float q4 = q(Color.red(i2) / 255.0f);
        float q5 = q(Color.green(i2) / 255.0f);
        float q6 = q(Color.blue(i2) / 255.0f);
        float f2 = q3 * 0.051445995f;
        float cbrt = (float) Math.cbrt(f2 + (q2 * 0.53633255f) + (q * 0.41222146f));
        float f3 = q3 * 0.10739696f;
        float cbrt2 = (float) Math.cbrt(f3 + (q2 * 0.6806995f) + (q * 0.2119035f));
        float f4 = q3 * 0.6299787f;
        float cbrt3 = (float) Math.cbrt(f4 + (q2 * 0.28171885f) + (q * 0.08830246f));
        float f5 = 0.051445995f * q6;
        float f6 = 0.6806995f * q5;
        float f7 = 0.10739696f * q6;
        float f8 = q6 * 0.6299787f;
        float A = of4.A((float) Math.cbrt(f5 + (0.53633255f * q5) + (0.41222146f * q4)), cbrt, f, cbrt);
        float A2 = of4.A((float) Math.cbrt(f7 + f6 + (0.2119035f * q4)), cbrt2, f, cbrt2);
        float A3 = of4.A((float) Math.cbrt(f8 + (q5 * 0.28171885f) + (q4 * 0.08830246f)), cbrt3, f, cbrt3);
        float f9 = A * A * A;
        float f10 = A2 * A2 * A2;
        float f11 = A3 * A3 * A3;
        float f12 = (0.23096994f * f11) + ((4.0767417f * f9) - (3.3077116f * f10));
        float f13 = ((2.6097574f * f10) + ((-1.268438f) * f9)) - (0.34131938f * f11);
        float f14 = (f11 * 1.7076147f) + ((f9 * (-0.0041960864f)) - (f10 * 0.7034186f));
        return Color.argb((int) (((Color.alpha(i2) - Color.alpha(i)) * f) + Color.alpha(i)), d(j(f12)), d(j(f13)), d(j(f14)));
    }

    public static float l(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f < 0.6f) {
            float f2 = 1.0f - (f / 0.6f);
            return (1.0f - ((f2 * f2) * f2)) * 1.08f;
        }
        float f3 = (f - 0.6f) / 0.4f;
        return 1.08f - ((3.0f - (f3 * 2.0f)) * ((0.08f * f3) * f3));
    }

    public static void m(q39 q39Var) {
        int i;
        float f;
        float f2;
        float f3;
        float f4;
        int i2;
        int i3;
        if (q39Var.m == null) {
            int i4 = 0;
            int i5 = 0;
            while (true) {
                if (i4 >= q39Var.e) {
                    break;
                }
                for (int i6 = 0; i6 < q39Var.e; i6++) {
                    int i7 = q39Var.i;
                    if (i6 < i7 || i6 >= (i3 = q39Var.j) || i4 < i7 || i4 >= i3) {
                        i5++;
                    }
                }
                i4++;
            }
            q39Var.l = i5;
            q39Var.m = new float[i5];
            q39Var.n = new float[i5];
            q39Var.o = new float[i5];
            q39Var.p = new boolean[i5];
            q39Var.q = new int[i5 << 2];
            float f5 = 1.4142f * ((i - 1) / 2.0f);
            int i8 = 0;
            for (int i9 = 0; i9 < q39Var.e; i9++) {
                int i10 = 0;
                while (true) {
                    int i11 = q39Var.e;
                    if (i10 < i11) {
                        int i12 = q39Var.i;
                        if (i10 < i12 || i10 >= (i2 = q39Var.j) || i9 < i12 || i9 >= i2) {
                            int i13 = (i11 * i9) + i10;
                            float f6 = q39Var.h[i13] * 3.17f;
                            float floor = f6 - ((float) Math.floor(f6));
                            boolean i14 = i(q39Var, i10, i9);
                            float[] fArr = q39Var.m;
                            float f7 = q39Var.f;
                            fArr[i8] = ((i10 + 0.5f) * f7) + 16.0f;
                            q39Var.n[i8] = loa.w(i9, 0.5f, f7, 16.0f);
                            float[] fArr2 = q39Var.o;
                            float hypot = (((float) Math.hypot(f2 - f, f3 - f)) / f5) * 0.5f;
                            if (i14) {
                                f4 = hypot * 0.85f;
                            } else {
                                f4 = hypot + (floor * 0.06f);
                            }
                            fArr2[i8] = f4;
                            q39Var.p[i8] = q39Var.g[i13];
                            int[] iArr = q39Var.q;
                            int i15 = i8 << 2;
                            iArr[i15] = i10;
                            iArr[i15 + 1] = i9;
                            i8++;
                        }
                        i10++;
                    }
                }
            }
        }
    }

    public static void n(float[] fArr, float[] fArr2, int[] iArr, int i, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, int i2) {
        int i3 = i << 3;
        fArr[i3] = f;
        int i4 = i3 + 1;
        fArr[i4] = f2;
        int i5 = i3 + 2;
        fArr[i5] = f3;
        int i6 = i3 + 3;
        fArr[i6] = f2;
        int i7 = i3 + 4;
        fArr[i7] = f3;
        int i8 = i3 + 5;
        fArr[i8] = f4;
        int i9 = i3 + 6;
        fArr[i9] = f;
        int i10 = i3 + 7;
        fArr[i10] = f4;
        fArr2[i3] = f5;
        fArr2[i4] = f6;
        fArr2[i5] = f7;
        fArr2[i6] = f6;
        fArr2[i7] = f7;
        fArr2[i8] = f8;
        fArr2[i9] = f5;
        fArr2[i10] = f8;
        int i11 = i << 2;
        iArr[i11] = i2;
        iArr[i11 + 1] = i2;
        iArr[i11 + 2] = i2;
        iArr[i11 + 3] = i2;
    }

    public static float p(float f) {
        double d = f;
        double d2 = 4.417382225408931d * d;
        return (float) Math.min(1.0d, (1.0d - (((Math.sin(d2) * 2.0647416048350564d) + Math.cos(d2)) * Math.exp((-9.120752865260691d) * d))) * 1.02d);
    }

    public static float q(float f) {
        if (f <= 0.04045f) {
            return f / 12.92f;
        }
        return (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public final void a(q39 q39Var) {
        this.m = q39Var;
        this.n = null;
        this.q = 2;
        this.o = 0.0f;
        this.p = 0L;
        this.E = 0L;
        this.F = false;
    }

    public final void e(android.graphics.Canvas r90, float r91, float r92, float r93) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r39.e(android.graphics.Canvas, float, float, float):void");
    }

    public final void f(Canvas canvas, q39 q39Var, float f, float f2, float f3, float f4) {
        float f5;
        float f6;
        Paint paint;
        float f7;
        float l;
        int i;
        float f8;
        float f9;
        float f10;
        boolean z;
        float f11;
        float z2;
        int i2;
        float f12;
        int i3;
        int i4;
        r39 r39Var = this;
        float f13 = f4;
        int i5 = r39Var.q;
        Paint paint2 = r39Var.t;
        RectF rectF = r39Var.w;
        float f14 = 16.0f;
        float f15 = 1.0f;
        int i6 = 1;
        if (i5 == 2) {
            m(q39Var);
            int i7 = q39Var.e;
            r39Var.g((i7 * i7) + (q39Var.l << 1));
            Bitmap bitmap = r39Var.J;
            Bitmap bitmap2 = q39Var.a;
            Paint paint3 = r39Var.K;
            if (bitmap != bitmap2) {
                Bitmap bitmap3 = q39Var.a;
                f8 = 0.05f;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint3.setShader(new BitmapShader(bitmap3, tileMode, tileMode));
                r39Var.J = q39Var.a;
            } else {
                f8 = 0.05f;
            }
            float f16 = f3 / q39Var.b;
            float min = Math.min(1.0f, Math.max(0.0f, f13) / 0.1f);
            float f17 = q39Var.f * 0.5f;
            boolean z3 = true;
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            while (i8 < q39Var.l) {
                float f18 = (f13 - q39Var.o[i8]) / 0.434f;
                if (f18 < 0.0f) {
                    f18 = 0.0f;
                } else if (f18 > f15) {
                    f18 = f15;
                }
                float f19 = f15;
                if (f18 < 0.5f) {
                    f9 = loa.C(f18, 4.0f, f18, f18);
                } else {
                    float f20 = (f18 * (-2.0f)) + 2.0f;
                    f9 = f19 - (((f20 * f20) * f20) * 0.5f);
                }
                float f21 = (q39Var.m[i8] * f16) + f;
                float f22 = (q39Var.n[i8] * f16) + f2;
                if (q39Var.p[i8]) {
                    if (f9 > 0.75f) {
                        f12 = 4.0f * (f9 - 0.75f);
                    } else {
                        f12 = 0.0f;
                    }
                    f10 = f16;
                    if (f12 < f19) {
                        float A = loa.A(f9, 0.8f, 0.2f, f17 * f10);
                        int min2 = Math.min(7, (int) ((f9 * 7.0f) + 0.5f));
                        float f23 = (f19 - f12) * min;
                        if (f23 > 0.004f) {
                            n(r39Var.L, r39Var.M, r39Var.P, i9, f21 - A, f22 - A, f21 + A, f22 + A, min2 * 48, q39Var.d, i3 + 48, i4 + 48, (((int) (f23 * 255.0f)) << 24) | r39Var.o());
                            i9++;
                        }
                        z3 = false;
                    }
                    if (f12 > 0.0f) {
                        int i11 = i8 << 2;
                        int[] iArr = q39Var.q;
                        float f24 = q39Var.f;
                        float f25 = (iArr[i11] * f24) + 16.0f;
                        float f26 = (iArr[i11 + 1] * f24) + 16.0f;
                        float f27 = f25 + f24;
                        float f28 = f26 + f24;
                        n(r39Var.N, r39Var.O, r39Var.Q, i10, (f25 * f10) + f, (f26 * f10) + f2, (f27 * f10) + f, (f28 * f10) + f2, f25, f26, f27, f28, (((int) (min * 255.0f)) << 24) | r39Var.o());
                        i10++;
                    }
                } else {
                    f10 = f16;
                    if (f9 < f19) {
                        z = false;
                    } else {
                        z = z3;
                    }
                    float f29 = (f19 - f9) * 0.2f;
                    boolean z4 = z;
                    if (f9 < 0.7f) {
                        f11 = f29;
                        z2 = f19;
                    } else {
                        f11 = f29;
                        z2 = of4.z(f9, 0.7f, 0.3f, f19);
                    }
                    float f30 = 0.9f * min * z2;
                    if (f11 > 0.01f && f30 > 0.004f) {
                        float f31 = f17 * f10 * f11;
                        n(r39Var.L, r39Var.M, r39Var.P, i9, f21 - f31, f22 - f31, f21 + f31, f22 + f31, 0.0f, q39Var.d, 48.0f, i2 + 48, (((int) (f30 * 255.0f)) << 24) | r39Var.o());
                        z3 = z4;
                        i9++;
                    } else {
                        z3 = z4;
                    }
                }
                i8++;
                f13 = f4;
                f16 = f10;
                f15 = 1.0f;
            }
            float f32 = f16;
            float max = 1.0f - Math.max(0.0f, Math.min(1.0f, (f4 - f8) / 0.45f));
            float f33 = vp1.f(max, max, max, 1.0f);
            if (f33 > 0.0f) {
                int i12 = q39Var.i;
                while (i12 < q39Var.j) {
                    int i13 = i10;
                    for (int i14 = q39Var.i; i14 < q39Var.j; i14++) {
                        if (q39Var.g[(q39Var.e * i12) + i14]) {
                            float f34 = q39Var.f;
                            float f35 = (i14 * f34) + 16.0f;
                            float f36 = (i12 * f34) + 16.0f;
                            float f37 = f35 + f34;
                            float f38 = f36 + f34;
                            n(r39Var.N, r39Var.O, r39Var.Q, i13, (f35 * f32) + f, (f36 * f32) + f2, (f37 * f32) + f, (f38 * f32) + f2, f35, f36, f37, f38, (((int) ((min * 255.0f) * f33)) << 24) | r39Var.o());
                            i13++;
                        }
                    }
                    i12++;
                    i10 = i13;
                }
            }
            if (z3 && min >= 1.0f) {
                rectF.set(f, f2, f + f3, f2 + f3);
                canvas.drawBitmap(q39Var.a, q39Var.c, rectF, paint2);
                return;
            }
            if (i9 > 0) {
                int i15 = i10 << 3;
                int i16 = i9 << 3;
                System.arraycopy(r39Var.L, 0, r39Var.N, i15, i16);
                System.arraycopy(r39Var.M, 0, r39Var.O, i15, i16);
                System.arraycopy(r39Var.P, 0, r39Var.Q, i10 << 2, i9 << 2);
            }
            int i17 = i10 + i9;
            if (i17 > 0) {
                canvas.drawVertices(Canvas.VertexMode.TRIANGLES, i17 << 3, r39Var.N, 0, r39Var.O, 0, r39Var.Q, 0, r39Var.R, 0, i17 * 6, paint3);
                return;
            }
            return;
        }
        int i18 = 0;
        float f39 = 2.0f;
        float f40 = 0.05f;
        float f41 = f3 / q39Var.b;
        float f42 = (q39Var.e - 1) / 2.0f;
        float f43 = 1.4142f * f42;
        int i19 = 0;
        while (i19 < q39Var.e) {
            int i20 = i18;
            while (true) {
                int i21 = q39Var.e;
                if (i20 < i21) {
                    int i22 = (i21 * i19) + i20;
                    if (q39Var.g[i22] && !i(q39Var, i20, i19)) {
                        float f44 = i20;
                        Paint paint4 = paint2;
                        float f45 = i19;
                        f5 = f42;
                        float B = (f4 - ((q39Var.h[i22] * 0.06f) + c50.B((float) Math.hypot(f44 - f42, f45 - f42), f43, 0.52f, f40))) / 0.367f;
                        if (B > 0.0f) {
                            if (B >= 1.0f) {
                                f7 = 1.0f;
                            } else {
                                float f46 = 1.0f - B;
                                f7 = vp1.f(f46, f46, f46, 1.0f);
                            }
                            if (r39Var.q == 2) {
                                l = (0.6f * f7) + 0.4f;
                            } else {
                                l = l(B);
                            }
                            if (r39Var.q != 2) {
                                f7 = Math.min(1.0f, B * 6.0f);
                            }
                            int i23 = q39Var.i;
                            if (i20 < i23 || i20 >= (i = q39Var.j) || i19 < i23 || i19 >= i) {
                                float f47 = q39Var.f;
                                int i24 = (int) ((f44 * f47) + 16.0f);
                                int i25 = (int) ((f45 * f47) + 16.0f);
                                float f48 = l;
                                int ceil = (int) Math.ceil(((i20 + 1) * f47) + 16.0f);
                                f6 = f43;
                                int ceil2 = (int) Math.ceil(((i19 + 1) * q39Var.f) + 16.0f);
                                Rect rect = r39Var.v;
                                rect.set(i24, i25, ceil, ceil2);
                                float f49 = f39;
                                float B2 = c50.B(i24 + ceil, f49, f41, f);
                                float B3 = c50.B(i25 + ceil2, f49, f41, f2);
                                float f50 = ((ceil - i24) / f49) * f41 * f48;
                                float f51 = ((ceil2 - i25) / f49) * f41 * f48;
                                rectF.set(B2 - f50, B3 - f51, B2 + f50, B3 + f51);
                                paint = paint4;
                                paint.setAlpha((int) (f7 * 255.0f));
                                canvas.drawBitmap(q39Var.a, rect, rectF, paint);
                                paint.setAlpha(255);
                            }
                        }
                        f6 = f43;
                        paint = paint4;
                    } else {
                        f5 = f42;
                        f6 = f43;
                        paint = paint2;
                    }
                    i20++;
                    r39Var = this;
                    paint2 = paint;
                    f43 = f6;
                    f42 = f5;
                    f39 = 2.0f;
                    f40 = 0.05f;
                }
            }
            i19++;
            r39Var = this;
            i18 = 0;
            f39 = 2.0f;
            f40 = 0.05f;
        }
        Paint paint5 = paint2;
        float f52 = f3 / q39Var.b;
        int i26 = 0;
        while (i26 < 3) {
            int i27 = i26 == i6 ? q39Var.e - 7 : 0;
            int i28 = i26 == 2 ? q39Var.e - 7 : 0;
            float f53 = f4 / 0.32f;
            if (f53 > 0.0f) {
                float f54 = q39Var.f;
                float f55 = f14;
                float g = vp1.g(i27, f54, f55, f52, f);
                float g2 = vp1.g(i28, f54, f55, f52, f2);
                float g3 = vp1.g(i27 + 7, f54, f55, f52, f);
                float g4 = vp1.g(i28 + 7, f54, f55, f52, f2);
                float l2 = l(f53);
                canvas.save();
                canvas.scale(l2, l2, (g + g3) / 2.0f, (g2 + g4) / 2.0f);
                canvas.clipRect(g - 1.0f, g2 - 1.0f, g3 + 1.0f, g4 + 1.0f);
                rectF.set(f, f2, f + f3, f2 + f3);
                paint5.setAlpha(255);
                canvas.drawBitmap(q39Var.a, q39Var.c, rectF, paint5);
                canvas.restore();
            }
            i26++;
            f14 = 16.0f;
            i6 = 1;
        }
        paint5.setAlpha(255);
    }

    public final void g(int i) {
        float[] fArr = this.L;
        if (fArr == null || fArr.length < (i << 3)) {
            int i2 = i << 3;
            this.L = new float[i2];
            this.M = new float[i2];
            int i3 = i << 2;
            this.P = new int[i3];
            this.N = new float[i2];
            this.O = new float[i2];
            this.Q = new int[i3];
            this.R = new short[i * 6];
            for (int i4 = 0; i4 < i; i4++) {
                int i5 = i4 << 2;
                short[] sArr = this.R;
                int i6 = i4 * 6;
                short s = (short) i5;
                sArr[i6] = s;
                sArr[i6 + 1] = (short) (i5 + 1);
                short s2 = (short) (i5 + 2);
                sArr[i6 + 2] = s2;
                sArr[i6 + 3] = s;
                sArr[i6 + 4] = s2;
                sArr[i6 + 5] = (short) (i5 + 3);
            }
        }
    }

    public final int o() {
        return this.y & 16777215;
    }
}
