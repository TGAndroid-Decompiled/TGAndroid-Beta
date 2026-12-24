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
public abstract class c91 extends View implements e8c {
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
    public final jp Q;
    public final jp R;
    public final jp S;
    public final jp T;
    public seb U;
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
    public final io n;
    public boolean r;
    public final io s;
    public final a91[] w;
    public final float[] x;
    public final RectF y;

    static {
        int i = l8c.Uj;
        int i2 = l8c.Qj;
        int i3 = l8c.Rj;
        int i4 = l8c.Yj;
        int i5 = l8c.Vj;
        int i6 = l8c.Sj;
        int i7 = l8c.Wj;
        int i8 = l8c.Zj;
        int i9 = l8c.Tj;
        d0 = new int[]{i, i2, i3, i4, i5, i6, i7, i8, i4, i9, i9};
        e0 = new int[]{2131623951, 2131623954, 2131623948, 2131623949, 2131623954, 2131623949, 2131623953, 2131623952, 2131623950, 2131623950, 2131623948};
        f0 = -1L;
    }

    public c91(Context context, int i, int[] iArr, int i2, int[] iArr2) {
        super(context);
        this.a = new RectF();
        this.b = new RectF();
        this.c = new RectF();
        this.h = true;
        m93 m93Var = m93.h;
        this.n = new io(750L, this, m93Var);
        this.r = false;
        this.s = new io(650L, this, m93Var);
        this.x = new float[2];
        this.y = new RectF();
        Paint paint = new Paint(1);
        this.H = paint;
        this.J = new Path();
        Paint paint2 = new Paint(1);
        this.K = paint2;
        Paint paint3 = new Paint(1);
        this.L = paint3;
        jp jpVar = new jp(false, true, true);
        this.Q = jpVar;
        jp jpVar2 = new jp(false, true, true);
        this.R = jpVar2;
        jp jpVar3 = new jp(false, true, true);
        this.S = jpVar3;
        jp jpVar4 = new jp(false, true, true);
        this.T = jpVar4;
        this.V = true;
        this.a0 = -1;
        setLayerType(2, null);
        this.f = iArr2;
        this.d = i2;
        this.e = i2 == 0;
        this.w = new a91[i];
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(l8c.v0(null, l8c.c6, false));
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.M = linearGradient;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, 0.0f, 0.0f, cn.M(200.0f), new int[]{7263574, -9513642, -12469647, 4307569}, new float[]{0.0f, 0.07f, 0.93f, 1.0f}, tileMode);
        this.N = linearGradient2;
        this.O = new Matrix();
        this.P = new Matrix();
        paint2.setShader(linearGradient);
        paint3.setShader(linearGradient);
        paint2.setStyle(style);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeJoin(Paint.Join.ROUND);
        jpVar.n(0.2f, 450L, m93Var);
        jpVar.B = 0.6f;
        jpVar.u(l8c.v0(null, l8c.A6, false));
        jpVar.x(cn.o());
        jpVar.w(cn.M(32.0f));
        jpVar.b = 17;
        jpVar2.n(0.6f, 450L, m93Var);
        jpVar2.B = 0.6f;
        jpVar2.u(l8c.v0(null, l8c.s6, false));
        jpVar2.w(cn.M(12.0f));
        jpVar2.b = 17;
        jpVar3.n(0.2f, 450L, m93Var);
        jpVar3.B = 0.6f;
        jpVar3.a.setShader(linearGradient2);
        jpVar3.x(cn.o());
        jpVar3.w(cn.M(32.0f));
        jpVar3.b = 17;
        jpVar4.n(0.6f, 450L, m93Var);
        jpVar4.B = 0.6f;
        jpVar4.a.setShader(linearGradient2);
        jpVar4.x(cn.o());
        jpVar4.w(cn.M(12.0f));
        jpVar4.b = 17;
        int i3 = 0;
        while (true) {
            a91[] a91VarArr = this.w;
            if (i3 < a91VarArr.length) {
                a91 a91Var = new a91(this);
                a91VarArr[i3] = a91Var;
                int s = l8c.s(l8c.v0(null, iArr[i3], false), 50331648);
                int s2 = l8c.s(l8c.v0(null, iArr[i3], false), 822083583);
                Typeface typeface = cn.a;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, cn.M(86.0f), new int[]{s2, s}, new float[]{0.3f, 1.0f}, Shader.TileMode.CLAMP);
                a91Var.v = radialGradient;
                Matrix matrix = new Matrix();
                a91Var.w = matrix;
                radialGradient.setLocalMatrix(matrix);
                a91Var.q.setShader(a91Var.v);
                i3++;
            } else {
                return;
            }
        }
    }

    public static void a(Canvas canvas, jp jpVar, float f, float f2, float f3, float f4) {
        if (f4 <= 0.0f) {
            return;
        }
        jpVar.C = (int) (f4 * 255.0f);
        jpVar.setBounds(0, 0, 0, 0);
        canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        jpVar.draw(canvas);
        canvas.restore();
        jpVar.h();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c91.dispatchDraw(android.graphics.Canvas):void");
    }

    @Override
    public final boolean dispatchTouchEvent(android.view.MotionEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c91.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void e(long r30, boolean r32, defpackage.b91... r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c91.e(long, boolean, b91[]):void");
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W = true;
        int i = 0;
        while (true) {
            a91[] a91VarArr = this.w;
            if (i < a91VarArr.length) {
                a91 a91Var = a91VarArr[i];
                if (a91Var.b == null) {
                    boolean z = this.e;
                    int[] iArr = this.f;
                    if (z) {
                        a91Var.b = r0c.d(iArr[i], cn.M(16.0f), cn.M(16.0f), -1);
                    } else {
                        a91Var.b = BitmapFactory.decodeResource(getContext().getResources(), iArr[i]);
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
            a91[] a91VarArr = this.w;
            if (i < a91VarArr.length) {
                Bitmap bitmap = a91VarArr[i].b;
                if (bitmap != null) {
                    bitmap.recycle();
                    a91VarArr[i].b = null;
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
        int M = cn.M(b());
        int M2 = cn.M(172.0f);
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
        seb sebVar = this.U;
        if (sebVar != null) {
            sebVar.a.set(0.0f, 0.0f, cn.M(140.0f), cn.M(140.0f));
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
            a91[] a91VarArr = this.w;
            if (i2 < a91VarArr.length) {
                if (i == i2 && a91VarArr[i2].d <= 0.0f) {
                    i = -1;
                }
                a91 a91Var = a91VarArr[i2];
                if (i == i2) {
                    z = true;
                } else {
                    z = false;
                }
                a91Var.n = z;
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
            this.H.setColor(l8c.v0(null, l8c.c6, false));
            try {
                jp jpVar = this.Q;
                if (jpVar != null) {
                    jpVar.u(l8c.v0(null, l8c.A6, false));
                }
                jp jpVar2 = this.R;
                if (jpVar2 != null) {
                    jpVar2.u(l8c.v0(null, l8c.s6, false));
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
            invalidate();
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
