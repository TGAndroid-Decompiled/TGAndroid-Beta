package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.View;
import java.util.HashSet;
public abstract class d71 extends View implements kvb {
    public static final int[] a0;
    public static final int[] b0;
    public static long c0;
    public static Long d0;
    public static Long e0;
    public final Paint E;
    public RectF F;
    private Path G;
    public final Paint H;
    public final Paint I;
    public final LinearGradient J;
    public final LinearGradient K;
    public final Matrix L;
    public final Matrix M;
    public final zn N;
    public final zn O;
    public final zn P;
    public final zn Q;
    public s2b R;
    public boolean S;
    public boolean T;
    public int U;
    public int[] V;
    public float[] W;
    public final RectF a;
    public final RectF b;
    public final RectF c;
    public final boolean d;
    public final boolean e;
    public final int[] f;
    public boolean h;
    public final zm n;
    public boolean r;
    public final zm s;
    public final b71[] w;
    public final float[] x;
    public final RectF y;

    static {
        int i = svb.ak;
        int i2 = svb.Wj;
        int i3 = svb.Xj;
        int i4 = svb.ek;
        int i5 = svb.bk;
        int i6 = svb.Yj;
        int i7 = svb.ck;
        int i8 = svb.fk;
        int i9 = svb.Zj;
        a0 = new int[]{i, i2, i3, i4, i5, i6, i7, i8, i4, i9, i9};
        b0 = new int[]{2131623951, 2131623954, 2131623948, 2131623949, 2131623954, 2131623949, 2131623953, 2131623952, 2131623950, 2131623950, 2131623948};
        c0 = -1L;
    }

    public d71(Context context, int i, int[] iArr, int i2, int[] iArr2) {
        super(context);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.h = true;
        n63 n63Var = n63.h;
        this.n = new zm(750L, this, n63Var);
        this.r = false;
        this.s = new zm(650L, this, n63Var);
        this.x = new float[2];
        this.y = new RectF();
        Paint paint = new Paint(1);
        this.E = paint;
        this.G = new Path();
        Paint paint2 = new Paint(1);
        this.H = paint2;
        Paint paint3 = new Paint(1);
        this.I = paint3;
        zn znVar = new zn(false, true, true);
        this.N = znVar;
        zn znVar2 = new zn(false, true, true);
        this.O = znVar2;
        zn znVar3 = new zn(false, true, true);
        this.P = znVar3;
        zn znVar4 = new zn(false, true, true);
        this.Q = znVar4;
        this.S = true;
        this.U = -1;
        setLayerType(2, null);
        this.f = iArr2;
        this.d = i2;
        this.e = i2 == 0;
        this.w = new b71[i];
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(svb.x0(null, svb.i6, false));
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, ul.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.J = linearGradient;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, ul.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.K = linearGradient2;
        this.L = new Matrix();
        this.M = new Matrix();
        paint2.setShader(linearGradient);
        paint3.setShader(linearGradient);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        znVar.n(0.2f, 450L, n63Var);
        znVar.B = 0.6f;
        znVar.u(svb.x0(null, svb.G6, false));
        znVar.x(ul.o());
        znVar.w(ul.M(32.0f));
        znVar.b = 17;
        znVar2.n(0.6f, 450L, n63Var);
        znVar2.B = 0.6f;
        znVar2.u(svb.x0(null, svb.y6, false));
        znVar2.w(ul.M(12.0f));
        znVar2.b = 17;
        znVar3.n(0.2f, 450L, n63Var);
        znVar3.B = 0.6f;
        znVar3.a.setShader(linearGradient2);
        znVar3.x(ul.o());
        znVar3.w(ul.M(32.0f));
        znVar3.b = 17;
        znVar4.n(0.6f, 450L, n63Var);
        znVar4.B = 0.6f;
        znVar4.a.setShader(linearGradient2);
        znVar4.x(ul.o());
        znVar4.w(ul.M(12.0f));
        znVar4.b = 17;
        int i3 = 0;
        while (true) {
            b71[] b71VarArr = this.w;
            if (i3 < b71VarArr.length) {
                b71 b71Var = new b71(this);
                b71VarArr[i3] = b71Var;
                int v = svb.v(svb.x0(null, iArr[i3], false), 50331648);
                int v2 = svb.v(svb.x0(null, iArr[i3], false), 822083583);
                Typeface typeface = ul.a;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, ul.M(86.0f), new int[]{v2, v}, new float[]{0.3f, 1.0f}, Shader.TileMode.CLAMP);
                b71Var.v = radialGradient;
                Matrix matrix = new Matrix();
                b71Var.w = matrix;
                radialGradient.setLocalMatrix(matrix);
                b71Var.q.setShader(b71Var.v);
                i3++;
            } else {
                return;
            }
        }
    }

    public static void a(Canvas canvas, zn znVar, float f, float f2, float f3, float f4) {
        if (f4 <= 0.0f) {
            return;
        }
        znVar.C = (int) (f4 * 255.0f);
        znVar.setBounds(0, 0, 0, 0);
        canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        znVar.draw(canvas);
        canvas.restore();
        znVar.h();
    }

    public static float f(float f) {
        return (float) ((f / 180.0f) * 3.141592653589793d);
    }

    public int b() {
        return 200;
    }

    public abstract void c(int i, boolean z);

    public int d() {
        return 0;
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r65) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d71.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d71.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void e(long r30, boolean r32, defpackage.c71... r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d71.e(long, boolean, c71[]):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T = true;
        int i = 0;
        while (true) {
            b71[] b71VarArr = this.w;
            if (i < b71VarArr.length) {
                b71 b71Var = b71VarArr[i];
                if (b71Var.b == null) {
                    boolean z = this.e;
                    int[] iArr = this.f;
                    if (z) {
                        b71Var.b = ynb.d(iArr[i], ul.M(16.0f), ul.M(16.0f), -1);
                    } else {
                        b71Var.b = BitmapFactory.decodeResource(getContext().getResources(), iArr[i]);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        requestLayout();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        this.T = false;
        while (true) {
            b71[] b71VarArr = this.w;
            if (i < b71VarArr.length) {
                Bitmap bitmap = b71VarArr[i].b;
                if (bitmap != null) {
                    bitmap.recycle();
                    b71VarArr[i].b = null;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = ul.M(b());
        int M2 = ul.M(172.0f);
        RectF rectF = this.a;
        rectF.set((size - M2) / 2.0f, (M - M2) / 2.0f, (size + M2) / 2.0f, (M2 + M) / 2.0f);
        Matrix matrix = this.L;
        matrix.reset();
        matrix.setTranslate(rectF.left, 0.0f);
        this.J.setLocalMatrix(matrix);
        Matrix matrix2 = this.M;
        matrix2.reset();
        matrix2.setTranslate(rectF.left, -rectF.centerY());
        this.K.setLocalMatrix(matrix2);
        s2b s2bVar = this.R;
        if (s2bVar != null) {
            s2bVar.a.set(0.0f, 0.0f, ul.M(140.0f), ul.M(140.0f));
            this.R.a.offset((getMeasuredWidth() - this.R.a.width()) / 2.0f, (getMeasuredHeight() - this.R.a.height()) / 2.0f);
            this.R.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            this.R.f();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
    }

    public void setInterceptTouch(boolean z) {
        this.S = z;
    }

    public void setSelected(int i) {
        boolean z;
        if (i == this.U) {
            return;
        }
        int i2 = 0;
        while (true) {
            b71[] b71VarArr = this.w;
            if (i2 < b71VarArr.length) {
                if (i == i2 && b71VarArr[i2].d <= 0.0f) {
                    i = -1;
                }
                b71 b71Var = b71VarArr[i2];
                if (i == i2) {
                    z = true;
                } else {
                    z = false;
                }
                b71Var.n = z;
                i2++;
            } else {
                this.U = i;
                invalidate();
                return;
            }
        }
    }

    @Override
    public final void updateColors() {
        try {
            this.E.setColor(svb.x0(null, svb.i6, false));
            try {
                zn znVar = this.N;
                if (znVar != null) {
                    znVar.u(svb.x0(null, svb.G6, false));
                }
                zn znVar2 = this.O;
                if (znVar2 != null) {
                    znVar2.u(svb.x0(null, svb.y6, false));
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
            invalidate();
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
