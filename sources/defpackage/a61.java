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
public abstract class a61 extends View implements hqb {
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
    public final gn N;
    public final gn O;
    public final gn P;
    public final gn Q;
    public rxa R;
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
    public final lm n;
    public boolean r;
    public final lm s;
    public final y51[] w;
    public final float[] x;
    public final RectF y;

    static {
        int i = pqb.ck;
        int i2 = pqb.Yj;
        int i3 = pqb.Zj;
        int i4 = pqb.gk;
        int i5 = pqb.dk;
        int i6 = pqb.ak;
        int i7 = pqb.ek;
        int i8 = pqb.hk;
        int i9 = pqb.bk;
        a0 = new int[]{i, i2, i3, i4, i5, i6, i7, i8, i4, i9, i9};
        b0 = new int[]{2131623951, 2131623954, 2131623948, 2131623949, 2131623954, 2131623949, 2131623953, 2131623952, 2131623950, 2131623950, 2131623948};
        c0 = -1L;
    }

    public a61(Context context, int i, int[] iArr, int i2, int[] iArr2) {
        super(context);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.h = true;
        t43 t43Var = t43.h;
        this.n = new lm(750L, this, t43Var);
        this.r = false;
        this.s = new lm(650L, this, t43Var);
        this.x = new float[2];
        this.y = new RectF();
        Paint paint = new Paint(1);
        this.E = paint;
        this.G = new Path();
        Paint paint2 = new Paint(1);
        this.H = paint2;
        Paint paint3 = new Paint(1);
        this.I = paint3;
        gn gnVar = new gn(false, true, true);
        this.N = gnVar;
        gn gnVar2 = new gn(false, true, true);
        this.O = gnVar2;
        gn gnVar3 = new gn(false, true, true);
        this.P = gnVar3;
        gn gnVar4 = new gn(false, true, true);
        this.Q = gnVar4;
        this.S = true;
        this.U = -1;
        setLayerType(2, null);
        this.f = iArr2;
        this.d = i2;
        this.e = i2 == 0;
        this.w = new y51[i];
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(pqb.w0(null, pqb.i6, false));
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.J = linearGradient;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, gl.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.K = linearGradient2;
        this.L = new Matrix();
        this.M = new Matrix();
        paint2.setShader(linearGradient);
        paint3.setShader(linearGradient);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        gnVar.n(0.2f, 450L, t43Var);
        gnVar.B = 0.6f;
        gnVar.u(pqb.w0(null, pqb.G6, false));
        gnVar.x(gl.o());
        gnVar.w(gl.M(32.0f));
        gnVar.b = 17;
        gnVar2.n(0.6f, 450L, t43Var);
        gnVar2.B = 0.6f;
        gnVar2.u(pqb.w0(null, pqb.y6, false));
        gnVar2.w(gl.M(12.0f));
        gnVar2.b = 17;
        gnVar3.n(0.2f, 450L, t43Var);
        gnVar3.B = 0.6f;
        gnVar3.a.setShader(linearGradient2);
        gnVar3.x(gl.o());
        gnVar3.w(gl.M(32.0f));
        gnVar3.b = 17;
        gnVar4.n(0.6f, 450L, t43Var);
        gnVar4.B = 0.6f;
        gnVar4.a.setShader(linearGradient2);
        gnVar4.x(gl.o());
        gnVar4.w(gl.M(12.0f));
        gnVar4.b = 17;
        int i3 = 0;
        while (true) {
            y51[] y51VarArr = this.w;
            if (i3 < y51VarArr.length) {
                y51 y51Var = new y51(this);
                y51VarArr[i3] = y51Var;
                int v = pqb.v(pqb.w0(null, iArr[i3], false), 50331648);
                int v2 = pqb.v(pqb.w0(null, iArr[i3], false), 822083583);
                Typeface typeface = gl.a;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, gl.M(86.0f), new int[]{v2, v}, new float[]{0.3f, 1.0f}, Shader.TileMode.CLAMP);
                y51Var.v = radialGradient;
                Matrix matrix = new Matrix();
                y51Var.w = matrix;
                radialGradient.setLocalMatrix(matrix);
                y51Var.q.setShader(y51Var.v);
                i3++;
            } else {
                return;
            }
        }
    }

    public static void a(Canvas canvas, gn gnVar, float f, float f2, float f3, float f4) {
        if (f4 <= 0.0f) {
            return;
        }
        gnVar.C = (int) (f4 * 255.0f);
        gnVar.setBounds(0, 0, 0, 0);
        canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        gnVar.draw(canvas);
        canvas.restore();
        gnVar.h();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a61.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a61.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void e(long r30, boolean r32, defpackage.z51... r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a61.e(long, boolean, z51[]):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T = true;
        int i = 0;
        while (true) {
            y51[] y51VarArr = this.w;
            if (i < y51VarArr.length) {
                y51 y51Var = y51VarArr[i];
                if (y51Var.b == null) {
                    boolean z = this.e;
                    int[] iArr = this.f;
                    if (z) {
                        y51Var.b = xib.d(iArr[i], gl.M(16.0f), gl.M(16.0f), -1);
                    } else {
                        y51Var.b = BitmapFactory.decodeResource(getContext().getResources(), iArr[i]);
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
            y51[] y51VarArr = this.w;
            if (i < y51VarArr.length) {
                Bitmap bitmap = y51VarArr[i].b;
                if (bitmap != null) {
                    bitmap.recycle();
                    y51VarArr[i].b = null;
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
        int M = gl.M(b());
        int M2 = gl.M(172.0f);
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
        rxa rxaVar = this.R;
        if (rxaVar != null) {
            rxaVar.a.set(0.0f, 0.0f, gl.M(140.0f), gl.M(140.0f));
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
            y51[] y51VarArr = this.w;
            if (i2 < y51VarArr.length) {
                if (i == i2 && y51VarArr[i2].d <= 0.0f) {
                    i = -1;
                }
                y51 y51Var = y51VarArr[i2];
                if (i == i2) {
                    z = true;
                } else {
                    z = false;
                }
                y51Var.n = z;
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
            this.E.setColor(pqb.w0(null, pqb.i6, false));
            try {
                gn gnVar = this.N;
                if (gnVar != null) {
                    gnVar.u(pqb.w0(null, pqb.G6, false));
                }
                gn gnVar2 = this.O;
                if (gnVar2 != null) {
                    gnVar2.u(pqb.w0(null, pqb.y6, false));
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
            invalidate();
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
