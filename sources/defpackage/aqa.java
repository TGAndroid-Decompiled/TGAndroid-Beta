package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.messenger.Utilities;
public class aqa extends View {
    public final io E;
    private final Path F;
    private final Path G;
    private final Path H;
    private final Path I;
    private final Path J;
    public final mn K;
    public final mn L;
    public float M;
    public long N;
    public float O;
    public int P;
    public int Q;
    public final TextPaint R;
    public int S;
    public final byte a;
    public float b;
    public float c;
    public float d;
    public boolean e;
    public final mn f;
    public rfc h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    public final io y;

    public aqa(Context context, int i) {
        super(context);
        this.b = 0.0f;
        this.c = 1.0f;
        r53 r53Var = r53.h;
        this.f = new mn(this, 0L, 320L, r53Var);
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        Paint paint3 = new Paint(1);
        this.s = paint3;
        Paint paint4 = new Paint(1);
        this.w = paint4;
        Paint paint5 = new Paint(1);
        this.x = paint5;
        io ioVar = new io(false, true, true);
        this.y = ioVar;
        this.F = new Path();
        this.G = new Path();
        this.H = new Path();
        this.I = new Path();
        this.J = new Path();
        this.K = new mn(this, 0L, 350L, r53Var);
        this.L = new mn(this, 0L, 350L, r53Var);
        this.R = new TextPaint(1);
        this.a = i;
        ioVar.x(hm.o());
        ioVar.n(0.3f, 40L, r53Var);
        ioVar.setCallback(this);
        ioVar.u(-1);
        Point point = hm.q;
        ioVar.N = point.x;
        if (i == 0) {
            ioVar.w(hm.L(15.0f));
            this.E = null;
            paint2.setColor(-1);
            paint3.setColor(-1);
            paint4.setColor(-1);
            paint5.setColor(-1);
            paint5.setStyle(Paint.Style.STROKE);
            paint5.setStrokeCap(Paint.Cap.ROUND);
        } else {
            ioVar.w(hm.L(14.0f));
            ioVar.b = 5;
            io ioVar2 = new io(false, true, true);
            this.E = ioVar2;
            ioVar2.N = point.x;
            ioVar2.w(hm.L(14.0f));
            ioVar2.x(hm.o());
            ioVar2.n(0.3f, 40L, r53Var);
            ioVar2.setCallback(this);
            ioVar2.u(-1);
            if (i == 1) {
                ioVar2.t(nd6.M0(2131750619, null), true, true);
            } else if (i == 2) {
                ioVar2.t(nd6.M0(2131750620, null), true, true);
            } else if (i == 3) {
                ioVar2.t(nd6.M0(2131742553, null), true, true);
            }
        }
        ioVar.t("", true, true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.XOR));
    }

    public final void a(float f) {
        this.e = true;
        float f2 = this.b;
        this.d = (f - f2) / (this.c - f2);
        d(f);
    }

    public final void b() {
        this.b = 0.0f;
        this.c = 0.9f;
    }

    public final void c(float f) {
        float f2 = this.b;
        float f3 = (f - f2) / (this.c - f2);
        this.d = f3;
        this.f.e(true, f3);
        d(f);
    }

    public final void d(float f) {
        long j;
        String str = Math.round(100.0f * f) + "%";
        io ioVar = this.y;
        if (!TextUtils.equals(ioVar.i, str)) {
            ioVar.a();
            if (this.e) {
                j = 320;
            } else {
                j = 40;
            }
            ioVar.n(0.3f, j, r53.h);
            ioVar.t(str, true, true);
        }
        if (this.a == 1) {
            this.n.setColor(vl4.f(f));
        }
        invalidate();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        super.dispatchDraw(canvas);
        canvas.save();
        RectF rectF = hm.P;
        rectF.set(0.0f, 0.0f, this.P, this.Q);
        this.F.rewind();
        Path path = this.F;
        float f3 = this.O;
        path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        canvas.clipPath(this.F);
        boolean z2 = false;
        if (this.e) {
            f = this.f.e(false, this.d);
        } else {
            f = this.d;
        }
        float f4 = f;
        canvas.saveLayerAlpha(0.0f, 0.0f, this.P, this.Q, 255, 31);
        byte b = this.a;
        io ioVar = this.y;
        if (b == 0) {
            ioVar.setBounds(hm.L(42.0f), -hm.L(1.0f), this.P, this.Q - hm.L(1.0f));
            ioVar.draw(canvas);
            canvas.drawPath(this.G, this.r);
            canvas.drawPath(this.H, this.s);
            float f5 = this.c;
            float f6 = this.b;
            float f7 = f5 - f6;
            if (f7 != 0.0f) {
                f2 = (f7 * this.d) + f6;
            } else {
                f2 = 0.0f;
            }
            double d = f2;
            if (d > 0.25d) {
                z = true;
            } else {
                z = false;
            }
            float d2 = this.K.d(z);
            canvas.save();
            canvas.translate((1.0f - d2) * (-hm.N(0.33f)), 0.0f);
            Paint paint = this.w;
            paint.setAlpha((int) (d2 * 255.0f));
            canvas.drawPath(this.I, paint);
            canvas.restore();
            if (d > 0.5d) {
                z2 = true;
            }
            float d3 = this.L.d(z2);
            canvas.save();
            canvas.translate((1.0f - d3) * (-hm.N(0.66f)), 0.0f);
            Paint paint2 = this.x;
            paint2.setAlpha((int) (d3 * 255.0f));
            canvas.drawPath(this.J, paint2);
            canvas.restore();
        } else {
            int c = (this.P - ((int) ioVar.c())) - hm.L(6.0f);
            int L = this.Q - hm.L(1.0f);
            io ioVar2 = this.E;
            ioVar2.setBounds(hm.L(12.33f), -hm.L(1.0f), c, L);
            ioVar2.draw(canvas);
            ioVar.setBounds(this.P - hm.L(111.0f), -hm.L(1.0f), this.P - hm.L(11.0f), this.Q - hm.L(1.0f));
            ioVar.draw(canvas);
        }
        canvas.save();
        canvas.drawRect(0.0f, 0.0f, this.P * f4, this.Q, this.n);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float f;
        float i;
        boolean z = false;
        if (this.P <= 0) {
            return false;
        }
        float x = motionEvent.getX();
        if (motionEvent.getAction() == 0) {
            this.N = System.currentTimeMillis();
            this.e = false;
        } else if (motionEvent.getAction() == 2 || motionEvent.getAction() == 1) {
            float f2 = this.c;
            float f3 = this.b;
            float f4 = 0.0f;
            if (f2 - f3 != 0.0f) {
                f = te4.A(f2, f3, this.d, f3);
            } else {
                f = 0.0f;
            }
            if (motionEvent.getAction() == 1 && System.currentTimeMillis() - this.N < ViewConfiguration.getTapTimeout()) {
                this.f.e(true, this.d);
                i = x / this.P;
                this.d = i;
                this.e = true;
            } else {
                i = Utilities.i(((x - this.M) / this.P) + this.d, 1.0f, 0.0f);
                this.d = i;
                this.e = false;
                z = true;
            }
            float f5 = this.c;
            float f6 = this.b;
            if (f5 - f6 != 0.0f) {
                f4 = te4.A(f5, f6, i, f6);
            }
            if (z) {
                if ((f4 <= f6 && f > f4) || (f4 >= f5 && f < f4)) {
                    try {
                        performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                } else if (Math.floor(f * 5.0f) != Math.floor(5.0f * f4)) {
                    hm.W3(this);
                }
            }
            d(f4);
            rfc rfcVar = this.h;
            if (rfcVar != null) {
                rfcVar.a(Float.valueOf(f4));
            }
        }
        this.M = x;
        return true;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int L;
        this.O = hm.L(12.0f);
        TextPaint textPaint = this.R;
        textPaint.setTextSize(hm.L(16.0f));
        this.y.w(hm.L(15.0f));
        int i3 = this.S;
        byte b = this.a;
        if (i3 > 0) {
            this.P = i3;
            L = hm.L(48.0f);
            this.Q = L;
        } else if (b == 0) {
            this.P = (int) Math.min(textPaint.measureText(nd6.M0(2131744345, null)) + hm.L(88.0f), View.MeasureSpec.getSize(i));
            L = hm.L(48.0f);
            this.Q = L;
        } else {
            this.P = hm.L(190.0f);
            L = hm.L(44.0f);
            this.Q = L;
        }
        setMeasuredDimension(this.P, L);
        if (b == 0) {
            float L2 = hm.L(25.0f);
            float f = this.Q / 2.0f;
            this.r.setPathEffect(new CornerPathEffect(hm.N(1.33f)));
            this.G.rewind();
            this.G.moveTo(L2 - hm.N(8.66f), f - hm.N(2.9f));
            this.G.lineTo(L2 - hm.N(3.0f), f - hm.N(2.9f));
            this.G.lineTo(L2 - hm.N(3.0f), hm.N(2.9f) + f);
            this.G.lineTo(L2 - hm.N(8.66f), hm.N(2.9f) + f);
            this.G.close();
            this.s.setPathEffect(new CornerPathEffect(hm.N(2.66f)));
            this.H.rewind();
            this.H.moveTo(L2 - hm.N(7.5f), f);
            this.H.lineTo(L2, f - hm.N(7.33f));
            this.H.lineTo(L2, hm.N(7.33f) + f);
            this.H.close();
            this.I.rewind();
            RectF rectF = hm.P;
            rectF.set((L2 - hm.N(0.33f)) - hm.L(4.33f), f - hm.L(4.33f), (L2 - hm.N(0.33f)) + hm.L(4.33f), hm.L(4.33f) + f);
            this.I.arcTo(rectF, -60.0f, 120.0f);
            this.I.close();
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = this.x;
            paint.setStyle(style);
            paint.setStrokeWidth(hm.L(2.0f));
            this.J.rewind();
            rectF.set((L2 - hm.N(0.33f)) - hm.L(8.0f), f - hm.L(8.0f), (L2 - hm.N(0.33f)) + hm.L(8.0f), f + hm.L(8.0f));
            this.J.arcTo(rectF, -70.0f, 140.0f);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.y && drawable != this.E && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
