package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
public abstract class tnb extends View implements r28 {
    public int H;
    public ValueAnimator I;
    public fa1 J;
    public float K;
    public ValueAnimator L;
    public RectF a;
    public kf5[] b;
    public float[] c;
    public float[] d;
    public float[] e;
    public float f;
    public ImageReceiver h;
    public Long n;
    public jp r;
    public jp s;
    public CharSequence w;
    public TextPaint x;
    public StaticLayout y;

    public final long a() {
        if (this.b == null) {
            return 0L;
        }
        long j = 0;
        for (int i = 0; i < this.b.length; i++) {
            long f = this.J.f(i);
            kf5 kf5Var = this.b[i];
            if (kf5Var != null && (kf5Var.b || f > 0)) {
                if (f <= 0) {
                    f = kf5Var.d;
                }
                j += f;
            }
        }
        return j;
    }

    public abstract void b();

    public final void c(boolean z) {
        boolean z2;
        kf5[] kf5VarArr = this.b;
        if (kf5VarArr == null) {
            return;
        }
        long j = 0;
        for (int i = 0; i < kf5VarArr.length; i++) {
            long f = this.J.f(i);
            kf5 kf5Var = kf5VarArr[i];
            if (kf5Var != null && (kf5Var.b || f > 0)) {
                if (f <= 0) {
                    f = kf5Var.d;
                }
                j += f;
            }
        }
        this.H = 0;
        float f2 = 0.0f;
        float f3 = 0.0f;
        for (int i2 = 0; i2 < kf5VarArr.length; i2++) {
            long f4 = this.J.f(i2);
            kf5 kf5Var2 = kf5VarArr[i2];
            if (kf5Var2 != null && (kf5Var2.b || f4 > 0)) {
                this.H++;
            }
            if (kf5Var2 != null && ((z2 = kf5Var2.b) || f4 > 0)) {
                int i3 = (f4 > 0L ? 1 : (f4 == 0L ? 0 : -1));
                if (i3 <= 0) {
                    f4 = kf5Var2.d;
                }
                float f5 = ((float) f4) / ((float) j);
                if (f5 < 0.02777f) {
                    f5 = 0.02777f;
                }
                f2 += f5;
                if (f5 > f3 && (z2 || i3 > 0)) {
                    f3 = f5;
                }
                this.d[i2] = f5;
            } else {
                this.d[i2] = 0.0f;
            }
        }
        if (f2 > 1.0f) {
            float f6 = 1.0f / f2;
            for (int i4 = 0; i4 < kf5VarArr.length; i4++) {
                if (kf5VarArr[i4] != null) {
                    float[] fArr = this.d;
                    fArr[i4] = fArr[i4] * f6;
                }
            }
        }
        if (!z) {
            System.arraycopy(this.d, 0, this.c, 0, kf5VarArr.length);
            return;
        }
        System.arraycopy(this.c, 0, this.e, 0, kf5VarArr.length);
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.I.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new snb(this, kf5VarArr, (byte) 0));
        this.I.addListener(new rhb(kf5VarArr, (byte) 4));
        this.I.setDuration(450L);
        this.I.setInterpolator(new kg4((byte) 1));
        this.I.start();
    }

    public final long d() {
        String str;
        long a = a();
        String str2 = " ";
        String[] split = cn.j0(a, false, false).split(" ");
        if (split.length > 1) {
            jp jpVar = this.r;
            int i = (a > 0L ? 1 : (a == 0L ? 0 : -1));
            if (i == 0) {
                str = " ";
            } else {
                str = split[0];
            }
            jpVar.t(str, true, false);
            jp jpVar2 = this.s;
            if (i != 0) {
                str2 = split[1];
            }
            jpVar2.t(str2, true, false);
        }
        return a;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.r4) {
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ImageReceiver imageReceiver = this.h;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
        v28.e().b(this, v28.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageReceiver imageReceiver = this.h;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
        v28.e().n(this, v28.r4);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        float f2;
        int i2;
        float f3;
        float f4;
        int i3;
        jp jpVar = this.s;
        ImageReceiver imageReceiver = this.h;
        jp jpVar2 = this.r;
        RectF rectF = this.a;
        if (this.b != null) {
            float f5 = 1.0f;
            float f6 = 0.0f;
            if (imageReceiver != null) {
                canvas.save();
                if (isPressed()) {
                    float f7 = this.K;
                    if (f7 != 1.0f) {
                        float min = (Math.min(40.0f, 1000.0f / cn.r) / 100.0f) + f7;
                        this.K = min;
                        this.K = Utilities.i(min, 1.0f, 0.0f);
                        invalidate();
                    }
                }
                float z = pl4.z(1.0f, this.K, 0.15f, 0.85f);
                canvas.scale(z, z, imageReceiver.q(), imageReceiver.r());
            }
            int i4 = this.H;
            float f8 = this.f;
            if (i4 > 1) {
                if (f8 > 0.0f) {
                    float f9 = (float) (f8 - 0.04d);
                    this.f = f9;
                    if (f9 < 0.0f) {
                        this.f = 0.0f;
                    }
                }
            } else if (f8 < 1.0f) {
                float f10 = (float) (f8 + 0.04d);
                this.f = f10;
                if (f10 > 1.0f) {
                    this.f = 1.0f;
                }
            }
            boolean z2 = false;
            float f11 = 0.0f;
            int i5 = 0;
            while (true) {
                kf5[] kf5VarArr = this.b;
                i = 255;
                f = 10.0f;
                f2 = f6;
                if (i5 >= kf5VarArr.length) {
                    break;
                }
                kf5 kf5Var = kf5VarArr[i5];
                if (kf5Var != null) {
                    float f12 = this.c[i5];
                    if (f12 != f2) {
                        if (kf5Var.c) {
                            float z3 = pl4.z(1.0f, this.f, 10.0f, f12 * (-360.0f));
                            if (z3 > f2) {
                                z3 = f2;
                            }
                            ((Paint) kf5Var.e).setColor(d7c.v0(null, kf5Var.a, z2));
                            ((Paint) this.b[i5].e).setAlpha(255);
                            double width = rectF.width() / 2.0f;
                            i3 = i5;
                            if (Math.abs((float) (z3 * ((3.141592653589793d * width) / 180.0d))) <= 1.0f) {
                                double d = (-90.0f) - (360.0f * f11);
                                canvas.drawPoint(rectF.centerX() + ((float) (Math.cos(Math.toRadians(d)) * width)), rectF.centerY() + ((float) (Math.sin(Math.toRadians(d)) * width)), (Paint) this.b[i3].e);
                            } else {
                                ((Paint) this.b[i3].e).setStyle(Paint.Style.STROKE);
                                canvas.drawArc(rectF, (-90.0f) - (360.0f * f11), z3, false, (Paint) this.b[i3].e);
                            }
                        } else {
                            i3 = i5;
                        }
                        f11 += f12;
                        i5 = i3 + 1;
                        f6 = f2;
                        z2 = false;
                    }
                }
                i3 = i5;
                i5 = i3 + 1;
                f6 = f2;
                z2 = false;
            }
            float f13 = f2;
            int i6 = 0;
            while (true) {
                kf5[] kf5VarArr2 = this.b;
                if (i6 >= kf5VarArr2.length) {
                    break;
                }
                kf5 kf5Var2 = kf5VarArr2[i6];
                if (kf5Var2 != null) {
                    float f14 = this.c[i6];
                    if (f14 != f2) {
                        if (!kf5Var2.c) {
                            float z4 = pl4.z(f5, this.f, f, f14 * (-360.0f));
                            if (z4 > f2) {
                                z4 = f2;
                            }
                            ((Paint) kf5Var2.e).setColor(d7c.v0(null, kf5Var2.a, false));
                            ((Paint) this.b[i6].e).setAlpha(i);
                            double width2 = rectF.width() / 2.0f;
                            f4 = f5;
                            if (Math.abs((float) (z4 * ((width2 * 3.141592653589793d) / 180.0d))) <= f4) {
                                double d2 = (-90.0f) - (f13 * 360.0f);
                                RectF rectF2 = rectF;
                                canvas.drawPoint(rectF.centerX() + ((float) (Math.cos(Math.toRadians(d2)) * width2)), rectF2.centerY() + ((float) (Math.sin(Math.toRadians(d2)) * width2)), (Paint) this.b[i6].e);
                                rectF = rectF2;
                                f3 = 10.0f;
                                i2 = 255;
                            } else {
                                ((Paint) this.b[i6].e).setStyle(Paint.Style.STROKE);
                                rectF = rectF;
                                f3 = 10.0f;
                                i2 = 255;
                                canvas.drawArc(rectF, (-90.0f) - (f13 * 360.0f), z4, false, (Paint) this.b[i6].e);
                            }
                        } else {
                            i2 = i;
                            f3 = f;
                            f4 = f5;
                        }
                        f13 += f14;
                        i6++;
                        f = f3;
                        i = i2;
                        f5 = f4;
                    }
                }
                i2 = i;
                f3 = f;
                f4 = f5;
                i6++;
                f = f3;
                i = i2;
                f5 = f4;
            }
            if (imageReceiver != null) {
                imageReceiver.g(canvas);
                canvas.restore();
            }
            if (jpVar2 != null) {
                int i7 = d7c.d5;
                jpVar2.u(d7c.v0(null, i7, false));
                jpVar.u(d7c.v0(null, i7, false));
                if (this.n != null) {
                    float c = jpVar.c() + jpVar2.c() + cn.M(4.0f);
                    float width3 = (getWidth() - c) / 2.0f;
                    jpVar2.setBounds(0, cn.M(115.0f), (int) (jpVar2.c() + width3), cn.M(145.0f));
                    jpVar.setBounds((int) ((width3 + c) - jpVar.c()), cn.M(118.0f), getWidth(), cn.M(148.0f));
                }
                jpVar2.draw(canvas);
                jpVar.draw(canvas);
            }
            if (this.y != null) {
                canvas.save();
                hd9.m(this.y.getHeight() - cn.M(13.0f), 2.0f, cn.M(148.0f), cn.M(30.0f), canvas);
                this.x.setColor(d7c.v0(null, d7c.d5, false));
                this.y.draw(canvas);
                canvas.restore();
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        CharSequence charSequence = this.w;
        ImageReceiver imageReceiver = this.h;
        RectF rectF = this.a;
        jp jpVar = this.s;
        jp jpVar2 = this.r;
        Long l = this.n;
        if (l != null) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(166.0f), 1073741824));
            i3 = k09.E(110.0f, View.MeasureSpec.getSize(i), 2);
            rectF.set(cn.M(3.0f) + i3, cn.M(3.0f), cn.M(107.0f) + i3, cn.M(107.0f));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(cn.M(110.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(110.0f), 1073741824));
            rectF.set(cn.M(3.0f), cn.M(3.0f), cn.M(107.0f), cn.M(107.0f));
            i3 = 0;
        }
        k93 k93Var = k93.h;
        jpVar2.n(0.18f, 300L, k93Var);
        jpVar2.w(cn.M(24.0f));
        jpVar2.x(cn.o());
        jpVar.n(0.18f, 300L, k93Var);
        if (l != null) {
            jpVar.w(cn.M(16.0f));
            jpVar2.b = 5;
            jpVar.b = 3;
        } else {
            jpVar.w(cn.M(13.0f));
            int textSize = (int) jpVar2.a.getTextSize();
            int textSize2 = (int) jpVar.a.getTextSize();
            int M = ((cn.M(110.0f) - textSize) - textSize2) / 2;
            int i4 = textSize + M;
            jpVar2.setBounds(0, M, getMeasuredWidth(), i4);
            jpVar.setBounds(0, cn.M(2.0f) + i4, getMeasuredWidth(), cn.M(2.0f) + i4 + textSize2);
            jpVar2.b = 17;
            jpVar.b = 17;
        }
        if (charSequence != null) {
            TextPaint textPaint = this.x;
            if (textPaint == null) {
                textPaint = new TextPaint(1);
                this.x = textPaint;
            }
            textPaint.setTextSize(cn.M(13.0f));
            int size = View.MeasureSpec.getSize(i) - cn.M(60.0f);
            TextPaint textPaint2 = this.x;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            this.y = fjb.d(charSequence, textPaint2, false, size, 1);
        }
        if (imageReceiver != null) {
            imageReceiver.h0(cn.M(10.0f) + i3, cn.M(10.0f), cn.M(90.0f), cn.M(90.0f));
            imageReceiver.p0(cn.M(45.0f));
        }
        d();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        Long l;
        ImageReceiver imageReceiver = this.h;
        if (imageReceiver != null && (l = this.n) != null && l.longValue() != Long.MAX_VALUE && motionEvent.getX() > imageReceiver.O0 && motionEvent.getX() <= imageReceiver.v() && motionEvent.getY() > imageReceiver.P0 && motionEvent.getY() <= imageReceiver.w()) {
            z = true;
        } else {
            z = false;
        }
        if (motionEvent.getAction() == 0) {
            if (z) {
                setPressed(true);
                return true;
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (z && motionEvent.getAction() != 3) {
                cn.h3(new gab(this, (byte) 18), 80L);
            }
            setPressed(false);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCacheModel(fa1 fa1Var) {
        this.J = fa1Var;
    }

    @Override
    public void setPressed(boolean z) {
        ValueAnimator valueAnimator;
        if (isPressed() != z) {
            super.setPressed(z);
            invalidate();
            if (z && (valueAnimator = this.L) != null) {
                valueAnimator.removeAllListeners();
                this.L.cancel();
            }
            if (!z) {
                float f = this.K;
                if (f != 0.0f) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                    this.L = ofFloat;
                    ofFloat.addUpdateListener(new nfa(this, (byte) 27));
                    this.L.addListener(new rhb(this, (byte) 5));
                    y50.p(2.0f, this.L);
                    this.L.setDuration(350L);
                    this.L.start();
                }
            }
        }
    }
}
