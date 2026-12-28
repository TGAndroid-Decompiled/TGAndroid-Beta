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
public final class es4 extends FrameLayout implements tie {
    public float H;
    public boolean I;
    public ValueAnimator J;
    public xj2 K;
    public int L;
    public boolean M;
    public Paint a;
    public uo b;
    public uo c;
    public float d;
    public sn e;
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
            ofFloat.addUpdateListener(new cs4(this, (byte) 2));
            this.s.addListener(new vl4(this, z, (byte) 1));
            this.s.setDuration(320L);
            this.s.setInterpolator(h63.h);
            this.s.start();
        }
    }

    public final void b(CharSequence charSequence, boolean z) {
        uo uoVar = this.b;
        if (z) {
            uoVar.a();
        }
        uoVar.t(charSequence, z, true);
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
        uo uoVar = this.c;
        uo uoVar2 = this.b;
        this.f.draw(canvas);
        if (this.n > 0.0f) {
            if (this.K == null) {
                this.K = new xj2(uoVar2.a.getColor());
            }
            int M = (int) ((1.0f - this.n) * nm.M(24.0f));
            this.K.setBounds(0, M, getWidth(), getHeight() + M);
            this.K.setAlpha((int) (this.n * 255.0f));
            this.K.draw(canvas);
            invalidate();
        }
        float f = this.n;
        if (f < 1.0f) {
            if (f != 0.0f) {
                canvas.save();
                canvas.translate(0.0f, (int) (this.n * nm.M(-24.0f)));
                canvas.scale(1.0f, 1.0f - (this.n * 0.4f));
                z = true;
            } else {
                z = false;
            }
            float c = uoVar2.c();
            float f2 = this.e.f(false, this.d);
            float c2 = ((uoVar.c() + nm.M(15.66f)) * f2) + c;
            Rect rect = nm.Q;
            rect.set((int) (((getMeasuredWidth() - c2) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - uoVar2.e) / 2.0f) - nm.M(1.0f)), (int) rh4.x(getMeasuredWidth() - c2, getWidth(), 2.0f, c), (int) (((getMeasuredHeight() + uoVar2.e) / 2.0f) - nm.M(1.0f)));
            uoVar2.C = (int) (nm.V1(0.5f, 1.0f, this.H) * (1.0f - this.n) * 255.0f);
            uoVar2.setBounds(rect);
            uoVar2.draw(canvas);
            rect.set((int) (mq1.x(getMeasuredWidth(), c2, 2.0f, c) + nm.M(5.0f)), (int) ((getMeasuredHeight() - nm.M(18.0f)) / 2.0f), (int) (Math.max(nm.M(9.0f), uoVar.c()) + mq1.x(getMeasuredWidth(), c2, 2.0f, c) + nm.M(13.0f)), (int) ((nm.M(18.0f) + getMeasuredHeight()) / 2.0f));
            RectF rectF = nm.P;
            rectF.set(rect);
            if (this.w != 1.0f) {
                canvas.save();
                float f3 = this.w;
                canvas.scale(f3, f3, rect.centerX(), rect.centerY());
            }
            paint.setAlpha((int) ((1.0f - this.n) * 255.0f * f2 * f2));
            canvas.drawRoundRect(rectF, nm.M(10.0f), nm.M(10.0f), paint);
            rect.offset(-nm.M(0.3f), -nm.M(0.4f));
            uoVar.C = (int) rh4.h(1.0f, this.n, 255.0f, f2);
            uoVar.setBounds(rect);
            uoVar.draw(canvas);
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
            str = ", ".concat(ki6.G(this.y, "Chats", new Object[0]));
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
            ofFloat.addUpdateListener(new cs4(this, (byte) 0));
            this.J.addListener(new AnimatorListenerAdapter());
            this.J.start();
        }
    }

    @Override
    public final void updateColors() {
        ShapeDrawable shapeDrawable = this.h;
        uo uoVar = this.b;
        Paint paint = this.a;
        if (paint != null && uoVar != null) {
            int i = aje.xi;
            int v0 = aje.v0(null, i, false);
            if (v0 != this.L || this.M != aje.I.o()) {
                this.L = v0;
                this.M = aje.I.o();
                View view = this.f;
                if (view != null) {
                    view.setBackground(sie.d(0, sie.b(v0), 8.0f));
                }
                if (shapeDrawable != null) {
                    shapeDrawable.getPaint().setColor(v0);
                    shapeDrawable.invalidateSelf();
                }
            }
            int i2 = aje.Bi;
            paint.setColor(aje.v0(null, i2, false));
            uoVar.u(aje.v0(null, i2, false));
            try {
                uo uoVar2 = this.c;
                if (uoVar2 != null) {
                    uoVar2.u(aje.v0(null, i, false));
                }
            } catch (Exception e) {
                tg4.g(e, true);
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
