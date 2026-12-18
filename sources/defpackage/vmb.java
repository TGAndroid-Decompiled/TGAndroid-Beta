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
public abstract class vmb extends View implements r18 {
    public int H;
    public ValueAnimator I;
    public g91 J;
    public float K;
    public ValueAnimator L;
    public RectF a;
    public fe5[] b;
    public float[] c;
    public float[] d;
    public float[] e;
    public float f;
    public ImageReceiver h;
    public Long n;
    public jo r;
    public jo s;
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
            fe5 fe5Var = this.b[i];
            if (fe5Var != null && (fe5Var.b || f > 0)) {
                if (f <= 0) {
                    f = fe5Var.d;
                }
                j += f;
            }
        }
        return j;
    }

    public abstract void b();

    public final void c(boolean z) {
        boolean z2;
        fe5[] fe5VarArr = this.b;
        if (fe5VarArr == null) {
            return;
        }
        long j = 0;
        for (int i = 0; i < fe5VarArr.length; i++) {
            long f = this.J.f(i);
            fe5 fe5Var = fe5VarArr[i];
            if (fe5Var != null && (fe5Var.b || f > 0)) {
                if (f <= 0) {
                    f = fe5Var.d;
                }
                j += f;
            }
        }
        this.H = 0;
        float f2 = 0.0f;
        float f3 = 0.0f;
        for (int i2 = 0; i2 < fe5VarArr.length; i2++) {
            long f4 = this.J.f(i2);
            fe5 fe5Var2 = fe5VarArr[i2];
            if (fe5Var2 != null && (fe5Var2.b || f4 > 0)) {
                this.H++;
            }
            if (fe5Var2 != null && ((z2 = fe5Var2.b) || f4 > 0)) {
                int i3 = (f4 > 0L ? 1 : (f4 == 0L ? 0 : -1));
                if (i3 <= 0) {
                    f4 = fe5Var2.d;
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
            for (int i4 = 0; i4 < fe5VarArr.length; i4++) {
                if (fe5VarArr[i4] != null) {
                    float[] fArr = this.d;
                    fArr[i4] = fArr[i4] * f6;
                }
            }
        }
        if (!z) {
            System.arraycopy(this.d, 0, this.c, 0, fe5VarArr.length);
            return;
        }
        System.arraycopy(this.c, 0, this.e, 0, fe5VarArr.length);
        ValueAnimator valueAnimator = this.I;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.I.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.I = ofFloat;
        ofFloat.addUpdateListener(new umb(this, fe5VarArr, (byte) 0));
        this.I.addListener(new ckb(fe5VarArr, (byte) 2));
        this.I.setDuration(450L);
        this.I.setInterpolator(new if4((byte) 1));
        this.I.start();
    }

    public final long d() {
        String str;
        long a = a();
        String str2 = " ";
        String[] split = cm.j0(a, false, false).split(" ");
        if (split.length > 1) {
            jo joVar = this.r;
            int i = (a > 0L ? 1 : (a == 0L ? 0 : -1));
            if (i == 0) {
                str = " ";
            } else {
                str = split[0];
            }
            joVar.t(str, true, false);
            jo joVar2 = this.s;
            if (i != 0) {
                str2 = split[1];
            }
            joVar2.t(str2, true, false);
        }
        return a;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.n4) {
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
        v18.e().b(this, v18.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageReceiver imageReceiver = this.h;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
        v18.e().n(this, v18.n4);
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
        jo joVar = this.s;
        ImageReceiver imageReceiver = this.h;
        jo joVar2 = this.r;
        RectF rectF = this.a;
        if (this.b != null) {
            float f5 = 1.0f;
            float f6 = 0.0f;
            if (imageReceiver != null) {
                canvas.save();
                if (isPressed()) {
                    float f7 = this.K;
                    if (f7 != 1.0f) {
                        float min = (Math.min(40.0f, 1000.0f / cm.r) / 100.0f) + f7;
                        this.K = min;
                        this.K = Utilities.i(min, 1.0f, 0.0f);
                        invalidate();
                    }
                }
                float z = nk4.z(1.0f, this.K, 0.15f, 0.85f);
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
                fe5[] fe5VarArr = this.b;
                i = 255;
                f = 10.0f;
                f2 = f6;
                if (i5 >= fe5VarArr.length) {
                    break;
                }
                fe5 fe5Var = fe5VarArr[i5];
                if (fe5Var != null) {
                    float f12 = this.c[i5];
                    if (f12 != f2) {
                        if (fe5Var.c) {
                            float z3 = nk4.z(1.0f, this.f, 10.0f, f12 * (-360.0f));
                            if (z3 > f2) {
                                z3 = f2;
                            }
                            ((Paint) fe5Var.e).setColor(j6c.v0(null, fe5Var.a, z2));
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
                fe5[] fe5VarArr2 = this.b;
                if (i6 >= fe5VarArr2.length) {
                    break;
                }
                fe5 fe5Var2 = fe5VarArr2[i6];
                if (fe5Var2 != null) {
                    float f14 = this.c[i6];
                    if (f14 != f2) {
                        if (!fe5Var2.c) {
                            float z4 = nk4.z(f5, this.f, f, f14 * (-360.0f));
                            if (z4 > f2) {
                                z4 = f2;
                            }
                            ((Paint) fe5Var2.e).setColor(j6c.v0(null, fe5Var2.a, false));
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
            if (joVar2 != null) {
                int i7 = j6c.d5;
                joVar2.u(j6c.v0(null, i7, false));
                joVar.u(j6c.v0(null, i7, false));
                if (this.n != null) {
                    float c = joVar.c() + joVar2.c() + cm.M(4.0f);
                    float width3 = (getWidth() - c) / 2.0f;
                    joVar2.setBounds(0, cm.M(115.0f), (int) (joVar2.c() + width3), cm.M(145.0f));
                    joVar.setBounds((int) ((width3 + c) - joVar.c()), cm.M(118.0f), getWidth(), cm.M(148.0f));
                }
                joVar2.draw(canvas);
                joVar.draw(canvas);
            }
            if (this.y != null) {
                canvas.save();
                le9.n(this.y.getHeight() - cm.M(13.0f), 2.0f, cm.M(148.0f), cm.M(30.0f), canvas);
                this.x.setColor(j6c.v0(null, j6c.d5, false));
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
        jo joVar = this.s;
        jo joVar2 = this.r;
        Long l = this.n;
        if (l != null) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(166.0f), 1073741824));
            i3 = wz8.E(110.0f, View.MeasureSpec.getSize(i), 2);
            rectF.set(cm.M(3.0f) + i3, cm.M(3.0f), cm.M(107.0f) + i3, cm.M(107.0f));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(cm.M(110.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(110.0f), 1073741824));
            rectF.set(cm.M(3.0f), cm.M(3.0f), cm.M(107.0f), cm.M(107.0f));
            i3 = 0;
        }
        i83 i83Var = i83.h;
        joVar2.n(0.18f, 300L, i83Var);
        joVar2.w(cm.M(24.0f));
        joVar2.x(cm.o());
        joVar.n(0.18f, 300L, i83Var);
        if (l != null) {
            joVar.w(cm.M(16.0f));
            joVar2.b = 5;
            joVar.b = 3;
        } else {
            joVar.w(cm.M(13.0f));
            int textSize = (int) joVar2.a.getTextSize();
            int textSize2 = (int) joVar.a.getTextSize();
            int M = ((cm.M(110.0f) - textSize) - textSize2) / 2;
            int i4 = textSize + M;
            joVar2.setBounds(0, M, getMeasuredWidth(), i4);
            joVar.setBounds(0, cm.M(2.0f) + i4, getMeasuredWidth(), cm.M(2.0f) + i4 + textSize2);
            joVar2.b = 17;
            joVar.b = 17;
        }
        if (charSequence != null) {
            TextPaint textPaint = this.x;
            if (textPaint == null) {
                textPaint = new TextPaint(1);
                this.x = textPaint;
            }
            textPaint.setTextSize(cm.M(13.0f));
            int size = View.MeasureSpec.getSize(i) - cm.M(60.0f);
            TextPaint textPaint2 = this.x;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            this.y = gib.d(charSequence, textPaint2, false, size, 1);
        }
        if (imageReceiver != null) {
            imageReceiver.h0(cm.M(10.0f) + i3, cm.M(10.0f), cm.M(90.0f), cm.M(90.0f));
            imageReceiver.p0(cm.M(45.0f));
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
                cm.g3(new ibb(this, (byte) 13), 80L);
            }
            setPressed(false);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCacheModel(g91 g91Var) {
        this.J = g91Var;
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
                    ofFloat.addUpdateListener(new vha(this, (byte) 25));
                    this.L.addListener(new ckb(this, (byte) 3));
                    y40.p(2.0f, this.L);
                    this.L.setDuration(350L);
                    this.L.start();
                }
            }
        }
    }
}
