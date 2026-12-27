package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.view.MotionEvent;
import android.view.View;
public final class tte extends View {
    public ValueAnimator H;
    public final upe I;
    public ValueAnimator J;
    public float K;
    public float L;
    public float M;
    public qj9 a;
    public qj9 b;
    public qj9 c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    private final Path h;
    public final int n;
    public int r;
    public int s;
    public boolean w;
    public int x;
    public ste y;

    public tte(Context context, upe upeVar) {
        super(context);
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Paint paint3 = new Paint(1);
        this.f = paint3;
        this.h = new Path();
        int M = an.M(26.0f);
        this.n = M;
        this.r = M;
        this.s = 0;
        this.w = false;
        this.x = 0;
        this.K = 1.0f;
        this.I = upeVar;
        upeVar.a(this);
        setLayerType(1, null);
        paint2.setColor(-1);
        paint.setColor(-16777216);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint3.setColor(-16777216);
        paint3.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP));
        paint3.setAlpha(35);
    }

    private void setPressedBtn(boolean z) {
        float f;
        ValueAnimator valueAnimator = this.J;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f2 = this.K;
        if (z) {
            f = 0.8f;
        } else {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.J = ofFloat;
        ofFloat.addUpdateListener(new qte(this, (byte) 0));
        this.J.setDuration(150L);
        this.J.start();
    }

    public final void a(int i, boolean z, boolean z2) {
        ValueAnimator ofInt;
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.H.removeAllUpdateListeners();
            this.H.cancel();
            z2 = false;
        }
        int i2 = this.n;
        if (z2) {
            qj9 qj9Var = this.c;
            ValueAnimator valueAnimator2 = this.H;
            if (qj9Var != null) {
                if (valueAnimator2 != null) {
                    valueAnimator2.removeAllUpdateListeners();
                    this.H.cancel();
                }
                if (z) {
                    ofInt = ValueAnimator.ofInt(20, 100);
                } else {
                    ofInt = ValueAnimator.ofInt(100, 20);
                }
                this.H = ofInt;
                ofInt.addUpdateListener(new qte(this, (byte) 1));
                this.H.setDuration(200L);
                this.H.start();
                if (i == 2) {
                    this.c.J(0, false, false);
                    this.c.start();
                }
            } else {
                if (valueAnimator2 != null) {
                    valueAnimator2.removeAllUpdateListeners();
                    this.H.cancel();
                }
                ValueAnimator ofInt2 = ValueAnimator.ofInt(0, i2);
                this.H = ofInt2;
                if (z) {
                    this.r = i2;
                    ofInt2.addUpdateListener(new qte(this, (byte) 2));
                    this.H.addListener(new rte(this, (byte) 0));
                    this.H.setDuration(200L);
                    this.H.start();
                    this.b.J(0, false, false);
                    this.b.start();
                } else {
                    this.s = i2;
                    ofInt2.addUpdateListener(new qte(this, (byte) 3));
                    this.H.setDuration(200L);
                    this.H.addListener(new rte(this, (byte) 1));
                    this.H.start();
                }
            }
        } else if (z) {
            this.s = i2;
            this.r = 0;
            this.x = 100;
            if (i == 3 || i == 1) {
                qj9 qj9Var2 = this.b;
                qj9Var2.J(qj9Var2.e[0] - 1, false, false);
            }
        } else {
            this.s = 0;
            this.r = i2;
            this.x = 20;
        }
        this.w = z;
        invalidate();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        int i;
        canvas.save();
        float f = this.K;
        canvas.scale(f, f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float x = ((View) getParent()).getX() + getX();
        float y = ((View) ((View) getParent()).getParent()).getY() + getY();
        upe upeVar = this.I;
        int i2 = upeVar.g;
        Paint paint = upeVar.j;
        dr drVar = upeVar.a;
        float f2 = upeVar.g;
        float f3 = 1.12f * f2;
        float f4 = -x;
        float f5 = -y;
        drVar.l(f4 - ((f3 - upeVar.f) / 2.0f), f5 - ((f3 - f2) / 2.0f), (i2 * 1.12f) / ((Bitmap) drVar.c).getHeight(), upeVar.h);
        upeVar.c.j(f4, f5, upeVar.f - x, upeVar.g - y);
        qj9 qj9Var = this.c;
        Paint paint2 = this.e;
        Paint paint3 = this.d;
        int i3 = this.n;
        if (qj9Var != null) {
            if (this.x > 20) {
                Paint paint4 = this.f;
                paint4.setAlpha((int) ((i * 35) / 100.0f));
                paint2.setAlpha((int) ((this.x * 255) / 100.0f));
                canvas.drawCircle(width, height, i3, paint2);
                this.c.m(canvas, paint3, 0L);
                this.c.m(canvas, paint4, 0L);
                return;
            }
            float f6 = i3;
            if (!upeVar.i) {
                paint = (Paint) drVar.a;
            }
            canvas.drawCircle(width, height, f6, paint);
            if (upeVar.e) {
                canvas.drawCircle(width, height, f6, (Paint) upeVar.c.a);
            }
            this.c.draw(canvas);
        } else if (this.b != null && this.a != null) {
            int i4 = this.r;
            boolean z2 = true;
            if (i4 == i3 && this.s == 0) {
                z = true;
            } else {
                z = false;
            }
            int i5 = this.s;
            z2 = (i5 == i3 && i4 == 0) ? false : false;
            if (i5 == i3 && i4 > 0 && i4 != i3) {
                canvas.drawCircle(width, height, i5, paint2);
                canvas.drawCircle(width, height, this.r, paint3);
                this.b.setAlpha(255);
                this.b.m(canvas, paint3, 0L);
                this.b.setAlpha(35);
                this.b.draw(canvas);
                this.h.reset();
                this.h.addCircle(width, height, this.r, Path.Direction.CW);
                canvas.clipPath(this.h);
                canvas.drawCircle(width, height, this.r, paint3);
            }
            if (z || this.r > 0) {
                float f7 = this.r;
                if (!upeVar.i) {
                    paint = (Paint) drVar.a;
                }
                canvas.drawCircle(width, height, f7, paint);
                if (upeVar.e) {
                    canvas.drawCircle(width, height, this.r, (Paint) upeVar.c.a);
                }
                this.a.draw(canvas);
            }
            if (z2 || (this.s > 0 && this.r == i3)) {
                this.h.reset();
                this.h.addCircle(width, height, this.s, Path.Direction.CW);
                canvas.clipPath(this.h);
                canvas.drawCircle(width, height, this.s, paint2);
                this.b.setAlpha(255);
                this.b.m(canvas, paint3, 0L);
                this.b.setAlpha(35);
                this.b.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        ste steVar;
        int action = motionEvent.getAction();
        if (action != 0) {
            boolean z2 = false;
            if (action != 1) {
                if (action == 3) {
                    setPressedBtn(false);
                    return true;
                }
            } else {
                setPressedBtn(false);
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float f = this.L;
                float f2 = this.M;
                float abs = Math.abs(f - x);
                float abs2 = Math.abs(f2 - y);
                if (abs <= an.M(48.0f) && abs2 <= an.M(48.0f)) {
                    int i = this.r;
                    int i2 = this.n;
                    if (i == i2 && this.s == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (this.s == i2 && i == 0) {
                        z2 = true;
                    }
                    if ((z || z2) && (steVar = this.y) != null) {
                        steVar.c(this);
                    }
                }
            }
            return true;
        }
        setPressedBtn(true);
        this.L = motionEvent.getX();
        this.M = motionEvent.getY();
        return true;
    }

    public void setOnBtnClickedListener(ste steVar) {
        this.y = steVar;
    }
}
