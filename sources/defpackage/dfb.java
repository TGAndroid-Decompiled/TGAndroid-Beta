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
public abstract class dfb extends View implements qv7 {
    public int E;
    public ValueAnimator F;
    public p81 G;
    public float H;
    public ValueAnimator I;
    public RectF a;
    public r95[] b;
    public float[] c;
    public float[] d;
    public float[] e;
    public float f;
    public ImageReceiver h;
    public Long n;
    public io r;
    public io s;
    public CharSequence w;
    public TextPaint x;
    public StaticLayout y;

    public final long a() {
        if (this.b == null) {
            return 0L;
        }
        long j = 0;
        for (int i = 0; i < this.b.length; i++) {
            long f = this.G.f(i);
            r95 r95Var = this.b[i];
            if (r95Var != null && (r95Var.b || f > 0)) {
                if (f <= 0) {
                    f = r95Var.d;
                }
                j += f;
            }
        }
        return j;
    }

    public abstract void b();

    public final void c(boolean z) {
        boolean z2;
        r95[] r95VarArr = this.b;
        if (r95VarArr == null) {
            return;
        }
        long j = 0;
        for (int i = 0; i < r95VarArr.length; i++) {
            long f = this.G.f(i);
            r95 r95Var = r95VarArr[i];
            if (r95Var != null && (r95Var.b || f > 0)) {
                if (f <= 0) {
                    f = r95Var.d;
                }
                j += f;
            }
        }
        this.E = 0;
        float f2 = 0.0f;
        float f3 = 0.0f;
        for (int i2 = 0; i2 < r95VarArr.length; i2++) {
            long f4 = this.G.f(i2);
            r95 r95Var2 = r95VarArr[i2];
            if (r95Var2 != null && (r95Var2.b || f4 > 0)) {
                this.E++;
            }
            if (r95Var2 != null && ((z2 = r95Var2.b) || f4 > 0)) {
                int i3 = (f4 > 0L ? 1 : (f4 == 0L ? 0 : -1));
                if (i3 <= 0) {
                    f4 = r95Var2.d;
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
            for (int i4 = 0; i4 < r95VarArr.length; i4++) {
                if (r95VarArr[i4] != null) {
                    float[] fArr = this.d;
                    fArr[i4] = fArr[i4] * f6;
                }
            }
        }
        if (!z) {
            System.arraycopy(this.d, 0, this.c, 0, r95VarArr.length);
            return;
        }
        System.arraycopy(this.c, 0, this.e, 0, r95VarArr.length);
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.F.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new cfb(this, r95VarArr, (byte) 0));
        this.F.addListener(new kcb(r95VarArr, (byte) 2));
        this.F.setDuration(450L);
        this.F.setInterpolator(new vb4((byte) 1));
        this.F.start();
    }

    public final long d() {
        String str;
        long a = a();
        String str2 = " ";
        String[] split = bm.j0(a, false, false).split(" ");
        if (split.length > 1) {
            io ioVar = this.r;
            int i = (a > 0L ? 1 : (a == 0L ? 0 : -1));
            if (i == 0) {
                str = " ";
            } else {
                str = split[0];
            }
            ioVar.t(str, true, false);
            io ioVar2 = this.s;
            if (i != 0) {
                str2 = split[1];
            }
            ioVar2.t(str2, true, false);
        }
        return a;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.n4) {
            invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ImageReceiver imageReceiver = this.h;
        if (imageReceiver != null) {
            imageReceiver.I();
        }
        uv7.e().b(this, uv7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageReceiver imageReceiver = this.h;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
        uv7.e().n(this, uv7.n4);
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
        io ioVar = this.s;
        ImageReceiver imageReceiver = this.h;
        io ioVar2 = this.r;
        RectF rectF = this.a;
        if (this.b != null) {
            float f5 = 1.0f;
            float f6 = 0.0f;
            if (imageReceiver != null) {
                canvas.save();
                if (isPressed()) {
                    float f7 = this.H;
                    if (f7 != 1.0f) {
                        float min = (Math.min(40.0f, 1000.0f / bm.r) / 100.0f) + f7;
                        this.H = min;
                        this.H = Utilities.i(min, 1.0f, 0.0f);
                        invalidate();
                    }
                }
                float z = jo4.z(1.0f, this.H, 0.15f, 0.85f);
                canvas.scale(z, z, imageReceiver.r(), imageReceiver.s());
            }
            int i4 = this.E;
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
                r95[] r95VarArr = this.b;
                i = 255;
                f = 10.0f;
                f2 = f6;
                if (i5 >= r95VarArr.length) {
                    break;
                }
                r95 r95Var = r95VarArr[i5];
                if (r95Var != null) {
                    float f12 = this.c[i5];
                    if (f12 != f2) {
                        if (r95Var.c) {
                            float z3 = jo4.z(1.0f, this.f, 10.0f, f12 * (-360.0f));
                            if (z3 > f2) {
                                z3 = f2;
                            }
                            ((Paint) r95Var.e).setColor(gyb.v0(null, r95Var.a, z2));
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
                r95[] r95VarArr2 = this.b;
                if (i6 >= r95VarArr2.length) {
                    break;
                }
                r95 r95Var2 = r95VarArr2[i6];
                if (r95Var2 != null) {
                    float f14 = this.c[i6];
                    if (f14 != f2) {
                        if (!r95Var2.c) {
                            float z4 = jo4.z(f5, this.f, f, f14 * (-360.0f));
                            if (z4 > f2) {
                                z4 = f2;
                            }
                            ((Paint) r95Var2.e).setColor(gyb.v0(null, r95Var2.a, false));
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
                imageReceiver.h(canvas, null);
                canvas.restore();
            }
            if (ioVar2 != null) {
                int i7 = gyb.d5;
                ioVar2.u(gyb.v0(null, i7, false));
                ioVar.u(gyb.v0(null, i7, false));
                if (this.n != null) {
                    float c = ioVar.c() + ioVar2.c() + bm.M(4.0f);
                    float width3 = (getWidth() - c) / 2.0f;
                    ioVar2.setBounds(0, bm.M(115.0f), (int) (ioVar2.c() + width3), bm.M(145.0f));
                    ioVar.setBounds((int) ((width3 + c) - ioVar.c()), bm.M(118.0f), getWidth(), bm.M(148.0f));
                }
                ioVar2.draw(canvas);
                ioVar.draw(canvas);
            }
            if (this.y != null) {
                canvas.save();
                ss9.m(this.y.getHeight() - bm.M(13.0f), 2.0f, bm.M(148.0f), bm.M(30.0f), canvas);
                this.x.setColor(gyb.v0(null, gyb.d5, false));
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
        io ioVar = this.s;
        io ioVar2 = this.r;
        Long l = this.n;
        if (l != null) {
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(166.0f), 1073741824));
            i3 = ft8.E(110.0f, View.MeasureSpec.getSize(i), 2);
            rectF.set(bm.M(3.0f) + i3, bm.M(3.0f), bm.M(107.0f) + i3, bm.M(107.0f));
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(bm.M(110.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(110.0f), 1073741824));
            rectF.set(bm.M(3.0f), bm.M(3.0f), bm.M(107.0f), bm.M(107.0f));
            i3 = 0;
        }
        f73 f73Var = f73.h;
        ioVar2.n(0.18f, 300L, f73Var);
        ioVar2.w(bm.M(24.0f));
        ioVar2.x(bm.o());
        ioVar.n(0.18f, 300L, f73Var);
        if (l != null) {
            ioVar.w(bm.M(16.0f));
            ioVar2.b = 5;
            ioVar.b = 3;
        } else {
            ioVar.w(bm.M(13.0f));
            int textSize = (int) ioVar2.a.getTextSize();
            int textSize2 = (int) ioVar.a.getTextSize();
            int M = ((bm.M(110.0f) - textSize) - textSize2) / 2;
            int i4 = textSize + M;
            ioVar2.setBounds(0, M, getMeasuredWidth(), i4);
            ioVar.setBounds(0, bm.M(2.0f) + i4, getMeasuredWidth(), bm.M(2.0f) + i4 + textSize2);
            ioVar2.b = 17;
            ioVar.b = 17;
        }
        if (charSequence != null) {
            TextPaint textPaint = this.x;
            if (textPaint == null) {
                textPaint = new TextPaint(1);
                this.x = textPaint;
            }
            textPaint.setTextSize(bm.M(13.0f));
            int size = View.MeasureSpec.getSize(i) - bm.M(60.0f);
            TextPaint textPaint2 = this.x;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
            this.y = nab.d(charSequence, textPaint2, false, size, 1);
        }
        if (imageReceiver != null) {
            imageReceiver.i0(bm.M(10.0f) + i3, bm.M(10.0f), bm.M(90.0f), bm.M(90.0f));
            imageReceiver.q0(bm.M(45.0f));
        }
        d();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        Long l;
        ImageReceiver imageReceiver = this.h;
        if (imageReceiver != null && (l = this.n) != null && l.longValue() != Long.MAX_VALUE && motionEvent.getX() > imageReceiver.L0 && motionEvent.getX() <= imageReceiver.w() && motionEvent.getY() > imageReceiver.M0 && motionEvent.getY() <= imageReceiver.x()) {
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
                bm.g3(new g8b(this, (byte) 8), 80L);
            }
            setPressed(false);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCacheModel(p81 p81Var) {
        this.G = p81Var;
    }

    @Override
    public void setPressed(boolean z) {
        ValueAnimator valueAnimator;
        if (isPressed() != z) {
            super.setPressed(z);
            invalidate();
            if (z && (valueAnimator = this.I) != null) {
                valueAnimator.removeAllListeners();
                this.I.cancel();
            }
            if (!z) {
                float f = this.H;
                if (f != 0.0f) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                    this.I = ofFloat;
                    ofFloat.addUpdateListener(new gaa(this, (byte) 24));
                    this.I.addListener(new kcb(this, (byte) 3));
                    o40.p(2.0f, this.I);
                    this.I.setDuration(350L);
                    this.I.start();
                }
            }
        }
    }
}
