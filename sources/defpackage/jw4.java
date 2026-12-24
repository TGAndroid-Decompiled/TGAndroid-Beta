package defpackage;

import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class jw4 extends FrameLayout implements e8c {
    public float H;
    public boolean I;
    public ValueAnimator J;
    public tm2 K;
    public int L;
    public boolean M;
    public Paint a;
    public jp b;
    public jp c;
    public float d;
    public io e;
    public View f;
    public ShapeDrawable h;
    public float n;
    public boolean r;
    public ValueAnimator s;
    public float w;
    public ValueAnimator x;
    public int y;

    public final void a(boolean z) {
        float f;
        if (this.r != z) {
            ValueAnimator valueAnimator = this.s;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.s = null;
            }
            float f2 = this.n;
            this.r = z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.s = ofFloat;
            ofFloat.addUpdateListener(new hw4(this, (byte) 2));
            this.s.addListener(new yp4((byte) 1, this, z));
            this.s.setDuration(320L);
            this.s.setInterpolator(m93.h);
            this.s.start();
        }
    }

    public final void b(CharSequence charSequence, boolean z) {
        jp jpVar = this.b;
        if (z) {
            jpVar.a();
        }
        jpVar.t(charSequence, z, true);
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return false;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        Paint paint = this.a;
        jp jpVar = this.c;
        jp jpVar2 = this.b;
        this.f.draw(canvas);
        if (this.n > 0.0f) {
            if (this.K == null) {
                this.K = new tm2(jpVar2.a.getColor());
            }
            int M = (int) ((1.0f - this.n) * cn.M(24.0f));
            this.K.setBounds(0, M, getWidth(), getHeight() + M);
            this.K.setAlpha((int) (this.n * 255.0f));
            this.K.draw(canvas);
            invalidate();
        }
        float f = this.n;
        if (f < 1.0f) {
            if (f != 0.0f) {
                canvas.save();
                canvas.translate(0.0f, (int) (this.n * cn.M(-24.0f)));
                canvas.scale(1.0f, 1.0f - (this.n * 0.4f));
                z = true;
            } else {
                z = false;
            }
            float c = jpVar2.c();
            float f2 = this.e.f(false, this.d);
            float c2 = ((jpVar.c() + cn.M(15.66f)) * f2) + c;
            Rect rect = cn.Q;
            rect.set((int) (((getMeasuredWidth() - c2) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - jpVar2.e) / 2.0f) - cn.M(1.0f)), (int) rl4.x(getMeasuredWidth() - c2, getWidth(), 2.0f, c), (int) (((getMeasuredHeight() + jpVar2.e) / 2.0f) - cn.M(1.0f)));
            jpVar2.C = (int) (cn.V1(0.5f, 1.0f, this.H) * (1.0f - this.n) * 255.0f);
            jpVar2.setBounds(rect);
            jpVar2.draw(canvas);
            rect.set((int) (ds1.x(getMeasuredWidth(), c2, 2.0f, c) + cn.M(5.0f)), (int) ((getMeasuredHeight() - cn.M(18.0f)) / 2.0f), (int) (Math.max(cn.M(9.0f), jpVar.c()) + ds1.x(getMeasuredWidth(), c2, 2.0f, c) + cn.M(13.0f)), (int) ((cn.M(18.0f) + getMeasuredHeight()) / 2.0f));
            RectF rectF = cn.P;
            rectF.set(rect);
            if (this.w != 1.0f) {
                canvas.save();
                float f3 = this.w;
                canvas.scale(f3, f3, rect.centerX(), rect.centerY());
            }
            paint.setAlpha((int) ((1.0f - this.n) * 255.0f * f2 * f2));
            canvas.drawRoundRect(rectF, cn.M(10.0f), cn.M(10.0f), paint);
            rect.offset(-cn.M(0.3f), -cn.M(0.4f));
            jpVar.C = (int) rl4.h(1.0f, this.n, 255.0f, f2);
            jpVar.setBounds(rect);
            jpVar.draw(canvas);
            if (this.w != 1.0f) {
                canvas.restore();
            }
            if (z) {
                canvas.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Button");
        StringBuilder sb = new StringBuilder();
        sb.append((Object) this.b.i);
        if (this.y > 0) {
            str = ", ".concat(xo6.G(this.y, "Chats", new Object[0]));
        } else {
            str = "";
        }
        sb.append(str);
        accessibilityNodeInfo.setContentDescription(sb.toString());
    }

    @Override
    public final void setEnabled(boolean z) {
        float f;
        if (this.I != z) {
            ValueAnimator valueAnimator = this.J;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.J = null;
            }
            float f2 = this.H;
            this.I = z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.J = ofFloat;
            ofFloat.addUpdateListener(new hw4(this, (byte) 0));
            this.J.addListener(new AnimatorListenerAdapter());
            this.J.start();
        }
    }

    @Override
    public final void updateColors() {
        ShapeDrawable shapeDrawable = this.h;
        jp jpVar = this.b;
        Paint paint = this.a;
        if (paint != null && jpVar != null) {
            int i = l8c.xi;
            int v0 = l8c.v0(null, i, false);
            if (v0 != this.L || this.M != l8c.I.o()) {
                this.L = v0;
                this.M = l8c.I.o();
                View view = this.f;
                if (view != null) {
                    view.setBackground(d8c.d(0, d8c.b(v0), 8.0f));
                }
                if (shapeDrawable != null) {
                    shapeDrawable.getPaint().setColor(v0);
                    shapeDrawable.invalidateSelf();
                }
            }
            int i2 = l8c.Bi;
            paint.setColor(l8c.v0(null, i2, false));
            jpVar.u(l8c.v0(null, i2, false));
            try {
                jp jpVar2 = this.c;
                if (jpVar2 != null) {
                    jpVar2.u(l8c.v0(null, i, false));
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
            invalidate();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.b != drawable && this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
