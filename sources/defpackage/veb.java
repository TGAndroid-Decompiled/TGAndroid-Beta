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
public abstract class veb extends View implements ax7 {
    public int H;
    public ValueAnimator I;
    public x81 J;
    public float K;
    public ValueAnimator L;
    public RectF a;
    public eb5[] b;
    public float[] c;
    public float[] d;
    public float[] e;
    public float f;
    public ImageReceiver h;
    public Long n;
    public uo r;
    public uo s;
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
            eb5 eb5Var = this.b[i];
            if (eb5Var != null && (eb5Var.b || f > 0)) {
                if (f <= 0) {
                    f = eb5Var.d;
                }
                j += f;
            }
        }
        return j;
    }

    public abstract void b();

    public final void c(boolean z) {
        boolean z2;
        eb5[] eb5VarArr = this.b;
        if (eb5VarArr == null) {
            return;
        }
        long j = 0;
        for (int i = 0; i < eb5VarArr.length; i++) {
            long f = this.J.f(i);
            eb5 eb5Var = eb5VarArr[i];
            if (eb5Var != null && (eb5Var.b || f > 0)) {
                if (f <= 0) {
                    f = eb5Var.d;
                }
                j += f;
            }
        }
        this.H = 0;
        float f2 = 0.0f;
        float f3 = 0.0f;
        for (int i2 = 0; i2 < eb5VarArr.length; i2++) {
            long f4 = this.J.f(i2);
            eb5 eb5Var2 = eb5VarArr[i2];
            if (eb5Var2 != null && (eb5Var2.b || f4 > 0)) {
                this.H++;
            }
            if (eb5Var2 != null && ((z2 = eb5Var2.b) || f4 > 0)) {
                int i3 = (f4 > 0L ? 1 : (f4 == 0L ? 0 : -1));
                if (i3 <= 0) {
                    f4 = eb5Var2.d;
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
            for (int i4 = 0; i4 < eb5VarArr.length; i4++) {
                if (eb5VarArr[i4] != null) {
                    float[] fArr = this.d;
                    fArr[i4] = fArr[i4] * f6;
                }
            }
        }
        if (!z) {
            System.arraycopy(this.d, 0, this.c, 0, eb5VarArr.length);
            return;
        }
        System.arraycopy(this.c, 0, this.e, 0, eb5VarArr.length);
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.I.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new ueb(this, eb5VarArr, (byte) 0));
        this.I.addListener(new eza(eb5VarArr, (byte) 6));
        this.I.setDuration(450L);
        this.I.setInterpolator(new qc4((byte) 1));
        this.I.start();
    }

    public final long d() {
        String str;
        long a = a();
        String str2 = " ";
        String[] split = nm.j0(a, false, false).split(" ");
        if (split.length > 1) {
            uo uoVar = this.r;
            int i = (a > 0L ? 1 : (a == 0L ? 0 : -1));
            if (i == 0) {
                str = " ";
            } else {
                str = split[0];
            }
            uoVar.t(str, true, false);
            uo uoVar2 = this.s;
            if (i != 0) {
                str2 = split[1];
            }
            uoVar2.t(str2, true, false);
        }
        return a;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.r4) {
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
        ex7.e().b(this, ex7.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageReceiver imageReceiver = this.h;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
        ex7.e().n(this, ex7.r4);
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
        uo uoVar = this.s;
        ImageReceiver imageReceiver = this.h;
        uo uoVar2 = this.r;
        RectF rectF = this.a;
        if (this.b != null) {
            float f5 = 1.0f;
            float f6 = 0.0f;
            if (imageReceiver != null) {
                canvas.save();
                if (isPressed()) {
                    float f7 = this.K;
                    if (f7 != 1.0f) {
                        float min = (Math.min(40.0f, 1000.0f / nm.r) / 100.0f) + f7;
                        this.K = min;
                        this.K = Utilities.i(min, 1.0f, 0.0f);
                        invalidate();
                    }
                }
                float z = sh4.z(1.0f, this.K, 0.15f, 0.85f);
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
                eb5[] eb5VarArr = this.b;
                i = 255;
                f = 10.0f;
                f2 = f6;
                if (i5 >= eb5VarArr.length) {
                    break;
                }
                eb5 eb5Var = eb5VarArr[i5];
                if (eb5Var != null) {
                    float f12 = this.c[i5];
                    if (f12 != f2) {
                        if (eb5Var.c) {
                            float z3 = sh4.z(1.0f, this.f, 10.0f, f12 * (-360.0f));
                            if (z3 > f2) {
                                z3 = f2;
                            }
                            ((Paint) eb5Var.e).setColor(yle.v0(null, eb5Var.a, z2));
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
                eb5[] eb5VarArr2 = this.b;
                if (i6 >= eb5VarArr2.length) {
                    break;
                }
                eb5 eb5Var2 = eb5VarArr2[i6];
                if (eb5Var2 != null) {
                    float f14 = this.c[i6];
                    if (f14 != f2) {
                        if (!eb5Var2.c) {
                            float z4 = sh4.z(f5, this.f, f, f14 * (-360.0f));
                            if (z4 > f2) {
                                z4 = f2;
                            }
                            ((Paint) eb5Var2.e).setColor(yle.v0(null, eb5Var2.a, false));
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
            if (uoVar2 != null) {
                int i7 = yle.d5;
                uoVar2.u(yle.v0(null, i7, false));
                uoVar.u(yle.v0(null, i7, false));
                if (this.n != null) {
                    float c = uoVar.c() + uoVar2.c() + nm.M(4.0f);
                    float width3 = (getWidth() - c) / 2.0f;
                    uoVar2.setBounds(0, nm.M(115.0f), (int) (uoVar2.c() + width3), nm.M(145.0f));
                    uoVar.setBounds((int) ((width3 + c) - uoVar.c()), nm.M(118.0f), getWidth(), nm.M(148.0f));
                }
                uoVar2.draw(canvas);
                uoVar.draw(canvas);
            }
            if (this.y != null) {
                canvas.save();
                y69.m(this.y.getHeight() - nm.M(13.0f), 2.0f, nm.M(148.0f), nm.M(30.0f), canvas);
                this.x.setColor(yle.v0(null, yle.d5, false));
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
        uo uoVar = this.s;
        uo uoVar2 = this.r;
        Long l = this.n;
        if (l != null) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(166.0f), 1073741824));
            i3 = nu8.E(110.0f, View.MeasureSpec.getSize(i), 2);
            rectF.set(nm.M(3.0f) + i3, nm.M(3.0f), nm.M(107.0f) + i3, nm.M(107.0f));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(nm.M(110.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(110.0f), 1073741824));
            rectF.set(nm.M(3.0f), nm.M(3.0f), nm.M(107.0f), nm.M(107.0f));
            i3 = 0;
        }
        i63 i63Var = i63.h;
        uoVar2.n(0.18f, 300L, i63Var);
        uoVar2.w(nm.M(24.0f));
        uoVar2.x(nm.o());
        uoVar.n(0.18f, 300L, i63Var);
        if (l != null) {
            uoVar.w(nm.M(16.0f));
            uoVar2.b = 5;
            uoVar.b = 3;
        } else {
            uoVar.w(nm.M(13.0f));
            int textSize = (int) uoVar2.a.getTextSize();
            int textSize2 = (int) uoVar.a.getTextSize();
            int M = ((nm.M(110.0f) - textSize) - textSize2) / 2;
            int i4 = textSize + M;
            uoVar2.setBounds(0, M, getMeasuredWidth(), i4);
            uoVar.setBounds(0, nm.M(2.0f) + i4, getMeasuredWidth(), nm.M(2.0f) + i4 + textSize2);
            uoVar2.b = 17;
            uoVar.b = 17;
        }
        if (charSequence != null) {
            TextPaint textPaint = this.x;
            if (textPaint == null) {
                textPaint = new TextPaint(1);
                this.x = textPaint;
            }
            textPaint.setTextSize(nm.M(13.0f));
            int size = View.MeasureSpec.getSize(i) - nm.M(60.0f);
            TextPaint textPaint2 = this.x;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            this.y = mab.d(charSequence, textPaint2, false, size, 1);
        }
        if (imageReceiver != null) {
            imageReceiver.g0(nm.M(10.0f) + i3, nm.M(10.0f), nm.M(90.0f), nm.M(90.0f));
            imageReceiver.o0(nm.M(45.0f));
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
                nm.i3(new qwa(this, (byte) 21), 80L);
            }
            setPressed(false);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCacheModel(x81 x81Var) {
        this.J = x81Var;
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
                    ofFloat.addUpdateListener(new f8a(this, (byte) 27));
                    this.L.addListener(new eza(this, (byte) 7));
                    h50.p(2.0f, this.L);
                    this.L.setDuration(350L);
                    this.L.start();
                }
            }
        }
    }
}
