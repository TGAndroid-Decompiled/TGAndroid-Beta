package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class vk7 extends Drawable {
    public static final WeakHashMap o0 = new WeakHashMap();
    public kv7 A;
    public boolean B;
    public boolean C;
    public final Runnable D;
    public float E;
    public boolean F;
    public final byte G;
    public final byte H;
    public Bitmap I;
    public List J;
    public int K;
    public ImageReceiver L;
    public View M;
    public boolean N;
    public d5a O;
    public boolean P;
    public boolean Q;
    public int R;
    public final Runnable S;
    public boolean T;
    public int U;
    public Paint V;
    public BitmapShader W;
    public final Matrix X;
    public final RectF Y;
    private Path Z;
    public final int[] a;
    public final l4g a0;
    public long b;
    public final la b0;
    public WeakReference c;
    public final pe c0;
    public boolean d;
    public final x4g[][] d0;
    public final t43 e;
    public fx6 e0;
    public float f;
    public ej4 f0;
    public int g;
    public final RectF g0;
    public Bitmap h;
    public final RectF h0;
    public Bitmap i;
    public long i0;
    public final Bitmap[] j;
    public final Matrix j0;
    public final Paint k;
    public final float[] k0;
    public Canvas l;
    public final RectF l0;
    public Canvas m;
    public final RectF m0;
    public int n;
    public final int[] n0;
    public int o;
    public int p;
    public int q;
    public BitmapShader r;
    public int s;
    public Bitmap t;
    public boolean u;
    public int v;
    public float w;
    public int x;
    public boolean y;
    public boolean z;

    public vk7(boolean z, int i, int i2, int i3, int i4) {
        this.a = new int[]{-12423849, -531317, -7888252, -133430};
        this.e = new t43(0.33d, 0.0d, 0.0d, 1.0d);
        this.f = 1.0f;
        this.j = new Bitmap[3];
        this.k = new Paint();
        this.o = 255;
        this.q = 255;
        this.s = 100;
        this.u = true;
        this.v = -16777216;
        this.w = 1.0f;
        this.x = 255;
        this.D = new tk7(this, (byte) 0);
        this.E = 1.0f;
        this.G = (byte) 60;
        this.H = (byte) 80;
        this.K = -1;
        this.R = -1;
        this.S = new tk7(this, (byte) 1);
        this.X = new Matrix();
        this.Y = new RectF();
        this.a0 = new l4g();
        this.b0 = new la();
        this.c0 = new pe((byte) 21);
        this.d0 = new x4g[4];
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.j0 = new Matrix();
        this.k0 = new float[9];
        this.l0 = new RectF();
        this.m0 = new RectF();
        this.n0 = new int[4];
        if (z) {
            this.G = (byte) 80;
            this.H = (byte) 80;
        }
        q(false, i, i2, i3, i4);
        h();
    }

    public static int g(int i, int i2, int i3, int i4) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 29) {
            z = true;
        } else {
            z = false;
        }
        if (j(i, i2, i3, i4)) {
            if (z) {
                return -1;
            }
            return Integer.MAX_VALUE;
        } else if (z) {
            return -16777216;
        } else {
            if (i2 == 0) {
                i2 = i;
            }
            int y0 = pm.y0(i, i2);
            if (i3 != 0) {
                y0 = pm.y0(i3, y0);
            }
            if (i4 != 0) {
                y0 = pm.y0(i4, y0);
            }
            return (pm.X0(y0, true) & 16777215) | 1677721600;
        }
    }

    public static boolean j(int i, int i2, int i3, int i4) {
        if (i2 == 0) {
            i2 = i;
        }
        int y0 = pm.y0(i, i2);
        if (i3 != 0) {
            y0 = pm.y0(y0, i3);
        }
        if (i4 != 0) {
            y0 = pm.y0(y0, i4);
        }
        if (pm.b(Color.red(y0), Color.green(y0), Color.blue(y0))[2] < 0.3f) {
            return true;
        }
        return false;
    }

    public final void A() {
        boolean z;
        float f;
        float f2;
        char c;
        float f3;
        float f4;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j = elapsedRealtime - this.b;
        if (j > 20) {
            j = 17;
        }
        this.b = elapsedRealtime;
        if (j > 1) {
            boolean z2 = this.F;
            if (z2 && this.f == 1.0f) {
                this.f = 0.0f;
            }
            float f5 = this.f;
            if (f5 < 1.0f) {
                boolean z3 = true;
                if (!this.y && !this.C) {
                    z = false;
                } else {
                    z = true;
                }
                if (z2) {
                    float f6 = ((((float) j) / 12000.0f) * this.E) + f5;
                    this.f = f6;
                    if (f6 >= 1.0f) {
                        this.f = 0.0f;
                        f6 = 0.0f;
                    }
                    int i = (int) (f6 / 0.125f);
                    this.g = i;
                    f2 = 1.0f - ((f6 - (i * 0.125f)) / 0.125f);
                } else {
                    boolean z4 = this.C;
                    t43 t43Var = this.e;
                    if (z4) {
                        float interpolation = t43Var.getInterpolation(f5);
                        if (interpolation <= 0.25f) {
                            c = 0;
                        } else if (interpolation <= 0.5f) {
                            c = 1;
                        } else if (interpolation <= 0.75f) {
                            c = 2;
                        } else {
                            c = 3;
                        }
                        kv7 kv7Var = this.A;
                        if (kv7Var != null) {
                            f4 = ((Float) kv7Var.k(this)).floatValue();
                            this.f = f4;
                        } else {
                            float f7 = this.f;
                            float f8 = (float) j;
                            if (this.B) {
                                f3 = 1000.0f;
                            } else {
                                f3 = 2000.0f;
                            }
                            f4 = (f8 / f3) + f7;
                            this.f = f4;
                        }
                        if (f4 > 1.0f) {
                            this.f = 1.0f;
                            f4 = 1.0f;
                        }
                        if (this.A == null && !this.d) {
                            f4 = t43Var.getInterpolation(f4);
                        }
                        if (this.d && (f4 == 0.0f || f4 == 1.0f)) {
                            this.d = false;
                        }
                        if ((c == 0 && f4 > 0.25f) || ((c == 1 && f4 > 0.5f) || (c == 2 && f4 > 0.75f))) {
                            boolean z5 = this.B;
                            int i2 = this.g;
                            if (z5) {
                                int i3 = i2 + 1;
                                this.g = i3;
                                if (i3 > 7) {
                                    this.g = 0;
                                }
                            } else {
                                int i4 = i2 - 1;
                                this.g = i4;
                                if (i4 < 0) {
                                    this.g = 7;
                                }
                            }
                        }
                        if (f4 > 0.25f) {
                            if (f4 <= 0.5f) {
                                f4 -= 0.25f;
                            } else if (f4 <= 0.75f) {
                                f4 -= 0.5f;
                            } else {
                                f4 -= 0.75f;
                            }
                        }
                        float f9 = f4 / 0.25f;
                        if (this.B) {
                            f2 = 1.0f - f9;
                            if (this.f >= 1.0f) {
                                int i5 = this.g + 1;
                                this.g = i5;
                                if (i5 > 7) {
                                    this.g = 0;
                                }
                                f2 = 1.0f;
                            }
                        } else {
                            f2 = f9;
                        }
                        z3 = z;
                    } else {
                        kv7 kv7Var2 = this.A;
                        if (kv7Var2 != null) {
                            f2 = ((Float) kv7Var2.k(this)).floatValue();
                            this.f = f2;
                        } else {
                            float f10 = (float) j;
                            if (this.z) {
                                f = 300.0f;
                            } else {
                                f = 500.0f;
                            }
                            f2 = (f10 / f) + f5;
                            this.f = f2;
                        }
                        if (f2 > 1.0f) {
                            this.f = 1.0f;
                            f2 = 1.0f;
                        }
                        if (this.A == null && !this.d) {
                            f2 = t43Var.getInterpolation(f2);
                        }
                        if (this.d && (f2 == 0.0f || f2 == 1.0f)) {
                            this.d = false;
                        }
                        if (this.B) {
                            f2 = 1.0f - f2;
                            if (this.f >= 1.0f) {
                                int i6 = this.g + 1;
                                this.g = i6;
                                if (i6 > 7) {
                                    this.g = 0;
                                }
                                f2 = 1.0f;
                            }
                        }
                        z3 = z;
                    }
                }
                if (z3) {
                    c(this.h, this.g, f2);
                } else {
                    this.n = this.p;
                    this.o = this.q;
                    int i7 = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
                    Canvas canvas = this.l;
                    Paint paint = this.k;
                    Bitmap[] bitmapArr = this.j;
                    if (i7 != 0) {
                        int i8 = (int) (f2 / 0.33333334f);
                        if (i8 == 0) {
                            canvas.drawBitmap(this.i, 0.0f, 0.0f, (Paint) null);
                        } else {
                            canvas.drawBitmap(bitmapArr[i8 - 1], 0.0f, 0.0f, (Paint) null);
                        }
                        paint.setAlpha((int) (((f2 - (i8 * 0.33333334f)) / 0.33333334f) * 255.0f));
                        this.l.drawBitmap(bitmapArr[i8], 0.0f, 0.0f, paint);
                    } else {
                        canvas.drawBitmap(bitmapArr[2], 0.0f, 0.0f, paint);
                    }
                }
                i();
            }
        }
    }

    public final void a() {
        this.Q = false;
        boolean l = l();
        if (l != this.P) {
            this.P = l;
            d5a d5aVar = this.O;
            if (d5aVar != null) {
                d5aVar.run();
            }
        }
    }

    public final void b(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vk7.b(android.graphics.Canvas):void");
    }

    public final void c(Bitmap bitmap, int i, float f) {
        int[] iArr = this.a;
        int i2 = 3;
        if (iArr[2] == 0 && iArr[3] == 0) {
            int i3 = iArr[1];
            if (i3 == 0) {
                i3 = iArr[0];
            }
            int i4 = iArr[0];
            int[] iArr2 = this.n0;
            iArr2[0] = i4;
            iArr2[1] = iArr[0];
            iArr2[2] = i3;
            iArr2[3] = i3;
            iArr = iArr2;
        }
        Utilities.generateGradient(bitmap, i, f, iArr);
        if (iArr[3] != 0) {
            i2 = 4;
        }
        int i5 = 255;
        int i6 = 0;
        for (int i7 = 0; i7 < i2; i7++) {
            int i8 = iArr[i7];
            i5 = Math.min(i5, Math.min(Color.red(i8), Math.min(Color.green(i8), Color.blue(i8))));
            i6 = Math.max(i6, Math.max(Color.red(i8), Math.max(Color.green(i8), Color.blue(i8))));
        }
        if (bitmap == this.h) {
            this.n = i5;
            this.o = i6;
        } else if (bitmap == this.i) {
            this.p = i5;
            this.q = i6;
        } else {
            for (Bitmap bitmap2 : this.j) {
                if (bitmap2 == bitmap) {
                    this.p = Math.min(this.p, i5);
                    this.q = Math.max(this.q, i6);
                    return;
                }
            }
        }
    }

    public final void d() {
        Bitmap bitmap;
        int i = -1;
        while (i < 3) {
            int i2 = i + 1;
            float f = i2 / 3.0f;
            if (i < 0) {
                bitmap = this.i;
            } else {
                bitmap = this.j[i];
            }
            c(bitmap, this.g, f);
            i = i2;
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        if (this.U <= 0) {
            if (this.T) {
                b(canvas);
                return;
            }
            canvas.save();
            canvas.clipRect(getBounds());
            b(canvas);
            canvas.restore();
            return;
        }
        Rect bounds = getBounds();
        RectF rectF = this.Y;
        rectF.set(bounds);
        if (this.t == null && this.s >= 0) {
            Paint paint = this.V;
            if (paint == null) {
                paint = new Paint(3);
                this.V = paint;
            }
            paint.setAlpha(this.x);
            if (k()) {
                this.V.setShader(null);
                this.V.setColor(this.c0.D(this.h));
                this.V.setAlpha(this.x);
            } else {
                if (this.W == null) {
                    Bitmap bitmap = this.h;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    this.W = new BitmapShader(bitmap, tileMode, tileMode);
                }
                float width = bounds.width();
                float height = bounds.height();
                float max = Math.max(width / this.h.getWidth(), height / this.h.getHeight());
                float width2 = ((width - (this.h.getWidth() * max)) / 2.0f) + bounds.left;
                float height2 = ((height - (this.h.getHeight() * max)) / 2.0f) + bounds.top;
                Matrix matrix = this.X;
                matrix.setScale(max, max);
                matrix.postTranslate(width2, height2);
                this.W.setLocalMatrix(matrix);
                this.V.setShader(this.W);
            }
            float f = this.U;
            canvas.drawRoundRect(rectF, f, f, this.V);
            A();
            return;
        }
        Path path = this.Z;
        if (path == null) {
            path = new Path();
            this.Z = path;
        }
        path.rewind();
        Path path2 = this.Z;
        float f2 = this.U;
        path2.addRoundRect(rectF, f2, f2, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.Z);
        if (this.T) {
            b(canvas);
        } else {
            canvas.save();
            canvas.clipRect(getBounds());
            b(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    public final void e(int i, int i2, float f, float f2, float f3, Matrix matrix) {
        Bitmap bitmap = this.t;
        RectF rectF = this.g0;
        if (bitmap != null) {
            if (this.s < 0) {
                rectF.set(0.0f, f, f2, f3);
                RectF rectF2 = this.h0;
                rectF2.set(0.0f, 0.0f, i, i2);
                matrix.setRectToRect(rectF2, rectF, Matrix.ScaleToFit.FILL);
            }
        } else {
            bitmap = this.h;
        }
        float f4 = f2 - 0.0f;
        float f5 = f3 - f;
        float max = Math.max(f4 / bitmap.getWidth(), f5 / bitmap.getHeight());
        float width = bitmap.getWidth() * max;
        float height = bitmap.getHeight() * max;
        float x = vp1.x(f4, width, 2.0f, 0.0f);
        float x2 = vp1.x(f5, height, 2.0f, f);
        rectF.set(x, x2, width + x, height + x2);
        RectF rectF22 = this.h0;
        rectF22.set(0.0f, 0.0f, i, i2);
        matrix.setRectToRect(rectF22, rectF, Matrix.ScaleToFit.FILL);
    }

    public final int f() {
        int[] iArr = this.a;
        if (j(iArr[0], iArr[1], iArr[2], iArr[3])) {
            return -1;
        }
        return -16777216;
    }

    @Override
    public final int getAlpha() {
        return this.x;
    }

    @Override
    public final int getIntrinsicHeight() {
        Bitmap bitmap = this.t;
        if (bitmap != null) {
            return bitmap.getHeight();
        }
        return super.getIntrinsicHeight();
    }

    @Override
    public final int getIntrinsicWidth() {
        Bitmap bitmap = this.t;
        if (bitmap != null) {
            return bitmap.getWidth();
        }
        return super.getIntrinsicWidth();
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    public final void h() {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        byte b = this.G;
        byte b2 = this.H;
        Bitmap createBitmap = Bitmap.createBitmap(b, b2, config);
        this.h = createBitmap;
        createBitmap.setHasAlpha(false);
        for (int i = 0; i < 3; i++) {
            Bitmap createBitmap2 = Bitmap.createBitmap(b, b2, Bitmap.Config.ARGB_8888);
            this.j[i] = createBitmap2;
            createBitmap2.setHasAlpha(false);
        }
        this.l = new Canvas(this.h);
        Bitmap createBitmap3 = Bitmap.createBitmap(b, b2, Bitmap.Config.ARGB_8888);
        this.i = createBitmap3;
        createBitmap3.setHasAlpha(false);
        this.m = new Canvas(this.i);
        c(this.h, this.g, this.e.getInterpolation(this.f));
    }

    public final void i() {
        mca[] mcaVarArr;
        nca[] ncaVarArr;
        if (this.h != null && Looper.myLooper() == Looper.getMainLooper()) {
            WeakHashMap weakHashMap = o0;
            if (!weakHashMap.isEmpty()) {
                for (mca mcaVar : (mca[]) weakHashMap.keySet().toArray(new mca[0])) {
                    if (mcaVar != null) {
                        Bitmap bitmap = this.h;
                        oca ocaVar = mcaVar.a;
                        for (nca ncaVar : ocaVar.a) {
                            if (ncaVar.n != null && ncaVar.g == bitmap && oca.d(ncaVar)) {
                                ocaVar.b(ncaVar);
                            }
                        }
                    }
                }
            }
        }
        invalidateSelf();
        WeakReference weakReference = this.c;
        if (weakReference != null && weakReference.get() != null) {
            ((View) this.c.get()).invalidate();
        }
        if (this.y) {
            ws7.e().k(ws7.s4, new Object[0]);
            A();
            Runnable runnable = this.D;
            pm.r(runnable);
            pm.i3(runnable, 16L);
        }
    }

    public final boolean k() {
        int[] iArr = this.a;
        int i = iArr[0];
        int i2 = iArr[2];
        if (i2 == 0 && iArr[3] == 0) {
            int i3 = iArr[1];
            if (i3 != 0 && i3 != i) {
                return false;
            }
            return true;
        }
        int i4 = iArr[3];
        if (i4 == 0) {
            if (iArr[1] != i || i2 != i) {
                return false;
            }
            return true;
        } else if (iArr[1] != i || i2 != i || i4 != i) {
            return false;
        } else {
            return true;
        }
    }

    public final boolean l() {
        if (this.R == 3 && this.f >= 1.0f && !this.F && this.w >= 1.0f) {
            return true;
        }
        return false;
    }

    public final void m() {
        this.N = true;
        ImageReceiver imageReceiver = this.L;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
    }

    public final void n() {
        this.N = false;
        ImageReceiver imageReceiver = this.L;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
    }

    public final x4g o(int i, int i2) {
        x4g[][] x4gVarArr = this.d0;
        x4g[] x4gVarArr2 = x4gVarArr[i];
        if (x4gVarArr2 == null) {
            x4gVarArr2 = new x4g[8];
            x4gVarArr[i] = x4gVarArr2;
        }
        x4g x4gVar = x4gVarArr2[i2];
        if (x4gVar == null) {
            if (i == 1 && Build.VERSION.SDK_INT >= 33) {
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 4) {
                                if (i2 != 5) {
                                    if (i2 != 6) {
                                        if (i2 != 7) {
                                            PorterDuffXfermode porterDuffXfermode = nd.a;
                                            x4gVar = new hd("uniform shader shaderPattern;\nlayout(color) uniform half4 color;\nhalf4 main(float2 p) {\n    return half4(color.rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
                                        } else {
                                            PorterDuffXfermode porterDuffXfermode2 = nd.a;
                                            x4gVar = new ld("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform half strength;\nhalf4 main(float2 p) {\n    half3 g = shaderGradient.eval(p).rgb;\n    half3 s = min(((16.0 * g - 12.0) * g + 4.0) * g, sqrt(g));\n    return half4(mix(g, s, strength * shaderPattern.eval(p).a), 1.0);\n}\n");
                                        }
                                    } else {
                                        PorterDuffXfermode porterDuffXfermode3 = nd.a;
                                        x4gVar = new ld("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform half strength;\nhalf4 main(float2 p) {\n    half3 g = shaderGradient.eval(p).rgb;\n    return half4(mix(g, sqrt(g), strength * shaderPattern.eval(p).a), 1.0);\n}\n");
                                    }
                                } else {
                                    PorterDuffXfermode porterDuffXfermode4 = nd.a;
                                    x4gVar = new ld("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform half strength;\nhalf4 main(float2 p) {\n    half3 g = shaderGradient.eval(p).rgb;\n    half3 s = ((16.0 * g - 12.0) * g + 4.0) * g;\n    return half4(mix(g, s, strength * shaderPattern.eval(p).a), 1.0);\n}\n");
                                }
                            } else {
                                PorterDuffXfermode porterDuffXfermode5 = nd.a;
                                x4gVar = new ld("uniform shader shaderPattern;\nuniform shader shaderGradient;\nuniform half strength;\nhalf4 main(float2 p) {\n    half3 g = shaderGradient.eval(p).rgb;\n    return half4(mix(g, g * g, strength * shaderPattern.eval(p).a), 1.0);\n}\n");
                            }
                        } else {
                            PorterDuffXfermode porterDuffXfermode6 = nd.a;
                            x4gVar = new hd("uniform shader shaderPattern;\nlayout(color) uniform half4 colorGradient;\nlayout(color) uniform half4 colorSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    return half4(mix(colorGradient.rgb, colorSoftLight.rgb, a), 1.0);\n}\n");
                        }
                    } else {
                        PorterDuffXfermode porterDuffXfermode7 = nd.a;
                        x4gVar = new id();
                    }
                } else {
                    PorterDuffXfermode porterDuffXfermode8 = nd.a;
                    x4gVar = new kd();
                }
            } else if (i == 3) {
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            x4gVar = new udf((byte) 1);
                        } else {
                            x4gVar = new udf((byte) 2);
                        }
                    } else {
                        x4gVar = new udf((byte) 0);
                    }
                } else {
                    x4gVar = new vdf();
                }
            } else if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        PorterDuffXfermode porterDuffXfermode9 = kr2.a;
                        x4gVar = new ir2((byte) 0);
                    } else {
                        PorterDuffXfermode porterDuffXfermode10 = kr2.a;
                        x4gVar = new ir2((byte) 1);
                    }
                } else {
                    PorterDuffXfermode porterDuffXfermode11 = kr2.a;
                    x4gVar = new hr2();
                }
            } else {
                PorterDuffXfermode porterDuffXfermode12 = kr2.a;
                x4gVar = new jr2();
            }
            x4gVarArr2[i2] = x4gVar;
        }
        return x4gVar;
    }

    public final void p(boolean z) {
        if (this.f < 1.0f) {
            return;
        }
        this.C = true;
        this.f = 0.0f;
        this.B = z;
        a();
        i();
    }

    public final void q(boolean z, int i, int i2, int i3, int i4) {
        int[] iArr = this.a;
        if (iArr[0] != i || iArr[1] != i2 || iArr[2] != i3 || iArr[3] != i4) {
            iArr[0] = i;
            iArr[1] = i2;
            iArr[2] = i3;
            iArr[3] = i4;
            Bitmap bitmap = this.h;
            if (bitmap != null) {
                c(bitmap, this.g, this.e.getInterpolation(this.f));
                if (z) {
                    i();
                }
            }
        }
    }

    public final void r(View view) {
        if (this.M == view) {
            return;
        }
        this.M = view;
        ImageReceiver imageReceiver = this.L;
        if (imageReceiver != null) {
            imageReceiver.n0(view);
        }
        i();
    }

    public final void s(d5a d5aVar) {
        this.O = d5aVar;
        this.P = l();
    }

    @Override
    public final void setAlpha(int i) {
        this.x = i;
    }

    public final void t(View view) {
        this.c = new WeakReference(view);
    }

    public final void u(float f) {
        this.w = f;
        a();
        i();
    }

    public final void v(int i, Bitmap bitmap) {
        this.s = o3i.b(i, -100, 100);
        this.t = bitmap;
        this.u = true;
        this.i0++;
        i();
    }

    public final void w(int i) {
        this.v = i;
        i();
    }

    public final void x(int i) {
        this.g = i;
        if (i < 0) {
            i = 0;
            this.g = 0;
        } else if (i > 7) {
            this.g = 7;
            i = 7;
        }
        c(this.h, i, this.e.getInterpolation(this.f));
    }

    public final void y(boolean z) {
        if (this.f >= 1.0f && a3i.e(32)) {
            this.C = false;
            this.B = false;
            this.z = z;
            this.f = 0.0f;
            int i = this.g - 1;
            this.g = i;
            if (i < 0) {
                this.g = 7;
            }
            a();
            i();
            this.m.drawBitmap(this.h, 0.0f, 0.0f, (Paint) null);
            this.p = this.n;
            this.q = this.o;
            d();
            return;
        }
        i();
    }

    public final void z() {
        if (this.f < 1.0f) {
            return;
        }
        this.C = false;
        this.z = true;
        this.B = true;
        this.f = 0.0f;
        a();
        i();
        c(this.i, this.g, 0.0f);
        d();
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public vk7(int i, int i2, int i3, int i4) {
        this(false, i, i2, i3, i4);
    }

    public vk7() {
        this.a = new int[]{-12423849, -531317, -7888252, -133430};
        this.e = new t43(0.33d, 0.0d, 0.0d, 1.0d);
        this.f = 1.0f;
        this.j = new Bitmap[3];
        this.k = new Paint();
        this.o = 255;
        this.q = 255;
        this.s = 100;
        this.u = true;
        this.v = -16777216;
        this.w = 1.0f;
        this.x = 255;
        this.D = new tk7(this, (byte) 0);
        this.E = 1.0f;
        this.G = (byte) 60;
        this.H = (byte) 80;
        this.K = -1;
        this.R = -1;
        this.S = new tk7(this, (byte) 1);
        this.X = new Matrix();
        this.Y = new RectF();
        this.a0 = new l4g();
        this.b0 = new la();
        this.c0 = new pe((byte) 21);
        this.d0 = new x4g[4];
        this.g0 = new RectF();
        this.h0 = new RectF();
        this.j0 = new Matrix();
        this.k0 = new float[9];
        this.l0 = new RectF();
        this.m0 = new RectF();
        this.n0 = new int[4];
        h();
    }
}
