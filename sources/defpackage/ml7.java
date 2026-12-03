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
import android.os.SystemClock;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.List;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public final class ml7 extends Drawable {
    public float A;
    public boolean B;
    public final byte C;
    public final byte D;
    public Bitmap E;
    public List F;
    public int G;
    public ImageReceiver H;
    public View I;
    public boolean J;
    public hsa K;
    public boolean L;
    public boolean M;
    public int N;
    public final Runnable O;
    public int P;
    public Paint Q;
    public BitmapShader R;
    public final Matrix S;
    public final RectF T;
    private Path U;
    public final s1d V;
    public final ia W;
    public final ld X;
    public final e2d[][] Y;
    public bo4 Z;
    public final int[] a;
    public fj4 a0;
    public long b;
    public final Matrix b0;
    public WeakReference c;
    public final float[] c0;
    public boolean d;
    public final RectF d0;
    public final j63 e;
    public final RectF e0;
    public float f;
    public final int[] f0;
    public int g;
    public Bitmap h;
    public Bitmap i;
    public final Bitmap[] j;
    public final Paint k;
    public Canvas l;
    public Canvas m;
    public BitmapShader n;
    public int o;
    public Bitmap p;
    public boolean q;
    public int r;
    public float s;
    public int t;
    public boolean u;
    public boolean v;
    public zp6 w;
    public boolean x;
    public boolean y;
    public final Runnable z;

    public ml7(boolean z, int i, int i2, int i3, int i4) {
        this.a = new int[]{-12423849, -531317, -7888252, -133430};
        this.e = new j63(0.33d, 0.0d, 0.0d, 1.0d);
        this.f = 1.0f;
        this.j = new Bitmap[3];
        this.k = new Paint();
        this.o = 100;
        this.q = true;
        this.r = -16777216;
        this.s = 1.0f;
        this.t = 255;
        this.z = new kl7(this, (byte) 0);
        this.A = 1.0f;
        this.C = (byte) 60;
        this.D = (byte) 80;
        this.G = -1;
        this.N = -1;
        this.O = new kl7(this, (byte) 1);
        this.S = new Matrix();
        this.T = new RectF();
        this.V = new s1d();
        this.W = new ia();
        this.X = new ld((byte) 20);
        this.Y = new e2d[4];
        this.b0 = new Matrix();
        this.c0 = new float[9];
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new int[4];
        if (z) {
            this.C = (byte) 80;
            this.D = (byte) 80;
        }
        p(false, i, i2, i3, i4);
        g();
    }

    public static int f(int i, int i2, int i3, int i4) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 29) {
            z = true;
        } else {
            z = false;
        }
        if (i(i, i2, i3, i4)) {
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
            int x0 = ol.x0(i, i2);
            if (i3 != 0) {
                x0 = ol.x0(i3, x0);
            }
            if (i4 != 0) {
                x0 = ol.x0(i4, x0);
            }
            return (ol.V0(x0, true) & 16777215) | 1677721600;
        }
    }

    public static boolean i(int i, int i2, int i3, int i4) {
        if (i2 == 0) {
            i2 = i;
        }
        int x0 = ol.x0(i, i2);
        if (i3 != 0) {
            x0 = ol.x0(x0, i3);
        }
        if (i4 != 0) {
            x0 = ol.x0(x0, i4);
        }
        if (ol.b(Color.red(x0), Color.green(x0), Color.blue(x0))[2] < 0.3f) {
            return true;
        }
        return false;
    }

    public final void a() {
        this.M = false;
        boolean k = k();
        if (k != this.L) {
            this.L = k;
            hsa hsaVar = this.K;
            if (hsaVar != null) {
                hsaVar.run();
            }
        }
    }

    public final void b(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ml7.b(android.graphics.Canvas):void");
    }

    public final void c(Bitmap bitmap, int i, float f) {
        int[] iArr = this.a;
        if (iArr[2] == 0 && iArr[3] == 0) {
            int i2 = iArr[1];
            if (i2 == 0) {
                i2 = iArr[0];
            }
            int i3 = iArr[0];
            int[] iArr2 = this.f0;
            iArr2[0] = i3;
            iArr2[1] = iArr[0];
            iArr2[2] = i2;
            iArr2[3] = i2;
            Utilities.generateGradient(bitmap, i, f, iArr2);
            return;
        }
        Utilities.generateGradient(bitmap, i, f, iArr);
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
        if (this.P <= 0) {
            b(canvas);
            return;
        }
        Rect bounds = getBounds();
        RectF rectF = this.T;
        rectF.set(bounds);
        if (this.p == null && this.o >= 0) {
            Paint paint = this.Q;
            if (paint == null) {
                paint = new Paint(3);
                this.Q = paint;
            }
            paint.setAlpha(this.t);
            if (j()) {
                this.Q.setShader(null);
                this.Q.setColor(this.X.h0(this.h));
                this.Q.setAlpha(this.t);
            } else {
                if (this.R == null) {
                    Bitmap bitmap = this.h;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    this.R = new BitmapShader(bitmap, tileMode, tileMode);
                }
                float width = bounds.width();
                float height = bounds.height();
                float max = Math.max(width / this.h.getWidth(), height / this.h.getHeight());
                float width2 = ((width - (this.h.getWidth() * max)) / 2.0f) + bounds.left;
                float height2 = ((height - (this.h.getHeight() * max)) / 2.0f) + bounds.top;
                Matrix matrix = this.S;
                matrix.setScale(max, max);
                matrix.postTranslate(width2, height2);
                this.R.setLocalMatrix(matrix);
                this.Q.setShader(this.R);
            }
            float f = this.P;
            canvas.drawRoundRect(rectF, f, f, this.Q);
            z();
            return;
        }
        Path path = this.U;
        if (path == null) {
            path = new Path();
            this.U = path;
        }
        path.rewind();
        Path path2 = this.U;
        int i = this.P;
        path2.addRoundRect(rectF, i, i, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.U);
        b(canvas);
        canvas.restore();
    }

    public final int e() {
        int[] iArr = this.a;
        if (i(iArr[0], iArr[1], iArr[2], iArr[3])) {
            return -1;
        }
        return -16777216;
    }

    public final void g() {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        byte b = this.C;
        byte b2 = this.D;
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

    @Override
    public final int getAlpha() {
        return this.t;
    }

    @Override
    public final int getIntrinsicHeight() {
        Bitmap bitmap = this.p;
        if (bitmap != null) {
            return bitmap.getHeight();
        }
        return super.getIntrinsicHeight();
    }

    @Override
    public final int getIntrinsicWidth() {
        Bitmap bitmap = this.p;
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
        invalidateSelf();
        WeakReference weakReference = this.c;
        if (weakReference != null && weakReference.get() != null) {
            ((View) this.c.get()).invalidate();
        }
        if (this.u) {
            ds7.e().k(ds7.m4, new Object[0]);
            z();
            Runnable runnable = this.z;
            ol.r(runnable);
            ol.e3(runnable, 16L);
        }
    }

    public final boolean j() {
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

    public final boolean k() {
        if (this.N == 3 && this.f >= 1.0f && !this.B && this.s >= 1.0f) {
            return true;
        }
        return false;
    }

    public final void l() {
        this.J = true;
        ImageReceiver imageReceiver = this.H;
        if (imageReceiver != null) {
            imageReceiver.I();
        }
    }

    public final void m() {
        this.J = false;
        ImageReceiver imageReceiver = this.H;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
    }

    public final e2d n(int i, int i2) {
        e2d[][] e2dVarArr = this.Y;
        e2d[] e2dVarArr2 = e2dVarArr[i];
        if (e2dVarArr2 == null) {
            e2dVarArr2 = new e2d[4];
            e2dVarArr[i] = e2dVarArr2;
        }
        e2d e2dVar = e2dVarArr2[i2];
        if (e2dVar == null) {
            if (i == 1 && Build.VERSION.SDK_INT >= 33) {
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            PorterDuffXfermode porterDuffXfermode = jc.a;
                            e2dVar = new ec("uniform shader shaderPattern;\nlayout(color) uniform half4 color;\nhalf4 main(float2 p) {\n    return half4(color.rgb * shaderPattern.eval(p).a, 1.0);\n}\n");
                        } else {
                            PorterDuffXfermode porterDuffXfermode2 = jc.a;
                            e2dVar = new ec("uniform shader shaderPattern;\nlayout(color) uniform half4 colorGradient;\nlayout(color) uniform half4 colorSoftLight;\nhalf4 main(float2 p) {\n    half a = shaderPattern.eval(p).a;\n    return half4(mix(colorGradient.rgb, colorSoftLight.rgb, a), 1.0);\n}\n");
                        }
                    } else {
                        PorterDuffXfermode porterDuffXfermode3 = jc.a;
                        e2dVar = new fc();
                    }
                } else {
                    PorterDuffXfermode porterDuffXfermode4 = jc.a;
                    e2dVar = new hc();
                }
            } else if (i == 3) {
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            e2dVar = new qcc((byte) 1);
                        } else {
                            e2dVar = new qcc((byte) 2);
                        }
                    } else {
                        e2dVar = new qcc((byte) 0);
                    }
                } else {
                    e2dVar = new rcc();
                }
            } else if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        PorterDuffXfermode porterDuffXfermode5 = ts2.a;
                        e2dVar = new rs2((byte) 0);
                    } else {
                        PorterDuffXfermode porterDuffXfermode6 = ts2.a;
                        e2dVar = new rs2((byte) 1);
                    }
                } else {
                    PorterDuffXfermode porterDuffXfermode7 = ts2.a;
                    e2dVar = new qs2();
                }
            } else {
                PorterDuffXfermode porterDuffXfermode8 = ts2.a;
                e2dVar = new ss2();
            }
            e2dVarArr2[i2] = e2dVar;
        }
        return e2dVar;
    }

    public final void o(boolean z) {
        if (this.f < 1.0f) {
            return;
        }
        this.y = true;
        this.f = 0.0f;
        this.x = z;
        a();
        h();
    }

    public final void p(boolean z, int i, int i2, int i3, int i4) {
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
                    h();
                }
            }
        }
    }

    public final void q(View view) {
        if (this.I == view) {
            return;
        }
        this.I = view;
        ImageReceiver imageReceiver = this.H;
        if (imageReceiver != null) {
            imageReceiver.p0(view);
        }
        h();
    }

    public final void r(hsa hsaVar) {
        this.K = hsaVar;
        this.L = k();
    }

    public final void s(View view) {
        this.c = new WeakReference(view);
    }

    @Override
    public final void setAlpha(int i) {
        this.t = i;
    }

    public final void t(float f) {
        this.s = f;
        a();
        h();
    }

    public final void u(int i, Bitmap bitmap) {
        this.o = i;
        this.p = bitmap;
        this.q = true;
        h();
    }

    public final void v(int i) {
        this.r = i;
        h();
    }

    public final void w(int i) {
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

    public final void x(boolean z) {
        if (this.f >= 1.0f && fc6.e(32)) {
            this.y = false;
            this.x = false;
            this.v = z;
            this.f = 0.0f;
            int i = this.g - 1;
            this.g = i;
            if (i < 0) {
                this.g = 7;
            }
            a();
            h();
            this.m.drawBitmap(this.h, 0.0f, 0.0f, (Paint) null);
            d();
            return;
        }
        h();
    }

    public final void y() {
        if (this.f < 1.0f) {
            return;
        }
        this.y = false;
        this.v = true;
        this.x = true;
        this.f = 0.0f;
        a();
        h();
        c(this.i, this.g, 0.0f);
        d();
    }

    public final void z() {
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
            boolean z2 = this.B;
            if (z2 && this.f == 1.0f) {
                this.f = 0.0f;
            }
            float f5 = this.f;
            if (f5 < 1.0f) {
                boolean z3 = true;
                if (!this.u && !this.y) {
                    z = false;
                } else {
                    z = true;
                }
                if (z2) {
                    float f6 = ((((float) j) / 12000.0f) * this.A) + f5;
                    this.f = f6;
                    if (f6 >= 1.0f) {
                        this.f = 0.0f;
                        f6 = 0.0f;
                    }
                    int i = (int) (f6 / 0.125f);
                    this.g = i;
                    f2 = 1.0f - ((f6 - (i * 0.125f)) / 0.125f);
                } else {
                    boolean z4 = this.y;
                    j63 j63Var = this.e;
                    if (z4) {
                        float interpolation = j63Var.getInterpolation(f5);
                        if (interpolation <= 0.25f) {
                            c = 0;
                        } else if (interpolation <= 0.5f) {
                            c = 1;
                        } else if (interpolation <= 0.75f) {
                            c = 2;
                        } else {
                            c = 3;
                        }
                        zp6 zp6Var = this.w;
                        if (zp6Var != null) {
                            f4 = ((Float) zp6Var.j(this)).floatValue();
                            this.f = f4;
                        } else {
                            float f7 = this.f;
                            float f8 = (float) j;
                            if (this.x) {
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
                        if (this.w == null && !this.d) {
                            f4 = j63Var.getInterpolation(f4);
                        }
                        if (this.d && (f4 == 0.0f || f4 == 1.0f)) {
                            this.d = false;
                        }
                        if ((c == 0 && f4 > 0.25f) || ((c == 1 && f4 > 0.5f) || (c == 2 && f4 > 0.75f))) {
                            boolean z5 = this.x;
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
                        if (this.x) {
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
                        zp6 zp6Var2 = this.w;
                        if (zp6Var2 != null) {
                            f2 = ((Float) zp6Var2.j(this)).floatValue();
                            this.f = f2;
                        } else {
                            float f10 = (float) j;
                            if (this.v) {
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
                        if (this.w == null && !this.d) {
                            f2 = j63Var.getInterpolation(f2);
                        }
                        if (this.d && (f2 == 0.0f || f2 == 1.0f)) {
                            this.d = false;
                        }
                        if (this.x) {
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
                h();
            }
        }
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public ml7(int i, int i2, int i3, int i4) {
        this(false, i, i2, i3, i4);
    }

    public ml7() {
        this.a = new int[]{-12423849, -531317, -7888252, -133430};
        this.e = new j63(0.33d, 0.0d, 0.0d, 1.0d);
        this.f = 1.0f;
        this.j = new Bitmap[3];
        this.k = new Paint();
        this.o = 100;
        this.q = true;
        this.r = -16777216;
        this.s = 1.0f;
        this.t = 255;
        this.z = new kl7(this, (byte) 0);
        this.A = 1.0f;
        this.C = (byte) 60;
        this.D = (byte) 80;
        this.G = -1;
        this.N = -1;
        this.O = new kl7(this, (byte) 1);
        this.S = new Matrix();
        this.T = new RectF();
        this.V = new s1d();
        this.W = new ia();
        this.X = new ld((byte) 20);
        this.Y = new e2d[4];
        this.b0 = new Matrix();
        this.c0 = new float[9];
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new int[4];
        g();
    }
}
