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
public class t4b extends View {
    public final jo H;
    private final Path I;
    private final Path J;
    private final Path K;
    private final Path L;
    private final Path M;
    public final hn N;
    public final hn O;
    public float P;
    public long Q;
    public float R;
    public int S;
    public int T;
    public final TextPaint U;
    public int V;
    public final byte a;
    public float b;
    public float c;
    public float d;
    public boolean e;
    public final hn f;
    public yvc h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    public final jo y;

    public t4b(Context context, int i) {
        super(context);
        this.b = 0.0f;
        this.c = 1.0f;
        i83 i83Var = i83.h;
        this.f = new hn(this, 0L, 320L, i83Var);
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
        jo joVar = new jo(false, true, true);
        this.y = joVar;
        this.I = new Path();
        this.J = new Path();
        this.K = new Path();
        this.L = new Path();
        this.M = new Path();
        this.N = new hn(this, 0L, 350L, i83Var);
        this.O = new hn(this, 0L, 350L, i83Var);
        this.U = new TextPaint(1);
        this.a = i;
        joVar.x(cm.o());
        joVar.n(0.3f, 40L, i83Var);
        joVar.setCallback(this);
        joVar.u(-1);
        Point point = cm.q;
        joVar.N = point.x;
        if (i == 0) {
            joVar.w(cm.M(15.0f));
            this.H = null;
            paint2.setColor(-1);
            paint3.setColor(-1);
            paint4.setColor(-1);
            paint5.setColor(-1);
            paint5.setStyle(Paint.Style.STROKE);
            paint5.setStrokeCap(Paint.Cap.ROUND);
        } else {
            joVar.w(cm.M(14.0f));
            joVar.b = 5;
            jo joVar2 = new jo(false, true, true);
            this.H = joVar2;
            joVar2.N = point.x;
            joVar2.w(cm.M(14.0f));
            joVar2.x(cm.o());
            joVar2.n(0.3f, 40L, i83Var);
            joVar2.setCallback(this);
            joVar2.u(-1);
            if (i == 1) {
                joVar2.t(on6.M0(2131750645, null), true, true);
            } else if (i == 2) {
                joVar2.t(on6.M0(2131750646, null), true, true);
            } else if (i == 3) {
                joVar2.t(on6.M0(2131742373, null), true, true);
            }
        }
        joVar.t("", true, true);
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
        jo joVar = this.y;
        if (!TextUtils.equals(joVar.i, str)) {
            joVar.a();
            if (this.e) {
                j = 320;
            } else {
                j = 40;
            }
            joVar.n(0.3f, j, i83.h);
            joVar.t(str, true, true);
        }
        if (this.a == 1) {
            this.n.setColor(hs4.f(f));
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
        RectF rectF = cm.P;
        rectF.set(0.0f, 0.0f, this.S, this.T);
        this.I.rewind();
        Path path = this.I;
        float f3 = this.R;
        path.addRoundRect(rectF, f3, f3, Path.Direction.CW);
        canvas.clipPath(this.I);
        boolean z2 = false;
        if (this.e) {
            f = this.f.e(false, this.d);
        } else {
            f = this.d;
        }
        float f4 = f;
        canvas.saveLayerAlpha(0.0f, 0.0f, this.S, this.T, 255, 31);
        byte b = this.a;
        jo joVar = this.y;
        if (b == 0) {
            joVar.setBounds(cm.M(42.0f), -cm.M(1.0f), this.S, this.T - cm.M(1.0f));
            joVar.draw(canvas);
            canvas.drawPath(this.J, this.r);
            canvas.drawPath(this.K, this.s);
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
            float d2 = this.N.d(z);
            canvas.save();
            canvas.translate((1.0f - d2) * (-cm.O(0.33f)), 0.0f);
            Paint paint = this.w;
            paint.setAlpha((int) (d2 * 255.0f));
            canvas.drawPath(this.L, paint);
            canvas.restore();
            if (d > 0.5d) {
                z2 = true;
            }
            float d3 = this.O.d(z2);
            canvas.save();
            canvas.translate((1.0f - d3) * (-cm.O(0.66f)), 0.0f);
            Paint paint2 = this.x;
            paint2.setAlpha((int) (d3 * 255.0f));
            canvas.drawPath(this.M, paint2);
            canvas.restore();
        } else {
            int c = (this.S - ((int) joVar.c())) - cm.M(6.0f);
            int M = this.T - cm.M(1.0f);
            jo joVar2 = this.H;
            joVar2.setBounds(cm.M(12.33f), -cm.M(1.0f), c, M);
            joVar2.draw(canvas);
            joVar.setBounds(this.S - cm.M(111.0f), -cm.M(1.0f), this.S - cm.M(11.0f), this.T - cm.M(1.0f));
            joVar.draw(canvas);
        }
        canvas.save();
        canvas.drawRect(0.0f, 0.0f, this.S * f4, this.T, this.n);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float f;
        float i;
        boolean z = false;
        if (this.S <= 0) {
            return false;
        }
        float x = motionEvent.getX();
        if (motionEvent.getAction() == 0) {
            this.Q = System.currentTimeMillis();
            this.e = false;
        } else if (motionEvent.getAction() == 2 || motionEvent.getAction() == 1) {
            float f2 = this.c;
            float f3 = this.b;
            float f4 = 0.0f;
            if (f2 - f3 != 0.0f) {
                f = nk4.z(f2, f3, this.d, f3);
            } else {
                f = 0.0f;
            }
            if (motionEvent.getAction() == 1 && System.currentTimeMillis() - this.Q < ViewConfiguration.getTapTimeout()) {
                this.f.e(true, this.d);
                i = x / this.S;
                this.d = i;
                this.e = true;
            } else {
                i = Utilities.i(((x - this.P) / this.S) + this.d, 1.0f, 0.0f);
                this.d = i;
                this.e = false;
                z = true;
            }
            float f5 = this.c;
            float f6 = this.b;
            if (f5 - f6 != 0.0f) {
                f4 = nk4.z(f5, f6, i, f6);
            }
            if (z) {
                if ((f4 <= f6 && f > f4) || (f4 >= f5 && f < f4)) {
                    try {
                        performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                } else if (Math.floor(f * 5.0f) != Math.floor(5.0f * f4)) {
                    cm.Z3(this);
                }
            }
            d(f4);
            yvc yvcVar = this.h;
            if (yvcVar != null) {
                yvcVar.a(Float.valueOf(f4));
            }
        }
        this.P = x;
        return true;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        this.R = cm.M(12.0f);
        TextPaint textPaint = this.U;
        textPaint.setTextSize(cm.M(16.0f));
        this.y.w(cm.M(15.0f));
        int i3 = this.V;
        byte b = this.a;
        if (i3 > 0) {
            this.S = i3;
            M = cm.M(48.0f);
            this.T = M;
        } else if (b == 0) {
            this.S = (int) Math.min(textPaint.measureText(on6.M0(2131744244, null)) + cm.M(88.0f), View.MeasureSpec.getSize(i));
            M = cm.M(48.0f);
            this.T = M;
        } else {
            this.S = cm.M(190.0f);
            M = cm.M(44.0f);
            this.T = M;
        }
        setMeasuredDimension(this.S, M);
        if (b == 0) {
            float M2 = cm.M(25.0f);
            float f = this.T / 2.0f;
            this.r.setPathEffect(new CornerPathEffect(cm.O(1.33f)));
            this.J.rewind();
            this.J.moveTo(M2 - cm.O(8.66f), f - cm.O(2.9f));
            this.J.lineTo(M2 - cm.O(3.0f), f - cm.O(2.9f));
            this.J.lineTo(M2 - cm.O(3.0f), cm.O(2.9f) + f);
            this.J.lineTo(M2 - cm.O(8.66f), cm.O(2.9f) + f);
            this.J.close();
            this.s.setPathEffect(new CornerPathEffect(cm.O(2.66f)));
            this.K.rewind();
            this.K.moveTo(M2 - cm.O(7.5f), f);
            this.K.lineTo(M2, f - cm.O(7.33f));
            this.K.lineTo(M2, cm.O(7.33f) + f);
            this.K.close();
            this.L.rewind();
            RectF rectF = cm.P;
            rectF.set((M2 - cm.O(0.33f)) - cm.M(4.33f), f - cm.M(4.33f), (M2 - cm.O(0.33f)) + cm.M(4.33f), cm.M(4.33f) + f);
            this.L.arcTo(rectF, -60.0f, 120.0f);
            this.L.close();
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = this.x;
            paint.setStyle(style);
            paint.setStrokeWidth(cm.M(2.0f));
            this.M.rewind();
            rectF.set((M2 - cm.O(0.33f)) - cm.M(8.0f), f - cm.M(8.0f), (M2 - cm.O(0.33f)) + cm.M(8.0f), f + cm.M(8.0f));
            this.M.arcTo(rectF, -70.0f, 140.0f);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.y && drawable != this.H && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
