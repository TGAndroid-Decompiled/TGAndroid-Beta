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
public final class nq4 extends FrameLayout implements evb {
    public float E;
    public boolean F;
    public ValueAnimator G;
    public sj2 H;
    public int I;
    public boolean J;
    public Paint a;
    public un b;
    public un c;
    public float d;
    public um e;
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
            ofFloat.addUpdateListener(new lq4(this, (byte) 2));
            this.s.addListener(new ki4((byte) 2, this, z));
            this.s.setDuration(320L);
            this.s.setInterpolator(j63.h);
            this.s.start();
        }
    }

    public final void b(CharSequence charSequence, boolean z) {
        un unVar = this.b;
        if (z) {
            unVar.a();
        }
        unVar.t(charSequence, z, true);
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
        un unVar = this.c;
        un unVar2 = this.b;
        this.f.draw(canvas);
        if (this.n > 0.0f) {
            if (this.H == null) {
                this.H = new sj2(unVar2.a.getColor());
            }
            int M = (int) ((1.0f - this.n) * pl.M(24.0f));
            this.H.setBounds(0, M, getWidth(), getHeight() + M);
            this.H.setAlpha((int) (this.n * 255.0f));
            this.H.draw(canvas);
            invalidate();
        }
        float f = this.n;
        if (f < 1.0f) {
            if (f != 0.0f) {
                canvas.save();
                canvas.translate(0.0f, (int) (this.n * pl.M(-24.0f)));
                canvas.scale(1.0f, 1.0f - (this.n * 0.4f));
                z = true;
            } else {
                z = false;
            }
            float c = unVar2.c();
            float e = this.e.e(false, this.d);
            float c2 = ((unVar.c() + pl.M(15.66f)) * e) + c;
            Rect rect = pl.Q;
            rect.set((int) (((getMeasuredWidth() - c2) - getWidth()) / 2.0f), (int) (((getMeasuredHeight() - unVar2.e) / 2.0f) - pl.M(1.0f)), (int) tg4.e(getMeasuredWidth() - c2, getWidth(), 2.0f, c), (int) (((getMeasuredHeight() + unVar2.e) / 2.0f) - pl.M(1.0f)));
            unVar2.C = (int) (pl.T1(0.5f, 1.0f, this.E) * (1.0f - this.n) * 255.0f);
            unVar2.setBounds(rect);
            unVar2.draw(canvas);
            rect.set((int) (cq1.y(getMeasuredWidth(), c2, 2.0f, c) + pl.M(5.0f)), (int) ((getMeasuredHeight() - pl.M(18.0f)) / 2.0f), (int) (Math.max(pl.M(9.0f), unVar.c()) + cq1.y(getMeasuredWidth(), c2, 2.0f, c) + pl.M(13.0f)), (int) ((pl.M(18.0f) + getMeasuredHeight()) / 2.0f));
            RectF rectF = pl.P;
            rectF.set(rect);
            if (this.w != 1.0f) {
                canvas.save();
                float f2 = this.w;
                canvas.scale(f2, f2, rect.centerX(), rect.centerY());
            }
            paint.setAlpha((int) ((1.0f - this.n) * 255.0f * e * e));
            canvas.drawRoundRect(rectF, pl.M(10.0f), pl.M(10.0f), paint);
            rect.offset(-pl.M(0.3f), -pl.M(0.4f));
            unVar.C = (int) tg4.z(1.0f, this.n, 255.0f, e);
            unVar.setBounds(rect);
            unVar.draw(canvas);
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
            str = ", ".concat(ag6.G(this.y, "Chats", new Object[0]));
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
            ofFloat.addUpdateListener(new lq4(this, (byte) 0));
            this.G.addListener(new AnimatorListenerAdapter());
            this.G.start();
        }
    }

    @Override
    public final void updateColors() {
        ShapeDrawable shapeDrawable = this.h;
        un unVar = this.b;
        Paint paint = this.a;
        if (paint != null && unVar != null) {
            int i = lvb.Fi;
            int w0 = lvb.w0(null, i, false);
            if (w0 != this.I || this.J != lvb.I.o()) {
                this.I = w0;
                this.J = lvb.I.o();
                View view = this.f;
                if (view != null) {
                    view.setBackground(dvb.d(0, dvb.b(w0), 8.0f));
                }
                if (shapeDrawable != null) {
                    shapeDrawable.getPaint().setColor(w0);
                    shapeDrawable.invalidateSelf();
                }
            }
            int i2 = lvb.Ji;
            paint.setColor(lvb.w0(null, i2, false));
            unVar.u(lvb.w0(null, i2, false));
            try {
                un unVar2 = this.c;
                if (unVar2 != null) {
                    unVar2.u(lvb.w0(null, i, false));
                }
            } catch (Exception e) {
                ef4.g(e, true);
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
