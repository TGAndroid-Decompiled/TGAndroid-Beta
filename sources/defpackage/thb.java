package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.messenger.Utilities;
public abstract class thb extends View {
    public LinearGradient H;
    public final Matrix I;
    public boolean J;
    public final Drawable K;
    public final jo L;
    public final jo M;
    public final mq2[] N;
    public final Paint O;
    public final y2c P;
    public final hn Q;
    public final hn R;
    public boolean S;
    public long T;
    public final RectF U;
    public final RectF V;
    public final RectF W;
    public final f6c a;
    public final RectF a0;
    public final Paint b;
    private final Path b0;
    public final Paint c;
    private final Path c0;
    public final Paint d;
    private final Path d0;
    public final Paint e;
    public final RectF e0;
    public final Paint f;
    private final Path f0;
    public float g0;
    public final qhb h;
    public float h0;
    public int[] i0;
    public final fo0 j0;
    public float k0;
    public float l0;
    public long m0;
    public final qhb n;
    public int n0;
    public boolean o0;
    public ValueAnimator p0;
    public int r;
    public int s;
    public ValueAnimator w;
    public int x;
    public int y;

    public thb(Context context, f6c f6cVar) {
        super(context);
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new Paint(1);
        this.h = new qhb(0, 300);
        this.n = new qhb(2, 30);
        this.r = -1135603;
        this.s = -404714;
        this.x = -1135603;
        this.y = -404714;
        this.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{this.r, this.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.I = new Matrix();
        this.J = true;
        jo joVar = new jo(false, true, true);
        this.L = joVar;
        jo joVar2 = new jo(false, true, true);
        this.M = joVar2;
        this.N = new mq2[1];
        Paint paint = new Paint(1);
        this.O = paint;
        this.P = new y2c(on6.M0(2131744561, null), 14.0f, cm.q1("fonts/rcondensedbold.ttf"));
        i83 i83Var = i83.h;
        this.Q = new hn(this, 0L, 320L, i83Var);
        this.R = new hn(this, 0L, 320L, i83Var);
        this.T = -1L;
        this.U = new RectF();
        this.V = new RectF();
        this.W = new RectF();
        this.a0 = new RectF();
        this.b0 = new Path();
        this.c0 = new Path();
        this.d0 = new Path();
        this.e0 = new RectF();
        this.f0 = new Path();
        this.g0 = 0.0f;
        this.j0 = new fo0(320L, this, i83Var);
        this.a = f6cVar;
        Drawable e = y40.e(context, 2131232321);
        this.K = e;
        e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        joVar.u(-1);
        joVar.x(cm.q1("fonts/num.otf"));
        joVar.w(cm.M(21.0f));
        joVar.setCallback(this);
        Point point = cm.q;
        joVar.N = point.x;
        joVar.b = 17;
        joVar2.u(-570425345);
        joVar2.w(cm.M(11.0f));
        joVar2.setCallback(this);
        joVar2.N = point.x;
        joVar2.b = 17;
        paint.setColor(j6c.u0(j6c.b5, f6cVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cm.M(1.0f));
    }

    public final void a(float f) {
        ValueAnimator valueAnimator = this.p0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.g0, f);
        this.p0 = ofFloat;
        ofFloat.addUpdateListener(new vha(this, (byte) 20));
        int value = getValue();
        this.p0.addListener(new tn4(this, f, value));
        this.p0.setDuration(320L);
        this.p0.setInterpolator(i83.h);
        this.p0.start();
        if (c(f) != value) {
            e(c(f));
        }
        jo joVar = this.L;
        joVar.a();
        joVar.t(fhb.h1(false, on6.E(c(f), ','), this.N), true, true);
    }

    public final float b(int i) {
        int i2;
        int i3 = 1;
        while (true) {
            int[] iArr = this.i0;
            if (i3 < iArr.length) {
                if (i <= iArr[i3]) {
                    int i4 = i3 - 1;
                    int i5 = iArr[i4];
                    return (i4 + ((i - i5) / (i2 - i5))) / (iArr.length - 1);
                }
                i3++;
            } else {
                return 1.0f;
            }
        }
    }

    public final int c(float f) {
        int i;
        if (f <= 0.0f) {
            return this.i0[0];
        }
        int i2 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        int[] iArr = this.i0;
        if (i2 >= 0) {
            return iArr[iArr.length - 1];
        }
        float length = f * (iArr.length - 1);
        int i3 = (int) length;
        float f2 = length - i3;
        float f3 = iArr[i3];
        int i4 = i3 + 1;
        if (i4 < iArr.length) {
            i3 = i4;
        }
        return Math.round((f2 * (iArr[i3] - i)) + f3);
    }

    public boolean d(float f) {
        return false;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        int i;
        Path.Direction direction;
        RectF rectF;
        Paint paint2;
        float f;
        int i2;
        float f2;
        float f3;
        boolean z;
        boolean z2;
        float f4;
        boolean z3;
        boolean z4;
        float f5;
        Canvas canvas2 = canvas;
        super.dispatchDraw(canvas);
        Matrix matrix = this.I;
        matrix.reset();
        RectF rectF2 = this.U;
        matrix.postTranslate(rectF2.left, 0.0f);
        matrix.postScale(rectF2.width() / 255.0f, 1.0f);
        this.H.setLocalMatrix(matrix);
        LinearGradient linearGradient = this.H;
        Paint paint3 = this.c;
        paint3.setShader(linearGradient);
        int f6 = lq2.f(this.g0, this.r, this.s);
        this.b0.rewind();
        Path.Direction direction2 = Path.Direction.CW;
        this.b0.addRoundRect(rectF2, cm.M(12.0f), cm.M(12.0f), direction2);
        int p1 = j6c.p1(0.15f, this.r);
        Paint paint4 = this.b;
        paint4.setColor(p1);
        canvas2.drawPath(this.b0, paint4);
        RectF rectF3 = this.V;
        rectF3.set(rectF2);
        float b = b(getValue());
        rectF3.right = cm.U1(rectF3.left + cm.M(24.0f), rectF3.right, b);
        this.c0.rewind();
        this.c0.addRoundRect(rectF3, cm.M(12.0f), cm.M(12.0f), direction2);
        qhb qhbVar = this.h;
        qhbVar.g(rectF2);
        float f7 = this.g0;
        qhbVar.h = (f7 * 15.0f) + 1.0f;
        qhbVar.j = (int) (qhbVar.b.size() * ((f7 * 0.85f) + 0.15f));
        qhbVar.d();
        canvas2.save();
        canvas2.clipPath(this.b0);
        qhbVar.a(canvas2, f6);
        long j = this.T;
        int i3 = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
        hn hnVar = this.R;
        hn hnVar2 = this.Q;
        y2c y2cVar = this.P;
        Paint paint5 = this.O;
        if (i3 != 0 && b((int) j) < 1.0f && b((int) this.T) > 0.0f) {
            float l = (Utilities.l(b((int) this.T)) * (rectF2.width() - cm.M(24.0f))) + rectF2.left + cm.M(12.0f);
            if (Math.abs((rectF3.right - cm.M(10.0f)) - l) < cm.M(14.0f)) {
                z3 = true;
            } else {
                z3 = false;
            }
            float d = hnVar2.d(z3);
            int M = cm.M(9.0f);
            int M2 = cm.M(16.0f);
            paint = paint4;
            if (Math.abs((rectF3.right - cm.M(10.0f)) - l) < cm.M(12.0f)) {
                z4 = true;
            } else {
                z4 = false;
            }
            float X1 = cm.X1(hnVar.d(z4), M, M2);
            if (y2cVar.c + l + (cm.M(16.0f) << 1) > rectF2.right) {
                f5 = (l - X1) - y2cVar.c;
            } else {
                f5 = X1 + l;
            }
            float f8 = f5;
            paint5.setStrokeWidth(cm.M(1.0f));
            paint5.setColor(j6c.p1(0.6f, f6));
            f = b;
            i = f6;
            rectF = rectF3;
            canvas.drawLine(l, cm.U1(rectF2.top, rectF2.centerY(), d), l, cm.U1(rectF2.bottom, rectF2.centerY(), d), paint5);
            direction = direction2;
            paint2 = paint5;
            this.P.c(f8, rectF2.centerY(), 0.6f, i, canvas);
            canvas2 = canvas;
        } else {
            paint = paint4;
            i = f6;
            direction = direction2;
            rectF = rectF3;
            paint2 = paint5;
            f = b;
        }
        canvas2.drawPath(this.c0, paint3);
        canvas2.clipPath(this.c0);
        qhbVar.a(canvas2, -1);
        long j2 = this.T;
        if (j2 != -1 && b((int) j2) < 1.0f && b((int) this.T) > 0.0f) {
            float M3 = rectF2.left + cm.M(12.0f) + (Utilities.l(b((int) this.T)) * (rectF2.width() - cm.M(24.0f)));
            if (Math.abs((rectF.right - cm.M(10.0f)) - M3) < cm.M(14.0f)) {
                z = true;
            } else {
                z = false;
            }
            float d2 = hnVar2.d(z);
            int M4 = cm.M(9.0f);
            int M5 = cm.M(16.0f);
            if (Math.abs((rectF.right - cm.M(10.0f)) - M3) < cm.M(12.0f)) {
                z2 = true;
            } else {
                z2 = false;
            }
            float X12 = cm.X1(hnVar.d(z2), M4, M5);
            if (y2cVar.c + M3 + (cm.M(16.0f) << 1) > rectF2.right) {
                f4 = (M3 - X12) - y2cVar.c;
            } else {
                f4 = X12 + M3;
            }
            float f9 = f4;
            paint2.setStrokeWidth(cm.M(1.0f));
            paint2.setColor(j6c.p1(0.4f, j6c.u0(j6c.b5, this.a)));
            i2 = i;
            canvas2.drawLine(M3, cm.U1(rectF2.top, rectF2.centerY(), d2), M3, cm.U1(rectF2.bottom, rectF2.centerY(), d2), paint2);
            this.P.c(f9, rectF2.centerY(), 0.75f, -1, canvas);
            canvas2 = canvas;
        } else {
            i2 = i;
        }
        canvas2.restore();
        invalidate();
        if (this.S) {
            float height = rectF2.right - (rectF2.height() / 2.0f);
            float centerY = rectF2.centerY();
            int f10 = lq2.f(0.5f, paint.getColor(), this.s);
            Paint paint6 = this.d;
            paint6.setColor(f10);
            this.d0.rewind();
            f2 = 0.5f;
            Path.Direction direction3 = direction;
            f3 = 0.15f;
            this.d0.addRoundRect(height - cm.M(1.0f), centerY - cm.M(6.0f), height + cm.M(1.0f), centerY + cm.M(6.0f), cm.M(1.0f), cm.M(1.0f), direction3);
            this.d0.addRoundRect(height - cm.M(6.0f), centerY - cm.M(1.0f), height + cm.M(6.0f), centerY + cm.M(1.0f), cm.M(1.0f), cm.M(1.0f), direction3);
            canvas2.drawPath(this.d0, paint6);
        } else {
            f2 = 0.5f;
            f3 = 0.15f;
        }
        float M6 = (rectF.right - cm.M(16.0f)) - cm.M(4.0f);
        float centerY2 = rectF.centerY() - (cm.M(16.0f) / 2.0f);
        float M7 = rectF.right - cm.M(4.0f);
        float M8 = (cm.M(16.0f) / 2.0f) + rectF.centerY();
        RectF rectF4 = this.W;
        rectF4.set(M6, centerY2, M7, M8);
        canvas2.drawRoundRect(rectF4, cm.M(12.0f), cm.M(12.0f), this.e);
        float M9 = cm.M(9.0f) / rectF2.width();
        float U1 = cm.U1(cm.U1(rectF4.left, rectF4.right, f), cm.U1(rectF4.left + cm.M(9.0f), rectF4.right - cm.M(9.0f), f), Math.min(Utilities.l(f / M9), Utilities.l((1.0f - f) / M9)));
        jo joVar = this.M;
        float c = joVar.c() + cm.M(20.0f);
        jo joVar2 = this.L;
        float max = Math.max(c, joVar2.c() + cm.M(50.0f));
        float i4 = Utilities.i(U1 - (max / 2.0f), (rectF2.right - max) - cm.M(4.0f), rectF2.left + cm.M(4.0f));
        float M10 = rectF2.top - cm.M(21.0f);
        float M11 = rectF2.top - cm.M(21.0f);
        RectF rectF5 = this.e0;
        rectF5.set(i4, M10 - cm.M(44.0f), max + i4, M11);
        float height2 = rectF5.height();
        float f11 = height2 / 2.0f;
        float i5 = Utilities.i(U1, rectF5.right, rectF5.left);
        float i6 = Utilities.i(i5 - cm.M(9.0f), rectF5.right, rectF5.left);
        float i7 = Utilities.i(cm.M(9.0f) + i5, rectF5.right, rectF5.left);
        float f12 = f3;
        float i8 = Utilities.i(this.g0 - this.h0, 1.0f, -1.0f) * 60.0f;
        float M12 = rectF5.bottom + cm.M(8.0f);
        this.f0.rewind();
        float f13 = rectF5.left;
        float f14 = rectF5.top;
        RectF rectF6 = this.a0;
        rectF6.set(f13, f14, f13 + height2, f14 + height2);
        this.f0.arcTo(rectF6, -180.0f, 90.0f);
        float f15 = rectF5.right;
        float f16 = rectF5.top;
        rectF6.set(f15 - height2, f16, f15, f16 + height2);
        this.f0.arcTo(rectF6, -90.0f, 90.0f);
        float f17 = rectF5.right;
        float f18 = rectF5.bottom;
        rectF6.set(f17 - height2, f18 - height2, f17, f18);
        this.f0.arcTo(rectF6, 0.0f, (float) Utilities.h(((Math.acos(Utilities.l((i7 - rectF6.centerX()) / f11)) * 0.8500000238418579d) / 3.141592653589793d) * 180.0d, 90.0d));
        float f19 = 0.7f * height2;
        if (i6 < rectF5.right - f19) {
            this.f0.lineTo(i7, rectF5.bottom);
            this.f0.lineTo(i5 + 2.0f, rectF5.bottom + cm.M(8.0f));
        }
        this.f0.lineTo(i5, rectF5.bottom + cm.M(8.0f) + 1.0f);
        if (i7 > rectF5.left + f19) {
            this.f0.lineTo(i5 - 2.0f, rectF5.bottom + cm.M(8.0f));
            this.f0.lineTo(i6, rectF5.bottom);
        }
        float f20 = rectF5.left;
        float f21 = rectF5.bottom;
        rectF6.set(f20, f21 - height2, f20 + height2, f21);
        float h = ((float) Utilities.h(((Math.acos(Utilities.l((i6 - rectF6.left) / f11)) * 0.8500000238418579d) / 3.141592653589793d) * 180.0d, 90.0d)) + 90.0f;
        this.f0.arcTo(rectF6, h, 180.0f - h);
        this.f0.lineTo(rectF5.left, rectF5.bottom);
        this.f0.close();
        RectF rectF7 = cm.P;
        rectF7.set(rectF5);
        rectF7.inset(-cm.M(12.0f), -cm.M(12.0f));
        qhb qhbVar2 = this.n;
        qhbVar2.g(rectF7);
        qhbVar2.h = (this.g0 * 15.0f) + 1.0f;
        qhbVar2.d();
        canvas2.save();
        qhbVar2.a(canvas2, i2);
        canvas2.restore();
        canvas2.save();
        canvas2.rotate(i8, i5, M12);
        if (Math.abs(this.g0 - this.h0) > 0.001f) {
            this.h0 = cm.U1(this.h0, this.g0, 0.1f);
            invalidate();
        }
        LinearGradient linearGradient2 = this.H;
        Paint paint7 = this.f;
        paint7.setShader(linearGradient2);
        canvas2.drawPath(this.f0, paint7);
        canvas2.save();
        canvas2.clipPath(this.f0);
        canvas2.rotate(-i8, i5, M12);
        qhbVar2.a(canvas2, -1);
        canvas2.restore();
        canvas2.save();
        fo0 fo0Var = this.j0;
        float f22 = 1.0f - (fo0Var.e * f12);
        canvas2.scale(f22, f22, rectF5.centerX(), rectF5.top - (rectF5.height() * f2));
        Drawable drawable = this.K;
        drawable.setBounds((int) ((rectF5.centerX() - (joVar2.c() / 2.0f)) + cm.M(-12.0f)), (int) (rectF5.centerY() - cm.M(10.0f)), (int) ((rectF5.centerX() - (joVar2.c() / 2.0f)) + cm.M(8.0f)), (int) (rectF5.centerY() + cm.M(10.0f)));
        if (this.J) {
            drawable.draw(canvas2);
        }
        joVar2.o(rectF5.left + cm.M(24.0f), rectF5.top, rectF5.right, rectF5.bottom);
        joVar2.draw(canvas2);
        canvas2.restore();
        joVar.o(rectF5.left, rectF5.top + cm.M(10.0f), rectF5.right, rectF5.bottom + cm.M(10.0f));
        joVar.C = (int) (fo0Var.e * 255.0f);
        joVar.draw(canvas2);
        canvas2.restore();
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.k0 = motionEvent.getX();
            this.l0 = motionEvent.getY();
            this.n0 = motionEvent.getPointerId(0);
            this.m0 = System.currentTimeMillis();
            this.o0 = false;
            return true;
        }
        if (motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.n0) {
            float x = motionEvent.getX() - this.k0;
            float y = motionEvent.getY() - this.l0;
            if (!this.o0 && Math.abs(x) > Math.abs(y * 1.5f) && Math.abs(x) > cm.e) {
                getParent().requestDisallowInterceptTouchEvent(true);
                this.o0 = true;
                ValueAnimator valueAnimator = this.p0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
            }
            if (this.o0) {
                int value = getValue();
                this.g0 = Utilities.l((x / (getWidth() * 1.0f)) + this.g0);
                if (getValue() != value) {
                    e(getValue());
                    jo joVar = this.L;
                    joVar.a();
                    joVar.t(fhb.h1(false, on6.E(getValue(), ','), this.N), true, true);
                }
                this.k0 = motionEvent.getX();
                return true;
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (!this.o0 && motionEvent.getPointerId(0) == this.n0 && cff.a(this.k0, this.l0, motionEvent.getX(), motionEvent.getY()) < cm.e && ((float) (System.currentTimeMillis() - this.m0)) <= ViewConfiguration.getTapTimeout() * 1.5f) {
                float x2 = motionEvent.getX();
                motionEvent.getY();
                if (!d(x2)) {
                    float x3 = motionEvent.getX();
                    RectF rectF = this.U;
                    float l = Utilities.l((x3 - rectF.left) / rectF.width());
                    long j = this.T;
                    if (j > 0 && Math.abs(b((int) j) - l) < 0.035f) {
                        l = Utilities.l(b((int) this.T));
                    }
                    a(l);
                }
            }
            this.o0 = false;
            return true;
        }
        return true;
    }

    public abstract void e(int i);

    public final void f(int i, int i2, boolean z) {
        if (this.x == i && this.y == i2) {
            return;
        }
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.w = null;
        }
        if (z) {
            int i3 = this.r;
            int i4 = this.s;
            this.x = i;
            this.y = i2;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.w = ofFloat;
            ofFloat.addUpdateListener(new vk5(this, i3, i, i4, i2, (byte) 2));
            this.w.addListener(new shb(this, i3, i, i4, i2));
            this.w.setInterpolator(i83.h);
            this.w.setDuration(420L);
            this.w.start();
            return;
        }
        this.x = i;
        this.r = i;
        this.y = i2;
        this.s = i2;
        this.H = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{this.r, this.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        invalidate();
    }

    public final void g(String str) {
        this.j0.a(!TextUtils.isEmpty(str), true);
        jo joVar = this.M;
        joVar.a();
        joVar.t(str, true, true);
    }

    public float getProgress() {
        return this.g0;
    }

    public int getValue() {
        return c(this.g0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(220.0f));
        int measuredWidth = getMeasuredWidth();
        getMeasuredHeight();
        int M = cm.M(14.0f);
        int M2 = cm.M(135.0f);
        this.U.set(M, M2, measuredWidth - M, cm.M(24.0f) + M2);
        this.c.setColor(-1069811);
        this.e.setColor(-1);
    }

    public void setStarsTop(long j) {
        this.T = j;
        invalidate();
    }

    public void setTopText(String str) {
        this.P.p(str);
    }

    public void setValue(int i) {
        float b = b(i);
        this.g0 = b;
        this.h0 = b;
        jo joVar = this.L;
        joVar.a();
        joVar.t(fhb.h1(false, on6.E(getValue(), ','), this.N), true, true);
    }

    public void setValueAnimated(int i) {
        if (i == getValue()) {
            return;
        }
        a(b(i));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.L && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
