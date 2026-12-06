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
public final class pq4 extends FrameLayout implements kvb {
    public float E;
    public boolean F;
    public ValueAnimator G;
    public xj2 H;
    public int I;
    public boolean J;
    public Paint a;
    public zn b;
    public zn c;
    public float d;
    public zm e;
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
            ofFloat.addUpdateListener(new nq4(this, (byte) 2));
            this.s.addListener(new oi4((byte) 2, this, z));
            this.s.setDuration(320L);
            this.s.setInterpolator(n63.h);
            this.s.start();
        }
    }

    public final void b(CharSequence charSequence, boolean z) {
        zn znVar = this.b;
        if (z) {
            znVar.a();
        }
        znVar.t(charSequence, z, true);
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
        zn znVar = this.c;
        zn znVar2 = this.b;
        this.f.draw(canvas);
        if (this.n > 0.0f) {
            if (this.H == null) {
                this.H = new xj2(znVar2.a.getColor());
            }
            int M = (int) ((1.0f - this.n) * ul.M(24.0f));
            this.H.setBounds(0, M, getWidth(), getHeight() + M);
            this.H.setAlpha((int) (this.n * 255.0f));
            this.H.draw(canvas);
            invalidate();
        }
        float f = this.n;
        if (f < 1.0f) {
            if (f != 0.0f) {
                canvas.save();
                canvas.translate(0.0f, (int) (this.n * ul.M(-24.0f)));
                canvas.scale(1.0f, 1.0f - (this.n * 0.4f));
                z = true;
            } else {
                z = false;
            }
            float c = znVar2.c();
            float e = this.e.e(false, this.d);
            float c2 = ((znVar.c() + ul.M(15.66f)) * e) + c;
            Rect rect = ul.Q;
            rect.set((int) (((getMeasuredWidth() - c2) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - znVar2.e) / 2.0f) - ul.M(1.0f)), (int) xg4.e(getMeasuredWidth() - c2, getWidth(), 2.0f, c), (int) (((getMeasuredHeight() + znVar2.e) / 2.0f) - ul.M(1.0f)));
            znVar2.C = (int) (ul.T1(0.5f, 1.0f, this.E) * (1.0f - this.n) * 255.0f);
            znVar2.setBounds(rect);
            znVar2.draw(canvas);
            rect.set((int) (iq1.y(getMeasuredWidth(), c2, 2.0f, c) + ul.M(5.0f)), (int) ((getMeasuredHeight() - ul.M(18.0f)) / 2.0f), (int) (Math.max(ul.M(9.0f), znVar.c()) + iq1.y(getMeasuredWidth(), c2, 2.0f, c) + ul.M(13.0f)), (int) ((ul.M(18.0f) + getMeasuredHeight()) / 2.0f));
            RectF rectF = ul.P;
            rectF.set(rect);
            if (this.w != 1.0f) {
                canvas.save();
                float f2 = this.w;
                canvas.scale(f2, f2, rect.centerX(), rect.centerY());
            }
            paint.setAlpha((int) ((1.0f - this.n) * 255.0f * e * e));
            canvas.drawRoundRect(rectF, ul.M(10.0f), ul.M(10.0f), paint);
            rect.offset(-ul.M(0.3f), -ul.M(0.4f));
            znVar.C = (int) xg4.z(1.0f, this.n, 255.0f, e);
            znVar.setBounds(rect);
            znVar.draw(canvas);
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
            str = ", ".concat(fg6.G(this.y, "Chats", new Object[0]));
        } else {
            str = "";
        }
        sb.append(str);
        accessibilityNodeInfo.setContentDescription(sb.toString());
    }

    @Override
    public final void setEnabled(boolean z) {
        float f;
        if (this.F != z) {
            ValueAnimator valueAnimator = this.G;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.G = null;
            }
            float f2 = this.E;
            this.F = z;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.G = ofFloat;
            ofFloat.addUpdateListener(new nq4(this, (byte) 0));
            this.G.addListener(new AnimatorListenerAdapter());
            this.G.start();
        }
    }

    @Override
    public final void updateColors() {
        ShapeDrawable shapeDrawable = this.h;
        zn znVar = this.b;
        Paint paint = this.a;
        if (paint != null && znVar != null) {
            int i = svb.Di;
            int x0 = svb.x0(null, i, false);
            if (x0 != this.I || this.J != svb.I.o()) {
                this.I = x0;
                this.J = svb.I.o();
                View view = this.f;
                if (view != null) {
                    view.setBackground(jvb.d(0, jvb.b(x0), 8.0f));
                }
                if (shapeDrawable != null) {
                    shapeDrawable.getPaint().setColor(x0);
                    shapeDrawable.invalidateSelf();
                }
            }
            int i2 = svb.Hi;
            paint.setColor(svb.x0(null, i2, false));
            znVar.u(svb.x0(null, i2, false));
            try {
                zn znVar2 = this.c;
                if (znVar2 != null) {
                    znVar2.u(svb.x0(null, i, false));
                }
            } catch (Exception e) {
                if4.g(e, true);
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
