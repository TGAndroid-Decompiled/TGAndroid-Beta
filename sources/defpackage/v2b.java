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
public abstract class v2b extends View {
    public LinearGradient E;
    public final Matrix F;
    public boolean G;
    public final Drawable H;
    public final io I;
    public final io J;
    public final do2[] K;
    public final Paint L;
    public final qnb M;
    public final mn N;
    public final mn O;
    public boolean P;
    public long Q;
    public final RectF R;
    public final RectF S;
    public final RectF T;
    public final RectF U;
    private final Path V;
    private final Path W;
    public final wqb a;
    private final Path a0;
    public final Paint b;
    public final RectF b0;
    public final Paint c;
    private final Path c0;
    public final Paint d;
    public float d0;
    public final Paint e;
    public float e0;
    public final Paint f;
    public int[] f0;
    public final fn0 g0;
    public final s2b h;
    public float h0;
    public float i0;
    public long j0;
    public int k0;
    public boolean l0;
    public ValueAnimator m0;
    public final s2b n;
    public int r;
    public int s;
    public ValueAnimator w;
    public int x;
    public int y;

    public v2b(Context context, wqb wqbVar) {
        super(context);
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Paint(1);
        this.f = new Paint(1);
        this.h = new s2b(0, 300);
        this.n = new s2b(2, 30);
        this.r = -1135603;
        this.s = -404714;
        this.x = -1135603;
        this.y = -404714;
        this.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{this.r, this.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.F = new Matrix();
        this.G = true;
        io ioVar = new io(false, true, true);
        this.I = ioVar;
        io ioVar2 = new io(false, true, true);
        this.J = ioVar2;
        this.K = new do2[1];
        Paint paint = new Paint(1);
        this.L = paint;
        this.M = new qnb(nd6.M0(2131744662, null), 14.0f, hm.n1("fonts/rcondensedbold.ttf"));
        r53 r53Var = r53.h;
        this.N = new mn(this, 0L, 320L, r53Var);
        this.O = new mn(this, 0L, 320L, r53Var);
        this.Q = -1L;
        this.R = new RectF();
        this.S = new RectF();
        this.T = new RectF();
        this.U = new RectF();
        this.V = new Path();
        this.W = new Path();
        this.a0 = new Path();
        this.b0 = new RectF();
        this.c0 = new Path();
        this.d0 = 0.0f;
        this.g0 = new fn0(320L, this, r53Var);
        this.a = wqbVar;
        Drawable e = b10.e(context, 2131232313);
        this.H = e;
        e.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ioVar.u(-1);
        ioVar.x(hm.n1("fonts/num.otf"));
        ioVar.w(hm.L(21.0f));
        ioVar.setCallback(this);
        Point point = hm.q;
        ioVar.N = point.x;
        ioVar.b = 17;
        ioVar2.u(-570425345);
        ioVar2.w(hm.L(11.0f));
        ioVar2.setCallback(this);
        ioVar2.N = point.x;
        ioVar2.b = 17;
        paint.setColor(brb.v0(brb.h5, wqbVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(hm.L(1.0f));
    }

    public final void a(float f) {
        ValueAnimator valueAnimator = this.m0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.d0, f);
        this.m0 = ofFloat;
        ofFloat.addUpdateListener(new pia(this, (byte) 10));
        int value = getValue();
        this.m0.addListener(new hh4(this, f, value));
        this.m0.setDuration(320L);
        this.m0.setInterpolator(r53.h);
        this.m0.start();
        if (c(f) != value) {
            e(c(f));
        }
        io ioVar = this.I;
        ioVar.a();
        ioVar.t(h2b.Z0(false, nd6.E(c(f), ','), this.K), true, true);
    }

    public final float b(int i) {
        int i2;
        int i3 = 1;
        while (true) {
            int[] iArr = this.f0;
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
            return this.f0[0];
        }
        int i2 = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        int[] iArr = this.f0;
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
        Matrix matrix = this.F;
        matrix.reset();
        RectF rectF2 = this.R;
        matrix.postTranslate(rectF2.left, 0.0f);
        matrix.postScale(rectF2.width() / 255.0f, 1.0f);
        this.E.setLocalMatrix(matrix);
        LinearGradient linearGradient = this.E;
        Paint paint3 = this.c;
        paint3.setShader(linearGradient);
        int f6 = co2.f(this.d0, this.r, this.s);
        this.V.rewind();
        Path.Direction direction2 = Path.Direction.CW;
        this.V.addRoundRect(rectF2, hm.L(12.0f), hm.L(12.0f), direction2);
        int p1 = brb.p1(0.15f, this.r);
        Paint paint4 = this.b;
        paint4.setColor(p1);
        canvas2.drawPath(this.V, paint4);
        RectF rectF3 = this.S;
        rectF3.set(rectF2);
        float b = b(getValue());
        rectF3.right = hm.R1(rectF3.left + hm.L(24.0f), rectF3.right, b);
        this.W.rewind();
        this.W.addRoundRect(rectF3, hm.L(12.0f), hm.L(12.0f), direction2);
        s2b s2bVar = this.h;
        s2bVar.g(rectF2);
        float f7 = this.d0;
        s2bVar.h = (f7 * 15.0f) + 1.0f;
        s2bVar.j = (int) (s2bVar.b.size() * ((f7 * 0.85f) + 0.15f));
        s2bVar.d();
        canvas2.save();
        canvas2.clipPath(this.V);
        s2bVar.a(canvas2, f6);
        long j = this.Q;
        int i3 = (j > (-1L) ? 1 : (j == (-1L) ? 0 : -1));
        mn mnVar = this.O;
        mn mnVar2 = this.N;
        qnb qnbVar = this.M;
        Paint paint5 = this.L;
        if (i3 != 0 && b((int) j) < 1.0f && b((int) this.Q) > 0.0f) {
            float l = (Utilities.l(b((int) this.Q)) * (rectF2.width() - hm.L(24.0f))) + rectF2.left + hm.L(12.0f);
            if (Math.abs((rectF3.right - hm.L(10.0f)) - l) < hm.L(14.0f)) {
                z3 = true;
            } else {
                z3 = false;
            }
            float d = mnVar2.d(z3);
            int L = hm.L(9.0f);
            int L2 = hm.L(16.0f);
            paint = paint4;
            if (Math.abs((rectF3.right - hm.L(10.0f)) - l) < hm.L(12.0f)) {
                z4 = true;
            } else {
                z4 = false;
            }
            float U1 = hm.U1(mnVar.d(z4), L, L2);
            if (qnbVar.c + l + (hm.L(16.0f) << 1) > rectF2.right) {
                f5 = (l - U1) - qnbVar.c;
            } else {
                f5 = U1 + l;
            }
            float f8 = f5;
            paint5.setStrokeWidth(hm.L(1.0f));
            paint5.setColor(brb.p1(0.6f, f6));
            f = b;
            i = f6;
            rectF = rectF3;
            canvas.drawLine(l, hm.R1(rectF2.top, rectF2.centerY(), d), l, hm.R1(rectF2.bottom, rectF2.centerY(), d), paint5);
            direction = direction2;
            paint2 = paint5;
            this.M.c(f8, rectF2.centerY(), 0.6f, i, canvas);
            canvas2 = canvas;
        } else {
            paint = paint4;
            i = f6;
            direction = direction2;
            rectF = rectF3;
            paint2 = paint5;
            f = b;
        }
        canvas2.drawPath(this.W, paint3);
        canvas2.clipPath(this.W);
        s2bVar.a(canvas2, -1);
        long j2 = this.Q;
        if (j2 != -1 && b((int) j2) < 1.0f && b((int) this.Q) > 0.0f) {
            float L3 = rectF2.left + hm.L(12.0f) + (Utilities.l(b((int) this.Q)) * (rectF2.width() - hm.L(24.0f)));
            if (Math.abs((rectF.right - hm.L(10.0f)) - L3) < hm.L(14.0f)) {
                z = true;
            } else {
                z = false;
            }
            float d2 = mnVar2.d(z);
            int L4 = hm.L(9.0f);
            int L5 = hm.L(16.0f);
            if (Math.abs((rectF.right - hm.L(10.0f)) - L3) < hm.L(12.0f)) {
                z2 = true;
            } else {
                z2 = false;
            }
            float U12 = hm.U1(mnVar.d(z2), L4, L5);
            if (qnbVar.c + L3 + (hm.L(16.0f) << 1) > rectF2.right) {
                f4 = (L3 - U12) - qnbVar.c;
            } else {
                f4 = U12 + L3;
            }
            float f9 = f4;
            paint2.setStrokeWidth(hm.L(1.0f));
            paint2.setColor(brb.p1(0.4f, brb.v0(brb.h5, this.a)));
            i2 = i;
            canvas2.drawLine(L3, hm.R1(rectF2.top, rectF2.centerY(), d2), L3, hm.R1(rectF2.bottom, rectF2.centerY(), d2), paint2);
            this.M.c(f9, rectF2.centerY(), 0.75f, -1, canvas);
            canvas2 = canvas;
        } else {
            i2 = i;
        }
        canvas2.restore();
        invalidate();
        if (this.P) {
            float height = rectF2.right - (rectF2.height() / 2.0f);
            float centerY = rectF2.centerY();
            int f10 = co2.f(0.5f, paint.getColor(), this.s);
            Paint paint6 = this.d;
            paint6.setColor(f10);
            this.a0.rewind();
            f2 = 0.5f;
            Path.Direction direction3 = direction;
            f3 = 0.15f;
            this.a0.addRoundRect(height - hm.L(1.0f), centerY - hm.L(6.0f), height + hm.L(1.0f), centerY + hm.L(6.0f), hm.L(1.0f), hm.L(1.0f), direction3);
            this.a0.addRoundRect(height - hm.L(6.0f), centerY - hm.L(1.0f), height + hm.L(6.0f), centerY + hm.L(1.0f), hm.L(1.0f), hm.L(1.0f), direction3);
            canvas2.drawPath(this.a0, paint6);
        } else {
            f2 = 0.5f;
            f3 = 0.15f;
        }
        float L6 = (rectF.right - hm.L(16.0f)) - hm.L(4.0f);
        float centerY2 = rectF.centerY() - (hm.L(16.0f) / 2.0f);
        float L7 = rectF.right - hm.L(4.0f);
        float L8 = (hm.L(16.0f) / 2.0f) + rectF.centerY();
        RectF rectF4 = this.T;
        rectF4.set(L6, centerY2, L7, L8);
        canvas2.drawRoundRect(rectF4, hm.L(12.0f), hm.L(12.0f), this.e);
        float L9 = hm.L(9.0f) / rectF2.width();
        float R1 = hm.R1(hm.R1(rectF4.left, rectF4.right, f), hm.R1(rectF4.left + hm.L(9.0f), rectF4.right - hm.L(9.0f), f), Math.min(Utilities.l(f / L9), Utilities.l((1.0f - f) / L9)));
        io ioVar = this.J;
        float c = ioVar.c() + hm.L(20.0f);
        io ioVar2 = this.I;
        float max = Math.max(c, ioVar2.c() + hm.L(50.0f));
        float i4 = Utilities.i(R1 - (max / 2.0f), (rectF2.right - max) - hm.L(4.0f), rectF2.left + hm.L(4.0f));
        float L10 = rectF2.top - hm.L(21.0f);
        float L11 = rectF2.top - hm.L(21.0f);
        RectF rectF5 = this.b0;
        rectF5.set(i4, L10 - hm.L(44.0f), max + i4, L11);
        float height2 = rectF5.height();
        float f11 = height2 / 2.0f;
        float i5 = Utilities.i(R1, rectF5.right, rectF5.left);
        float i6 = Utilities.i(i5 - hm.L(9.0f), rectF5.right, rectF5.left);
        float i7 = Utilities.i(hm.L(9.0f) + i5, rectF5.right, rectF5.left);
        float f12 = f3;
        float i8 = Utilities.i(this.d0 - this.e0, 1.0f, -1.0f) * 60.0f;
        float L12 = rectF5.bottom + hm.L(8.0f);
        this.c0.rewind();
        float f13 = rectF5.left;
        float f14 = rectF5.top;
        RectF rectF6 = this.U;
        rectF6.set(f13, f14, f13 + height2, f14 + height2);
        this.c0.arcTo(rectF6, -180.0f, 90.0f);
        float f15 = rectF5.right;
        float f16 = rectF5.top;
        rectF6.set(f15 - height2, f16, f15, f16 + height2);
        this.c0.arcTo(rectF6, -90.0f, 90.0f);
        float f17 = rectF5.right;
        float f18 = rectF5.bottom;
        rectF6.set(f17 - height2, f18 - height2, f17, f18);
        this.c0.arcTo(rectF6, 0.0f, (float) Utilities.h(((Math.acos(Utilities.l((i7 - rectF6.centerX()) / f11)) * 0.8500000238418579d) / 3.141592653589793d) * 180.0d, 90.0d));
        float f19 = 0.7f * height2;
        if (i6 < rectF5.right - f19) {
            this.c0.lineTo(i7, rectF5.bottom);
            this.c0.lineTo(i5 + 2.0f, rectF5.bottom + hm.L(8.0f));
        }
        this.c0.lineTo(i5, rectF5.bottom + hm.L(8.0f) + 1.0f);
        if (i7 > rectF5.left + f19) {
            this.c0.lineTo(i5 - 2.0f, rectF5.bottom + hm.L(8.0f));
            this.c0.lineTo(i6, rectF5.bottom);
        }
        float f20 = rectF5.left;
        float f21 = rectF5.bottom;
        rectF6.set(f20, f21 - height2, f20 + height2, f21);
        float h = ((float) Utilities.h(((Math.acos(Utilities.l((i6 - rectF6.left) / f11)) * 0.8500000238418579d) / 3.141592653589793d) * 180.0d, 90.0d)) + 90.0f;
        this.c0.arcTo(rectF6, h, 180.0f - h);
        this.c0.lineTo(rectF5.left, rectF5.bottom);
        this.c0.close();
        RectF rectF7 = hm.P;
        rectF7.set(rectF5);
        rectF7.inset(-hm.L(12.0f), -hm.L(12.0f));
        s2b s2bVar2 = this.n;
        s2bVar2.g(rectF7);
        s2bVar2.h = (this.d0 * 15.0f) + 1.0f;
        s2bVar2.d();
        canvas2.save();
        s2bVar2.a(canvas2, i2);
        canvas2.restore();
        canvas2.save();
        canvas2.rotate(i8, i5, L12);
        if (Math.abs(this.d0 - this.e0) > 0.001f) {
            this.e0 = hm.R1(this.e0, this.d0, 0.1f);
            invalidate();
        }
        LinearGradient linearGradient2 = this.E;
        Paint paint7 = this.f;
        paint7.setShader(linearGradient2);
        canvas2.drawPath(this.c0, paint7);
        canvas2.save();
        canvas2.clipPath(this.c0);
        canvas2.rotate(-i8, i5, L12);
        s2bVar2.a(canvas2, -1);
        canvas2.restore();
        canvas2.save();
        fn0 fn0Var = this.g0;
        float f22 = 1.0f - (fn0Var.e * f12);
        canvas2.scale(f22, f22, rectF5.centerX(), rectF5.top - (rectF5.height() * f2));
        Drawable drawable = this.H;
        drawable.setBounds((int) ((rectF5.centerX() - (ioVar2.c() / 2.0f)) + hm.L(-12.0f)), (int) (rectF5.centerY() - hm.L(10.0f)), (int) ((rectF5.centerX() - (ioVar2.c() / 2.0f)) + hm.L(8.0f)), (int) (rectF5.centerY() + hm.L(10.0f)));
        if (this.G) {
            drawable.draw(canvas2);
        }
        ioVar2.o(rectF5.left + hm.L(24.0f), rectF5.top, rectF5.right, rectF5.bottom);
        ioVar2.draw(canvas2);
        canvas2.restore();
        ioVar.o(rectF5.left, rectF5.top + hm.L(10.0f), rectF5.right, rectF5.bottom + hm.L(10.0f));
        ioVar.C = (int) (fn0Var.e * 255.0f);
        ioVar.draw(canvas2);
        canvas2.restore();
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.h0 = motionEvent.getX();
            this.i0 = motionEvent.getY();
            this.k0 = motionEvent.getPointerId(0);
            this.j0 = System.currentTimeMillis();
            this.l0 = false;
            return true;
        }
        if (motionEvent.getAction() == 2 && motionEvent.getPointerId(0) == this.k0) {
            float x = motionEvent.getX() - this.h0;
            float y = motionEvent.getY() - this.i0;
            if (!this.l0 && Math.abs(x) > Math.abs(y * 1.5f) && Math.abs(x) > hm.e) {
                getParent().requestDisallowInterceptTouchEvent(true);
                this.l0 = true;
                ValueAnimator valueAnimator = this.m0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
            }
            if (this.l0) {
                int value = getValue();
                this.d0 = Utilities.l((x / (getWidth() * 1.0f)) + this.d0);
                if (getValue() != value) {
                    e(getValue());
                    io ioVar = this.I;
                    ioVar.a();
                    ioVar.t(h2b.Z0(false, nd6.E(getValue(), ','), this.K), true, true);
                }
                this.h0 = motionEvent.getX();
                return true;
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (!this.l0 && motionEvent.getPointerId(0) == this.k0 && nwe.a(this.h0, this.i0, motionEvent.getX(), motionEvent.getY()) < hm.e && ((float) (System.currentTimeMillis() - this.j0)) <= ViewConfiguration.getTapTimeout() * 1.5f) {
                float x2 = motionEvent.getX();
                motionEvent.getY();
                if (!d(x2)) {
                    float x3 = motionEvent.getX();
                    RectF rectF = this.R;
                    float l = Utilities.l((x3 - rectF.left) / rectF.width());
                    long j = this.Q;
                    if (j > 0 && Math.abs(b((int) j) - l) < 0.035f) {
                        l = Utilities.l(b((int) this.Q));
                    }
                    a(l);
                }
            }
            this.l0 = false;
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
            ofFloat.addUpdateListener(new hb5(this, i3, i, i4, i2, (byte) 2));
            this.w.addListener(new u2b(this, i3, i, i4, i2));
            this.w.setInterpolator(r53.h);
            this.w.setDuration(420L);
            this.w.start();
            return;
        }
        this.x = i;
        this.r = i;
        this.y = i2;
        this.s = i2;
        this.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{this.r, this.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        invalidate();
    }

    public final void g(String str) {
        this.g0.a(!TextUtils.isEmpty(str), true);
        io ioVar = this.J;
        ioVar.a();
        ioVar.t(str, true, true);
    }

    public float getProgress() {
        return this.d0;
    }

    public int getValue() {
        return c(this.d0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), hm.L(220.0f));
        int measuredWidth = getMeasuredWidth();
        getMeasuredHeight();
        int L = hm.L(14.0f);
        int L2 = hm.L(135.0f);
        this.R.set(L, L2, measuredWidth - L, hm.L(24.0f) + L2);
        this.c.setColor(-1069811);
        this.e.setColor(-1);
    }

    public void setStarsTop(long j) {
        this.Q = j;
        invalidate();
    }

    public void setTopText(String str) {
        this.M.p(str);
    }

    public void setValue(int i) {
        float b = b(i);
        this.d0 = b;
        this.e0 = b;
        io ioVar = this.I;
        ioVar.a();
        ioVar.t(h2b.Z0(false, nd6.E(getValue(), ','), this.K), true, true);
    }

    public void setValueAnimated(int i) {
        if (i == getValue()) {
            return;
        }
        a(b(i));
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.I && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
