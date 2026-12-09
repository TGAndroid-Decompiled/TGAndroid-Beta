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
public abstract class i71 extends View implements fwb {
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
    public final ho N;
    public final ho O;
    public final ho P;
    public final ho Q;
    public n3b R;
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
    public final gn n;
    public boolean r;
    public final gn s;
    public final g71[] w;
    public final float[] x;
    public final RectF y;

    static {
        int i = nwb.ak;
        int i2 = nwb.Wj;
        int i3 = nwb.Xj;
        int i4 = nwb.ek;
        int i5 = nwb.bk;
        int i6 = nwb.Yj;
        int i7 = nwb.ck;
        int i8 = nwb.fk;
        int i9 = nwb.Zj;
        a0 = new int[]{i, i2, i3, i4, i5, i6, i7, i8, i4, i9, i9};
        b0 = new int[]{2131623951, 2131623954, 2131623948, 2131623949, 2131623954, 2131623949, 2131623953, 2131623952, 2131623950, 2131623950, 2131623948};
        c0 = -1L;
    }

    public i71(Context context, int i, int[] iArr, int i2, int[] iArr2) {
        super(context);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.h = true;
        t63 t63Var = t63.h;
        this.n = new gn(750L, this, t63Var);
        this.r = false;
        this.s = new gn(650L, this, t63Var);
        this.x = new float[2];
        this.y = new RectF();
        Paint paint = new Paint(1);
        this.E = paint;
        this.G = new Path();
        Paint paint2 = new Paint(1);
        this.H = paint2;
        Paint paint3 = new Paint(1);
        this.I = paint3;
        ho hoVar = new ho(false, true, true);
        this.N = hoVar;
        ho hoVar2 = new ho(false, true, true);
        this.O = hoVar2;
        ho hoVar3 = new ho(false, true, true);
        this.P = hoVar3;
        ho hoVar4 = new ho(false, true, true);
        this.Q = hoVar4;
        this.S = true;
        this.U = -1;
        setLayerType(2, null);
        this.f = iArr2;
        this.d = i2;
        this.e = i2 == 0;
        this.w = new g71[i];
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(nwb.x0(null, nwb.i6, false));
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.J = linearGradient;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, bm.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.K = linearGradient2;
        this.L = new Matrix();
        this.M = new Matrix();
        paint2.setShader(linearGradient);
        paint3.setShader(linearGradient);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        hoVar.n(0.2f, 450L, t63Var);
        hoVar.B = 0.6f;
        hoVar.u(nwb.x0(null, nwb.G6, false));
        hoVar.x(bm.o());
        hoVar.w(bm.M(32.0f));
        hoVar.b = 17;
        hoVar2.n(0.6f, 450L, t63Var);
        hoVar2.B = 0.6f;
        hoVar2.u(nwb.x0(null, nwb.y6, false));
        hoVar2.w(bm.M(12.0f));
        hoVar2.b = 17;
        hoVar3.n(0.2f, 450L, t63Var);
        hoVar3.B = 0.6f;
        hoVar3.a.setShader(linearGradient2);
        hoVar3.x(bm.o());
        hoVar3.w(bm.M(32.0f));
        hoVar3.b = 17;
        hoVar4.n(0.6f, 450L, t63Var);
        hoVar4.B = 0.6f;
        hoVar4.a.setShader(linearGradient2);
        hoVar4.x(bm.o());
        hoVar4.w(bm.M(12.0f));
        hoVar4.b = 17;
        int i3 = 0;
        while (true) {
            g71[] g71VarArr = this.w;
            if (i3 < g71VarArr.length) {
                g71 g71Var = new g71(this);
                g71VarArr[i3] = g71Var;
                int v = nwb.v(nwb.x0(null, iArr[i3], false), 50331648);
                int v2 = nwb.v(nwb.x0(null, iArr[i3], false), 822083583);
                Typeface typeface = bm.a;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, bm.M(86.0f), new int[]{v2, v}, new float[]{0.3f, 1.0f}, Shader.TileMode.CLAMP);
                g71Var.v = radialGradient;
                Matrix matrix = new Matrix();
                g71Var.w = matrix;
                radialGradient.setLocalMatrix(matrix);
                g71Var.q.setShader(g71Var.v);
                i3++;
            } else {
                return;
            }
        }
    }

    public static void a(Canvas canvas, ho hoVar, float f, float f2, float f3, float f4) {
        if (f4 <= 0.0f) {
            return;
        }
        hoVar.C = (int) (f4 * 255.0f);
        hoVar.setBounds(0, 0, 0, 0);
        canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        hoVar.draw(canvas);
        canvas.restore();
        hoVar.h();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i71.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i71.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void e(long r30, boolean r32, defpackage.h71... r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i71.e(long, boolean, h71[]):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T = true;
        int i = 0;
        while (true) {
            g71[] g71VarArr = this.w;
            if (i < g71VarArr.length) {
                g71 g71Var = g71VarArr[i];
                if (g71Var.b == null) {
                    boolean z = this.e;
                    int[] iArr = this.f;
                    if (z) {
                        g71Var.b = uob.d(iArr[i], bm.M(16.0f), bm.M(16.0f), -1);
                    } else {
                        g71Var.b = BitmapFactory.decodeResource(getContext().getResources(), iArr[i]);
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
            g71[] g71VarArr = this.w;
            if (i < g71VarArr.length) {
                Bitmap bitmap = g71VarArr[i].b;
                if (bitmap != null) {
                    bitmap.recycle();
                    g71VarArr[i].b = null;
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
        int M = bm.M(b());
        int M2 = bm.M(172.0f);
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
        n3b n3bVar = this.R;
        if (n3bVar != null) {
            n3bVar.a.set(0.0f, 0.0f, bm.M(140.0f), bm.M(140.0f));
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
            g71[] g71VarArr = this.w;
            if (i2 < g71VarArr.length) {
                if (i == i2 && g71VarArr[i2].d <= 0.0f) {
                    i = -1;
                }
                g71 g71Var = g71VarArr[i2];
                if (i == i2) {
                    z = true;
                } else {
                    z = false;
                }
                g71Var.n = z;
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
            this.E.setColor(nwb.x0(null, nwb.i6, false));
            try {
                ho hoVar = this.N;
                if (hoVar != null) {
                    hoVar.u(nwb.x0(null, nwb.G6, false));
                }
                ho hoVar2 = this.O;
                if (hoVar2 != null) {
                    hoVar2.u(nwb.x0(null, nwb.y6, false));
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
            invalidate();
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
