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
public final class rp4 extends FrameLayout implements tue {
    public float H;
    public boolean I;
    public ValueAnimator J;
    public mi2 K;
    public int L;
    public boolean M;
    public Paint a;
    public wo b;
    public wo c;
    public float d;
    public un e;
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
            ofFloat.addUpdateListener(new pp4(this, (byte) 2));
            this.s.addListener(new ij4(this, z, (byte) 1));
            this.s.setDuration(320L);
            this.s.setInterpolator(t43.h);
            this.s.start();
        }
    }

    public final void b(CharSequence charSequence, boolean z) {
        wo woVar = this.b;
        if (z) {
            woVar.a();
        }
        woVar.t(charSequence, z, true);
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
        wo woVar = this.c;
        wo woVar2 = this.b;
        this.f.draw(canvas);
        if (this.n > 0.0f) {
            if (this.K == null) {
                this.K = new mi2(woVar2.a.getColor());
            }
            int M = (int) ((1.0f - this.n) * pm.M(24.0f));
            this.K.setBounds(0, M, getWidth(), getHeight() + M);
            this.K.setAlpha((int) (this.n * 255.0f));
            this.K.draw(canvas);
            invalidate();
        }
        float f = this.n;
        if (f < 1.0f) {
            if (f != 0.0f) {
                canvas.save();
                canvas.translate(0.0f, (int) (this.n * pm.M(-24.0f)));
                canvas.scale(1.0f, 1.0f - (this.n * 0.4f));
                z = true;
            } else {
                z = false;
            }
            float c = woVar2.c();
            float f2 = this.e.f(false, this.d);
            float c2 = ((woVar.c() + pm.M(15.66f)) * f2) + c;
            Rect rect = pm.Q;
            rect.set((int) (((getMeasuredWidth() - c2) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - woVar2.e) / 2.0f) - pm.M(1.0f)), (int) of4.y(getMeasuredWidth() - c2, getWidth(), 2.0f, c), (int) (((getMeasuredHeight() + woVar2.e) / 2.0f) - pm.M(1.0f)));
            woVar2.C = (int) (pm.V1(0.5f, 1.0f, this.H) * (1.0f - this.n) * 255.0f);
            woVar2.setBounds(rect);
            woVar2.draw(canvas);
            rect.set((int) (vp1.x(getMeasuredWidth(), c2, 2.0f, c) + pm.M(5.0f)), (int) ((getMeasuredHeight() - pm.M(18.0f)) / 2.0f), (int) (Math.max(pm.M(9.0f), woVar.c()) + vp1.x(getMeasuredWidth(), c2, 2.0f, c) + pm.M(13.0f)), (int) ((pm.M(18.0f) + getMeasuredHeight()) / 2.0f));
            RectF rectF = pm.P;
            rectF.set(rect);
            if (this.w != 1.0f) {
                canvas.save();
                float f3 = this.w;
                canvas.scale(f3, f3, rect.centerX(), rect.centerY());
            }
            paint.setAlpha((int) ((1.0f - this.n) * 255.0f * f2 * f2));
            canvas.drawRoundRect(rectF, pm.M(10.0f), pm.M(10.0f), paint);
            rect.offset(-pm.M(0.3f), -pm.M(0.4f));
            woVar.C = (int) of4.g(1.0f, this.n, 255.0f, f2);
            woVar.setBounds(rect);
            woVar.draw(canvas);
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
            str = ", ".concat(rf6.G(this.y, "Chats", new Object[0]));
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
            ofFloat.addUpdateListener(new pp4(this, (byte) 0));
            this.J.addListener(new AnimatorListenerAdapter());
            this.J.start();
        }
    }

    @Override
    public final void updateColors() {
        ShapeDrawable shapeDrawable = this.h;
        wo woVar = this.b;
        Paint paint = this.a;
        if (paint != null && woVar != null) {
            int i = ave.xi;
            int v0 = ave.v0(null, i, false);
            if (v0 != this.L || this.M != ave.I.o()) {
                this.L = v0;
                this.M = ave.I.o();
                View view = this.f;
                if (view != null) {
                    view.setBackground(sue.d(0, sue.b(v0), 8.0f));
                }
                if (shapeDrawable != null) {
                    shapeDrawable.getPaint().setColor(v0);
                    shapeDrawable.invalidateSelf();
                }
            }
            int i2 = ave.Bi;
            paint.setColor(ave.v0(null, i2, false));
            woVar.u(ave.v0(null, i2, false));
            try {
                wo woVar2 = this.c;
                if (woVar2 != null) {
                    woVar2.u(ave.v0(null, i, false));
                }
            } catch (Exception e) {
                qe4.g(e, true);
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
