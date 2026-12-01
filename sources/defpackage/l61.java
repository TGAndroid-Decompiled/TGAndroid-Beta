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
public abstract class l61 extends View implements vsb {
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
    public c0b R;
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
    public final j61[] w;
    public final float[] x;
    public final RectF y;

    static {
        int i = ctb.ck;
        int i2 = ctb.Yj;
        int i3 = ctb.Zj;
        int i4 = ctb.gk;
        int i5 = ctb.dk;
        int i6 = ctb.ak;
        int i7 = ctb.ek;
        int i8 = ctb.hk;
        int i9 = ctb.bk;
        a0 = new int[]{i, i2, i3, i4, i5, i6, i7, i8, i4, i9, i9};
        b0 = new int[]{2131623951, 2131623954, 2131623948, 2131623949, 2131623954, 2131623949, 2131623953, 2131623952, 2131623950, 2131623950, 2131623948};
        c0 = -1L;
    }

    public l61(Context context, int i, int[] iArr, int i2, int[] iArr2) {
        super(context);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.h = true;
        q53 q53Var = q53.h;
        this.n = new lm(750L, this, q53Var);
        this.r = false;
        this.s = new lm(650L, this, q53Var);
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
        this.w = new j61[i];
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(ctb.w0(null, ctb.i6, false));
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
        gnVar.n(0.2f, 450L, q53Var);
        gnVar.B = 0.6f;
        gnVar.u(ctb.w0(null, ctb.G6, false));
        gnVar.x(gl.o());
        gnVar.w(gl.M(32.0f));
        gnVar.b = 17;
        gnVar2.n(0.6f, 450L, q53Var);
        gnVar2.B = 0.6f;
        gnVar2.u(ctb.w0(null, ctb.y6, false));
        gnVar2.w(gl.M(12.0f));
        gnVar2.b = 17;
        gnVar3.n(0.2f, 450L, q53Var);
        gnVar3.B = 0.6f;
        gnVar3.a.setShader(linearGradient2);
        gnVar3.x(gl.o());
        gnVar3.w(gl.M(32.0f));
        gnVar3.b = 17;
        gnVar4.n(0.6f, 450L, q53Var);
        gnVar4.B = 0.6f;
        gnVar4.a.setShader(linearGradient2);
        gnVar4.x(gl.o());
        gnVar4.w(gl.M(12.0f));
        gnVar4.b = 17;
        int i3 = 0;
        while (true) {
            j61[] j61VarArr = this.w;
            if (i3 < j61VarArr.length) {
                j61 j61Var = new j61(this);
                j61VarArr[i3] = j61Var;
                int v = ctb.v(ctb.w0(null, iArr[i3], false), 50331648);
                int v2 = ctb.v(ctb.w0(null, iArr[i3], false), 822083583);
                Typeface typeface = gl.a;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, gl.M(86.0f), new int[]{v2, v}, new float[]{0.3f, 1.0f}, Shader.TileMode.CLAMP);
                j61Var.v = radialGradient;
                Matrix matrix = new Matrix();
                j61Var.w = matrix;
                radialGradient.setLocalMatrix(matrix);
                j61Var.q.setShader(j61Var.v);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l61.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l61.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void e(long r30, boolean r32, defpackage.k61... r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l61.e(long, boolean, k61[]):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T = true;
        int i = 0;
        while (true) {
            j61[] j61VarArr = this.w;
            if (i < j61VarArr.length) {
                j61 j61Var = j61VarArr[i];
                if (j61Var.b == null) {
                    boolean z = this.e;
                    int[] iArr = this.f;
                    if (z) {
                        j61Var.b = jlb.d(iArr[i], gl.M(16.0f), gl.M(16.0f), -1);
                    } else {
                        j61Var.b = BitmapFactory.decodeResource(getContext().getResources(), iArr[i]);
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
            j61[] j61VarArr = this.w;
            if (i < j61VarArr.length) {
                Bitmap bitmap = j61VarArr[i].b;
                if (bitmap != null) {
                    bitmap.recycle();
                    j61VarArr[i].b = null;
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
        c0b c0bVar = this.R;
        if (c0bVar != null) {
            c0bVar.a.set(0.0f, 0.0f, gl.M(140.0f), gl.M(140.0f));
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
            j61[] j61VarArr = this.w;
            if (i2 < j61VarArr.length) {
                if (i == i2 && j61VarArr[i2].d <= 0.0f) {
                    i = -1;
                }
                j61 j61Var = j61VarArr[i2];
                if (i == i2) {
                    z = true;
                } else {
                    z = false;
                }
                j61Var.n = z;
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
            this.E.setColor(ctb.w0(null, ctb.i6, false));
            try {
                gn gnVar = this.N;
                if (gnVar != null) {
                    gnVar.u(ctb.w0(null, ctb.G6, false));
                }
                gn gnVar2 = this.O;
                if (gnVar2 != null) {
                    gnVar2.u(ctb.w0(null, ctb.y6, false));
                }
            } catch (Exception e) {
                ae4.g(e, true);
            }
            invalidate();
        } catch (Exception e2) {
            ae4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
