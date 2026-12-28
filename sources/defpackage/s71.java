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
public abstract class s71 extends View implements tie {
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
    public final uo Q;
    public final uo R;
    public final uo S;
    public final uo T;
    public i3b U;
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
    public final sn n;
    public boolean r;
    public final sn s;
    public final q71[] w;
    public final float[] x;
    public final RectF y;

    static {
        int i = aje.Uj;
        int i2 = aje.Qj;
        int i3 = aje.Rj;
        int i4 = aje.Yj;
        int i5 = aje.Vj;
        int i6 = aje.Sj;
        int i7 = aje.Wj;
        int i8 = aje.Zj;
        int i9 = aje.Tj;
        d0 = new int[]{i, i2, i3, i4, i5, i6, i7, i8, i4, i9, i9};
        e0 = new int[]{2131623951, 2131623954, 2131623948, 2131623949, 2131623954, 2131623949, 2131623953, 2131623952, 2131623950, 2131623950, 2131623948};
        f0 = -1L;
    }

    public s71(Context context, int i, int[] iArr, int i2, int[] iArr2) {
        super(context);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.h = true;
        h63 h63Var = h63.h;
        this.n = new sn(750L, this, h63Var);
        this.r = false;
        this.s = new sn(650L, this, h63Var);
        this.x = new float[2];
        this.y = new RectF();
        Paint paint = new Paint(1);
        this.H = paint;
        this.J = new Path();
        Paint paint2 = new Paint(1);
        this.K = paint2;
        Paint paint3 = new Paint(1);
        this.L = paint3;
        uo uoVar = new uo(false, true, true);
        this.Q = uoVar;
        uo uoVar2 = new uo(false, true, true);
        this.R = uoVar2;
        uo uoVar3 = new uo(false, true, true);
        this.S = uoVar3;
        uo uoVar4 = new uo(false, true, true);
        this.T = uoVar4;
        this.V = true;
        this.a0 = -1;
        setLayerType(2, null);
        this.f = iArr2;
        this.d = i2;
        this.e = i2 == 0;
        this.w = new q71[i];
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(aje.v0(null, aje.c6, false));
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.M = linearGradient;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, nm.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.N = linearGradient2;
        this.O = new Matrix();
        this.P = new Matrix();
        paint2.setShader(linearGradient);
        paint3.setShader(linearGradient);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        uoVar.n(0.2f, 450L, h63Var);
        uoVar.B = 0.6f;
        uoVar.u(aje.v0(null, aje.A6, false));
        uoVar.x(nm.o());
        uoVar.w(nm.M(32.0f));
        uoVar.b = 17;
        uoVar2.n(0.6f, 450L, h63Var);
        uoVar2.B = 0.6f;
        uoVar2.u(aje.v0(null, aje.s6, false));
        uoVar2.w(nm.M(12.0f));
        uoVar2.b = 17;
        uoVar3.n(0.2f, 450L, h63Var);
        uoVar3.B = 0.6f;
        uoVar3.a.setShader(linearGradient2);
        uoVar3.x(nm.o());
        uoVar3.w(nm.M(32.0f));
        uoVar3.b = 17;
        uoVar4.n(0.6f, 450L, h63Var);
        uoVar4.B = 0.6f;
        uoVar4.a.setShader(linearGradient2);
        uoVar4.x(nm.o());
        uoVar4.w(nm.M(12.0f));
        uoVar4.b = 17;
        int i3 = 0;
        while (true) {
            q71[] q71VarArr = this.w;
            if (i3 < q71VarArr.length) {
                q71 q71Var = new q71(this);
                q71VarArr[i3] = q71Var;
                int s = aje.s(aje.v0(null, iArr[i3], false), 50331648);
                int s2 = aje.s(aje.v0(null, iArr[i3], false), 822083583);
                Typeface typeface = nm.a;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, nm.M(86.0f), new int[]{s2, s}, new float[]{0.3f, 1.0f}, Shader.TileMode.CLAMP);
                q71Var.v = radialGradient;
                Matrix matrix = new Matrix();
                q71Var.w = matrix;
                radialGradient.setLocalMatrix(matrix);
                q71Var.q.setShader(q71Var.v);
                i3++;
            } else {
                return;
            }
        }
    }

    public static void a(Canvas canvas, uo uoVar, float f, float f2, float f3, float f4) {
        if (f4 <= 0.0f) {
            return;
        }
        uoVar.C = (int) (f4 * 255.0f);
        uoVar.setBounds(0, 0, 0, 0);
        canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        uoVar.draw(canvas);
        canvas.restore();
        uoVar.h();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s71.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s71.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void e(long r30, boolean r32, defpackage.r71... r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s71.e(long, boolean, r71[]):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W = true;
        int i = 0;
        while (true) {
            q71[] q71VarArr = this.w;
            if (i < q71VarArr.length) {
                q71 q71Var = q71VarArr[i];
                if (q71Var.b == null) {
                    boolean z = this.e;
                    int[] iArr = this.f;
                    if (z) {
                        q71Var.b = mob.d(iArr[i], nm.M(16.0f), nm.M(16.0f), -1);
                    } else {
                        q71Var.b = BitmapFactory.decodeResource(getContext().getResources(), iArr[i]);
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
            q71[] q71VarArr = this.w;
            if (i < q71VarArr.length) {
                Bitmap bitmap = q71VarArr[i].b;
                if (bitmap != null) {
                    bitmap.recycle();
                    q71VarArr[i].b = null;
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
        int M = nm.M(b());
        int M2 = nm.M(172.0f);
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
        i3b i3bVar = this.U;
        if (i3bVar != null) {
            i3bVar.a.set(0.0f, 0.0f, nm.M(140.0f), nm.M(140.0f));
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
            q71[] q71VarArr = this.w;
            if (i2 < q71VarArr.length) {
                if (i == i2 && q71VarArr[i2].d <= 0.0f) {
                    i = -1;
                }
                q71 q71Var = q71VarArr[i2];
                if (i == i2) {
                    z = true;
                } else {
                    z = false;
                }
                q71Var.n = z;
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
            this.H.setColor(aje.v0(null, aje.c6, false));
            try {
                uo uoVar = this.Q;
                if (uoVar != null) {
                    uoVar.u(aje.v0(null, aje.A6, false));
                }
                uo uoVar2 = this.R;
                if (uoVar2 != null) {
                    uoVar2.u(aje.v0(null, aje.s6, false));
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
            invalidate();
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
