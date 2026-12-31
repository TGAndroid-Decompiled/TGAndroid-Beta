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
public abstract class h71 extends View implements tue {
    public static final int[] d0;
    public static final int[] e0;
    public static long f0;
    public static Long g0;
    public static Long h0;
    public final Paint H;
    public RectF I;
    private Path J;
    public final Paint K;
    public final Paint L;
    public final LinearGradient M;
    public final LinearGradient N;
    public final Matrix O;
    public final Matrix P;
    public final wo Q;
    public final wo R;
    public final wo S;
    public final wo T;
    public fya U;
    public boolean V;
    public boolean W;
    public final RectF a;
    public int a0;
    public final RectF b;
    public int[] b0;
    public final RectF c;
    public float[] c0;
    public final boolean d;
    public final boolean e;
    public final int[] f;
    public boolean h;
    public final un n;
    public boolean r;
    public final un s;
    public final f71[] w;
    public final float[] x;
    public final RectF y;

    static {
        int i = ave.Uj;
        int i2 = ave.Qj;
        int i3 = ave.Rj;
        int i4 = ave.Yj;
        int i5 = ave.Vj;
        int i6 = ave.Sj;
        int i7 = ave.Wj;
        int i8 = ave.Zj;
        int i9 = ave.Tj;
        d0 = new int[]{i, i2, i3, i4, i5, i6, i7, i8, i4, i9, i9};
        e0 = new int[]{2131623951, 2131623954, 2131623948, 2131623949, 2131623954, 2131623949, 2131623953, 2131623952, 2131623950, 2131623950, 2131623948};
        f0 = -1L;
    }

    public h71(Context context, int i, int[] iArr, int i2, int[] iArr2) {
        super(context);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.h = true;
        t43 t43Var = t43.h;
        this.n = new un(750L, this, t43Var);
        this.r = false;
        this.s = new un(650L, this, t43Var);
        this.x = new float[2];
        this.y = new RectF();
        Paint paint = new Paint(1);
        this.H = paint;
        this.J = new Path();
        Paint paint2 = new Paint(1);
        this.K = paint2;
        Paint paint3 = new Paint(1);
        this.L = paint3;
        wo woVar = new wo(false, true, true);
        this.Q = woVar;
        wo woVar2 = new wo(false, true, true);
        this.R = woVar2;
        wo woVar3 = new wo(false, true, true);
        this.S = woVar3;
        wo woVar4 = new wo(false, true, true);
        this.T = woVar4;
        this.V = true;
        this.a0 = -1;
        setLayerType(2, null);
        this.f = iArr2;
        this.d = i2;
        this.e = i2 == 0;
        this.w = new f71[i];
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(ave.v0(null, ave.c6, false));
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.M = linearGradient;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.N = linearGradient2;
        this.O = new Matrix();
        this.P = new Matrix();
        paint2.setShader(linearGradient);
        paint3.setShader(linearGradient);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        woVar.n(0.2f, 450L, t43Var);
        woVar.B = 0.6f;
        woVar.u(ave.v0(null, ave.A6, false));
        woVar.x(pm.o());
        woVar.w(pm.M(32.0f));
        woVar.b = 17;
        woVar2.n(0.6f, 450L, t43Var);
        woVar2.B = 0.6f;
        woVar2.u(ave.v0(null, ave.s6, false));
        woVar2.w(pm.M(12.0f));
        woVar2.b = 17;
        woVar3.n(0.2f, 450L, t43Var);
        woVar3.B = 0.6f;
        woVar3.a.setShader(linearGradient2);
        woVar3.x(pm.o());
        woVar3.w(pm.M(32.0f));
        woVar3.b = 17;
        woVar4.n(0.6f, 450L, t43Var);
        woVar4.B = 0.6f;
        woVar4.a.setShader(linearGradient2);
        woVar4.x(pm.o());
        woVar4.w(pm.M(12.0f));
        woVar4.b = 17;
        int i3 = 0;
        while (true) {
            f71[] f71VarArr = this.w;
            if (i3 < f71VarArr.length) {
                f71 f71Var = new f71(this);
                f71VarArr[i3] = f71Var;
                int s = ave.s(ave.v0(null, iArr[i3], false), 50331648);
                int s2 = ave.s(ave.v0(null, iArr[i3], false), 822083583);
                Typeface typeface = pm.a;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, pm.M(86.0f), new int[]{s2, s}, new float[]{0.3f, 1.0f}, Shader.TileMode.CLAMP);
                f71Var.v = radialGradient;
                Matrix matrix = new Matrix();
                f71Var.w = matrix;
                radialGradient.setLocalMatrix(matrix);
                f71Var.q.setShader(f71Var.v);
                i3++;
            } else {
                return;
            }
        }
    }

    public static void a(Canvas canvas, wo woVar, float f, float f2, float f3, float f4) {
        if (f4 <= 0.0f) {
            return;
        }
        woVar.C = (int) (f4 * 255.0f);
        woVar.setBounds(0, 0, 0, 0);
        canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        woVar.draw(canvas);
        canvas.restore();
        woVar.h();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h71.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h71.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void e(long r30, boolean r32, defpackage.g71... r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h71.e(long, boolean, g71[]):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W = true;
        int i = 0;
        while (true) {
            f71[] f71VarArr = this.w;
            if (i < f71VarArr.length) {
                f71 f71Var = f71VarArr[i];
                if (f71Var.b == null) {
                    boolean z = this.e;
                    int[] iArr = this.f;
                    if (z) {
                        f71Var.b = jjb.d(iArr[i], pm.M(16.0f), pm.M(16.0f), -1);
                    } else {
                        f71Var.b = BitmapFactory.decodeResource(getContext().getResources(), iArr[i]);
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
        this.W = false;
        while (true) {
            f71[] f71VarArr = this.w;
            if (i < f71VarArr.length) {
                Bitmap bitmap = f71VarArr[i].b;
                if (bitmap != null) {
                    bitmap.recycle();
                    f71VarArr[i].b = null;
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
        int M = pm.M(b());
        int M2 = pm.M(172.0f);
        RectF rectF = this.a;
        rectF.set((size - M2) / 2.0f, (M - M2) / 2.0f, (size + M2) / 2.0f, (M2 + M) / 2.0f);
        Matrix matrix = this.O;
        matrix.reset();
        matrix.setTranslate(rectF.left, 0.0f);
        this.M.setLocalMatrix(matrix);
        Matrix matrix2 = this.P;
        matrix2.reset();
        matrix2.setTranslate(rectF.left, -rectF.centerY());
        this.N.setLocalMatrix(matrix2);
        fya fyaVar = this.U;
        if (fyaVar != null) {
            fyaVar.a.set(0.0f, 0.0f, pm.M(140.0f), pm.M(140.0f));
            this.U.a.offset((getMeasuredWidth() - this.U.a.width()) / 2.0f, (getMeasuredHeight() - this.U.a.height()) / 2.0f);
            this.U.b.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            this.U.f();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(M, 1073741824));
    }

    public void setInterceptTouch(boolean z) {
        this.V = z;
    }

    public void setSelected(int i) {
        boolean z;
        if (i == this.a0) {
            return;
        }
        int i2 = 0;
        while (true) {
            f71[] f71VarArr = this.w;
            if (i2 < f71VarArr.length) {
                if (i == i2 && f71VarArr[i2].d <= 0.0f) {
                    i = -1;
                }
                f71 f71Var = f71VarArr[i2];
                if (i == i2) {
                    z = true;
                } else {
                    z = false;
                }
                f71Var.n = z;
                i2++;
            } else {
                this.a0 = i;
                invalidate();
                return;
            }
        }
    }

    @Override
    public final void updateColors() {
        try {
            this.H.setColor(ave.v0(null, ave.c6, false));
            try {
                wo woVar = this.Q;
                if (woVar != null) {
                    woVar.u(ave.v0(null, ave.A6, false));
                }
                wo woVar2 = this.R;
                if (woVar2 != null) {
                    woVar2.u(ave.v0(null, ave.s6, false));
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
            invalidate();
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
