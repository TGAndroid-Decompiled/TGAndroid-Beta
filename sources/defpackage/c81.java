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
public abstract class c81 extends View implements c6c {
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
    public final jo Q;
    public final jo R;
    public final jo S;
    public final jo T;
    public vcb U;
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
    public final hn n;
    public boolean r;
    public final hn s;
    public final a81[] w;
    public final float[] x;
    public final RectF y;

    static {
        int i = j6c.Uj;
        int i2 = j6c.Qj;
        int i3 = j6c.Rj;
        int i4 = j6c.Yj;
        int i5 = j6c.Vj;
        int i6 = j6c.Sj;
        int i7 = j6c.Wj;
        int i8 = j6c.Zj;
        int i9 = j6c.Tj;
        d0 = new int[]{i, i2, i3, i4, i5, i6, i7, i8, i4, i9, i9};
        e0 = new int[]{2131623951, 2131623954, 2131623948, 2131623949, 2131623954, 2131623949, 2131623953, 2131623952, 2131623950, 2131623950, 2131623948};
        f0 = -1L;
    }

    public c81(Context context, int i, int[] iArr, int i2, int[] iArr2) {
        super(context);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.h = true;
        i83 i83Var = i83.h;
        this.n = new hn(750L, this, i83Var);
        this.r = false;
        this.s = new hn(650L, this, i83Var);
        this.x = new float[2];
        this.y = new RectF();
        Paint paint = new Paint(1);
        this.H = paint;
        this.J = new Path();
        Paint paint2 = new Paint(1);
        this.K = paint2;
        Paint paint3 = new Paint(1);
        this.L = paint3;
        jo joVar = new jo(false, true, true);
        this.Q = joVar;
        jo joVar2 = new jo(false, true, true);
        this.R = joVar2;
        jo joVar3 = new jo(false, true, true);
        this.S = joVar3;
        jo joVar4 = new jo(false, true, true);
        this.T = joVar4;
        this.V = true;
        this.a0 = -1;
        setLayerType(2, null);
        this.f = iArr2;
        this.d = i2;
        this.e = i2 == 0;
        this.w = new a81[i];
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(j6c.v0(null, j6c.c6, false));
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.M = linearGradient;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, cm.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.N = linearGradient2;
        this.O = new Matrix();
        this.P = new Matrix();
        paint2.setShader(linearGradient);
        paint3.setShader(linearGradient);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        joVar.n(0.2f, 450L, i83Var);
        joVar.B = 0.6f;
        joVar.u(j6c.v0(null, j6c.A6, false));
        joVar.x(cm.o());
        joVar.w(cm.M(32.0f));
        joVar.b = 17;
        joVar2.n(0.6f, 450L, i83Var);
        joVar2.B = 0.6f;
        joVar2.u(j6c.v0(null, j6c.s6, false));
        joVar2.w(cm.M(12.0f));
        joVar2.b = 17;
        joVar3.n(0.2f, 450L, i83Var);
        joVar3.B = 0.6f;
        joVar3.a.setShader(linearGradient2);
        joVar3.x(cm.o());
        joVar3.w(cm.M(32.0f));
        joVar3.b = 17;
        joVar4.n(0.6f, 450L, i83Var);
        joVar4.B = 0.6f;
        joVar4.a.setShader(linearGradient2);
        joVar4.x(cm.o());
        joVar4.w(cm.M(12.0f));
        joVar4.b = 17;
        int i3 = 0;
        while (true) {
            a81[] a81VarArr = this.w;
            if (i3 < a81VarArr.length) {
                a81 a81Var = new a81(this);
                a81VarArr[i3] = a81Var;
                int s = j6c.s(j6c.v0(null, iArr[i3], false), 50331648);
                int s2 = j6c.s(j6c.v0(null, iArr[i3], false), 822083583);
                Typeface typeface = cm.a;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, cm.M(86.0f), new int[]{s2, s}, new float[]{0.3f, 1.0f}, Shader.TileMode.CLAMP);
                a81Var.v = radialGradient;
                Matrix matrix = new Matrix();
                a81Var.w = matrix;
                radialGradient.setLocalMatrix(matrix);
                a81Var.q.setShader(a81Var.v);
                i3++;
            } else {
                return;
            }
        }
    }

    public static void a(Canvas canvas, jo joVar, float f, float f2, float f3, float f4) {
        if (f4 <= 0.0f) {
            return;
        }
        joVar.C = (int) (f4 * 255.0f);
        joVar.setBounds(0, 0, 0, 0);
        canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        joVar.draw(canvas);
        canvas.restore();
        joVar.h();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c81.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c81.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void e(long r30, boolean r32, defpackage.b81... r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c81.e(long, boolean, b81[]):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W = true;
        int i = 0;
        while (true) {
            a81[] a81VarArr = this.w;
            if (i < a81VarArr.length) {
                a81 a81Var = a81VarArr[i];
                if (a81Var.b == null) {
                    boolean z = this.e;
                    int[] iArr = this.f;
                    if (z) {
                        a81Var.b = pyb.d(iArr[i], cm.M(16.0f), cm.M(16.0f), -1);
                    } else {
                        a81Var.b = BitmapFactory.decodeResource(getContext().getResources(), iArr[i]);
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
            a81[] a81VarArr = this.w;
            if (i < a81VarArr.length) {
                Bitmap bitmap = a81VarArr[i].b;
                if (bitmap != null) {
                    bitmap.recycle();
                    a81VarArr[i].b = null;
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
        int M = cm.M(b());
        int M2 = cm.M(172.0f);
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
        vcb vcbVar = this.U;
        if (vcbVar != null) {
            vcbVar.a.set(0.0f, 0.0f, cm.M(140.0f), cm.M(140.0f));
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
            a81[] a81VarArr = this.w;
            if (i2 < a81VarArr.length) {
                if (i == i2 && a81VarArr[i2].d <= 0.0f) {
                    i = -1;
                }
                a81 a81Var = a81VarArr[i2];
                if (i == i2) {
                    z = true;
                } else {
                    z = false;
                }
                a81Var.n = z;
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
            this.H.setColor(j6c.v0(null, j6c.c6, false));
            try {
                jo joVar = this.Q;
                if (joVar != null) {
                    joVar.u(j6c.v0(null, j6c.A6, false));
                }
                jo joVar2 = this.R;
                if (joVar2 != null) {
                    joVar2.u(j6c.v0(null, j6c.s6, false));
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
            invalidate();
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
