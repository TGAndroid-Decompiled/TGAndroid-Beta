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
public final class bb4 extends TextView implements vsb {
    public tl a;
    public final Paint b;
    private final Path c;
    public final RectF d;
    public ValueAnimator e;
    public float f;
    public float h;
    public float n;
    public boolean r;
    public int s;
    public final cb4 w;

    public bb4(cb4 cb4Var, Context context) {
        super(context);
        this.w = cb4Var;
        this.b = new Paint(1);
        this.c = new Path();
        this.d = new RectF();
        this.h = -1.0f;
        int M = gl.M(14.0f);
        int p1 = ctb.p1(0.25f, ctb.v0(ctb.n6, cb4Var.a));
        setForeground(ctb.i0(M, M, M, M, 0, p1, p1));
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
        this.e.setInterpolator(q53.h);
        this.e.addUpdateListener(new ts1(this, (byte) 29));
        this.e.start();
    }

    public final void b() {
        this.r = true;
        int i = ctb.n6;
        ysb ysbVar = this.w.a;
        int f = yn2.f(this.f, ctb.v0(i, ysbVar), ctb.v0(ctb.Ji, ysbVar));
        if (getCurrentTextColor() != f) {
            setTextColor(f);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        tl tlVar = this.a;
        if (tlVar != null) {
            tlVar.a();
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
        tl tlVar = this.a;
        if (tlVar != null) {
            tlVar.b();
        }
        super.onDetachedFromWindow();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        int i = ctb.n6;
        ysb ysbVar = this.w.a;
        int v0 = ctb.v0(i, ysbVar);
        RectF rectF = this.d;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.c.rewind();
        Path.Direction direction = Path.Direction.CW;
        this.c.addRoundRect(rectF, gl.M(14.0f), gl.M(14.0f), direction);
        canvas.save();
        canvas.clipPath(this.c);
        int p1 = ctb.p1(0.1f, v0);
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
            paint.setColor(ctb.v0(ctb.Fi, ysbVar));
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
            int p1 = ctb.p1(0.25f, ctb.v0(ctb.n6, this.w.a));
            if (p1 != this.s) {
                this.s = p1;
                ctb.F1(getForeground(), p1, true);
            }
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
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
