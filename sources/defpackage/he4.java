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
public final class he4 extends TextView implements tie {
    public an a;
    public final Paint b;
    private final Path c;
    public final RectF d;
    public ValueAnimator e;
    public float f;
    public float h;
    public float n;
    public boolean r;
    public int s;
    public final me4 w;

    public he4(me4 me4Var, Context context) {
        super(context);
        this.w = me4Var;
        this.b = new Paint(1);
        this.c = new Path();
        this.d = new RectF();
        this.h = -1.0f;
        int M = nm.M(14.0f);
        int q1 = aje.q1(0.25f, aje.u0(aje.h6, me4Var.a));
        setForeground(aje.h0(M, M, M, M, 0, q1, q1));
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
        this.e.setInterpolator(h63.h);
        this.e.addUpdateListener(new nd4(this, (byte) 4));
        this.e.start();
    }

    public final void b() {
        this.r = true;
        int i = aje.h6;
        wie wieVar = this.w.a;
        int f = ro2.f(this.f, aje.u0(i, wieVar), aje.u0(aje.Bi, wieVar));
        if (getCurrentTextColor() != f) {
            setTextColor(f);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        an anVar = this.a;
        if (anVar != null) {
            anVar.a();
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
        an anVar = this.a;
        if (anVar != null) {
            anVar.b();
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        int i = aje.h6;
        wie wieVar = this.w.a;
        int u0 = aje.u0(i, wieVar);
        RectF rectF = this.d;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.c.rewind();
        Path.Direction direction = Path.Direction.CW;
        this.c.addRoundRect(rectF, nm.M(14.0f), nm.M(14.0f), direction);
        canvas.save();
        canvas.clipPath(this.c);
        int q1 = aje.q1(0.1f, u0);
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
            paint.setColor(aje.u0(aje.xi, wieVar));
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
            int q1 = aje.q1(0.25f, aje.u0(aje.h6, this.w.a));
            if (q1 != this.s) {
                this.s = q1;
                aje.G1(getForeground(), q1, true);
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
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
