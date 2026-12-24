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
public abstract class i71 extends View implements h0c {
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
    public final io N;
    public final io O;
    public final io P;
    public final io Q;
    public u6b R;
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
        int i = p0c.Uj;
        int i2 = p0c.Qj;
        int i3 = p0c.Rj;
        int i4 = p0c.Yj;
        int i5 = p0c.Vj;
        int i6 = p0c.Sj;
        int i7 = p0c.Wj;
        int i8 = p0c.Zj;
        int i9 = p0c.Tj;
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
        a73 a73Var = a73.h;
        this.n = new gn(750L, this, a73Var);
        this.r = false;
        this.s = new gn(650L, this, a73Var);
        this.x = new float[2];
        this.y = new RectF();
        Paint paint = new Paint(1);
        this.E = paint;
        this.G = new Path();
        Paint paint2 = new Paint(1);
        this.H = paint2;
        Paint paint3 = new Paint(1);
        this.I = paint3;
        io ioVar = new io(false, true, true);
        this.N = ioVar;
        io ioVar2 = new io(false, true, true);
        this.O = ioVar2;
        io ioVar3 = new io(false, true, true);
        this.P = ioVar3;
        io ioVar4 = new io(false, true, true);
        this.Q = ioVar4;
        this.S = true;
        this.U = -1;
        setLayerType(2, null);
        this.f = iArr2;
        this.d = i2;
        this.e = i2 == 0;
        this.w = new g71[i];
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(p0c.v0(null, p0c.c6, false));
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
        ioVar.n(0.2f, 450L, a73Var);
        ioVar.B = 0.6f;
        ioVar.u(p0c.v0(null, p0c.A6, false));
        ioVar.x(bm.o());
        ioVar.w(bm.M(32.0f));
        ioVar.b = 17;
        ioVar2.n(0.6f, 450L, a73Var);
        ioVar2.B = 0.6f;
        ioVar2.u(p0c.v0(null, p0c.s6, false));
        ioVar2.w(bm.M(12.0f));
        ioVar2.b = 17;
        ioVar3.n(0.2f, 450L, a73Var);
        ioVar3.B = 0.6f;
        ioVar3.a.setShader(linearGradient2);
        ioVar3.x(bm.o());
        ioVar3.w(bm.M(32.0f));
        ioVar3.b = 17;
        ioVar4.n(0.6f, 450L, a73Var);
        ioVar4.B = 0.6f;
        ioVar4.a.setShader(linearGradient2);
        ioVar4.x(bm.o());
        ioVar4.w(bm.M(12.0f));
        ioVar4.b = 17;
        int i3 = 0;
        while (true) {
            g71[] g71VarArr = this.w;
            if (i3 < g71VarArr.length) {
                g71 g71Var = new g71(this);
                g71VarArr[i3] = g71Var;
                int s = p0c.s(p0c.v0(null, iArr[i3], false), 50331648);
                int s2 = p0c.s(p0c.v0(null, iArr[i3], false), 822083583);
                Typeface typeface = bm.a;
                RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, bm.M(86.0f), new int[]{s2, s}, new float[]{0.3f, 1.0f}, Shader.TileMode.CLAMP);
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

    public static void a(Canvas canvas, io ioVar, float f, float f2, float f3, float f4) {
        if (f4 <= 0.0f) {
            return;
        }
        ioVar.C = (int) (f4 * 255.0f);
        ioVar.setBounds(0, 0, 0, 0);
        canvas.save();
        canvas.translate(f, f2);
        canvas.scale(f3, f3);
        ioVar.draw(canvas);
        canvas.restore();
        ioVar.h();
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
                        g71Var.b = usb.d(iArr[i], bm.M(16.0f), bm.M(16.0f), -1);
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
        u6b u6bVar = this.R;
        if (u6bVar != null) {
            u6bVar.a.set(0.0f, 0.0f, bm.M(140.0f), bm.M(140.0f));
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
            this.E.setColor(p0c.v0(null, p0c.c6, false));
            try {
                io ioVar = this.N;
                if (ioVar != null) {
                    ioVar.u(p0c.v0(null, p0c.A6, false));
                }
                io ioVar2 = this.O;
                if (ioVar2 != null) {
                    ioVar2.u(p0c.v0(null, p0c.s6, false));
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
            invalidate();
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
