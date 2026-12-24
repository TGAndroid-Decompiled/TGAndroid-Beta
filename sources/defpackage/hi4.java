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
public final class hi4 extends TextView implements e8c {
    public pn a;
    public final Paint b;
    private final Path c;
    public final RectF d;
    public ValueAnimator e;
    public float f;
    public float h;
    public float n;
    public boolean r;
    public int s;
    public final mi4 w;

    public hi4(mi4 mi4Var, Context context) {
        super(context);
        this.w = mi4Var;
        this.b = new Paint(1);
        this.c = new Path();
        this.d = new RectF();
        this.h = -1.0f;
        int M = cn.M(14.0f);
        int q1 = l8c.q1(0.25f, l8c.u0(l8c.h6, mi4Var.a));
        setForeground(l8c.h0(M, M, M, M, 0, q1, q1));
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
        this.e.setInterpolator(m93.h);
        this.e.addUpdateListener(new nh4(this, (byte) 4));
        this.e.start();
    }

    public final void b() {
        this.r = true;
        int i = l8c.h6;
        h8c h8cVar = this.w.a;
        int f = or2.f(this.f, l8c.u0(i, h8cVar), l8c.u0(l8c.Bi, h8cVar));
        if (getCurrentTextColor() != f) {
            setTextColor(f);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        pn pnVar = this.a;
        if (pnVar != null) {
            pnVar.a();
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
        pn pnVar = this.a;
        if (pnVar != null) {
            pnVar.b();
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        int i = l8c.h6;
        h8c h8cVar = this.w.a;
        int u0 = l8c.u0(i, h8cVar);
        RectF rectF = this.d;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.c.rewind();
        Path.Direction direction = Path.Direction.CW;
        this.c.addRoundRect(rectF, cn.M(14.0f), cn.M(14.0f), direction);
        canvas.save();
        canvas.clipPath(this.c);
        int q1 = l8c.q1(0.1f, u0);
        Paint paint = this.b;
        paint.setColor(q1);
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
            paint.setColor(l8c.u0(l8c.xi, h8cVar));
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
            int q1 = l8c.q1(0.25f, l8c.u0(l8c.h6, this.w.a));
            if (q1 != this.s) {
                this.s = q1;
                l8c.G1(getForeground(), q1, true);
            }
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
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
