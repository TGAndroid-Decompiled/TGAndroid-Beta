package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import java.util.HashSet;
public final class dh4 extends TextView implements c6c {
    public pm a;
    public final Paint b;
    private final Path c;
    public final RectF d;
    public ValueAnimator e;
    public float f;
    public float h;
    public float n;
    public boolean r;
    public int s;
    public final ih4 w;

    public dh4(ih4 ih4Var, Context context) {
        super(context);
        this.w = ih4Var;
        this.b = new Paint(1);
        this.c = new Path();
        this.d = new RectF();
        this.h = -1.0f;
        int M = cm.M(14.0f);
        int p1 = j6c.p1(0.25f, j6c.u0(j6c.h6, ih4Var.a));
        setForeground(j6c.g0(M, M, M, M, 0, p1, p1));
    }

    public final void a(boolean z, boolean z2) {
        if (z2 && isSelected() == z) {
            return;
        }
        setSelected(z);
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = 0.0f;
        if (!z2) {
            if (z) {
                f = 1.0f;
            }
            this.f = f;
            b();
            invalidate();
            return;
        }
        float f2 = this.f;
        if (z) {
            f = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.e = ofFloat;
        ofFloat.setDuration(280L);
        this.e.setInterpolator(i83.h);
        this.e.addUpdateListener(new kg4(this, (byte) 3));
        this.e.start();
    }

    public final void b() {
        this.r = true;
        int i = j6c.h6;
        f6c f6cVar = this.w.a;
        int f = lq2.f(this.f, j6c.u0(i, f6cVar), j6c.u0(j6c.Bi, f6cVar));
        if (getCurrentTextColor() != f) {
            setTextColor(f);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pm pmVar = this.a;
        if (pmVar != null) {
            pmVar.a();
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        float f;
        ValueAnimator valueAnimator = this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (isSelected()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.f = f;
        b();
        pm pmVar = this.a;
        if (pmVar != null) {
            pmVar.b();
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        int i = j6c.h6;
        f6c f6cVar = this.w.a;
        int u0 = j6c.u0(i, f6cVar);
        RectF rectF = this.d;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.c.rewind();
        Path.Direction direction = Path.Direction.CW;
        this.c.addRoundRect(rectF, cm.M(14.0f), cm.M(14.0f), direction);
        canvas.save();
        canvas.clipPath(this.c);
        int p1 = j6c.p1(0.1f, u0);
        Paint paint = this.b;
        paint.setColor(p1);
        canvas.drawRect(rectF, paint);
        if (this.f > 0.0f) {
            float f2 = this.h;
            if (f2 < 0.0f) {
                f2 = getWidth() / 2.0f;
            }
            if (this.h < 0.0f) {
                f = getHeight() / 2.0f;
            } else {
                f = this.n;
            }
            this.c.rewind();
            this.c.addCircle(f2, f, ((float) Math.hypot(Math.max(f2, getWidth() - f2), Math.max(f, getHeight() - f))) * this.f, direction);
            canvas.clipPath(this.c);
            paint.setColor(j6c.u0(j6c.xi, f6cVar));
            canvas.drawRect(rectF, paint);
        }
        canvas.restore();
        super.onDraw(canvas);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(isSelected());
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            this.h = motionEvent.getX();
            this.n = motionEvent.getY();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override
    public final void updateColors() {
        try {
            if (this.r) {
                b();
            }
            int p1 = j6c.p1(0.25f, j6c.u0(j6c.h6, this.w.a));
            if (p1 != this.s) {
                this.s = p1;
                j6c.F1(getForeground(), p1, true);
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.a && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
