package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public abstract class lra extends FrameLayout {
    public l27 E;
    public int F;
    public k09 G;
    public uy9 H;
    public boolean I;
    public int J;
    public boolean K;
    public float L;
    public boolean M;
    public final Paint N;
    public ayb O;
    public Drawable P;
    public long a;
    public boolean b;
    public ObjectAnimator c;
    public ve3 d;
    public xg9 e;
    public xg9 f;
    public upa h;
    public kra n;
    public vpa r;
    public eqa s;
    public gqa w;
    public spa x;
    public dqa y;

    public lra(Context context) {
        super(context);
        this.N = new Paint();
    }

    public static void a(lra lraVar, boolean z) {
        lraVar.setDrawPageBackground(z);
    }

    public static void b(lra lraVar, Drawable drawable) {
        lraVar.setWallpaper(drawable);
    }

    public void setDrawPageBackground(boolean z) {
        if (this.M != z) {
            this.M = z;
            invalidate();
        }
    }

    public void setWallpaper(Drawable drawable) {
        Drawable drawable2 = this.P;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.P = drawable;
            if (drawable != null) {
                drawable.setCallback(this);
            }
            invalidate();
        }
    }

    public final void c(Canvas canvas) {
        int min = Math.min(0, this.h.getTop());
        int max = Math.max(getHeight(), this.h.getBottom());
        int M = bm.M(2.0f);
        if (this.P != null) {
            canvas.save();
            int i = -M;
            canvas.clipRect(i, min, getWidth() + M, max);
            this.P.setBounds(i, min, getWidth() + M, max);
            this.P.draw(canvas);
            canvas.restore();
        } else if (this.M) {
            int u0 = eyb.u0(eyb.U6, this.O);
            Paint paint = this.N;
            paint.setColor(u0);
            canvas.drawRect(-M, min, getWidth() + M, max, paint);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        k09 k09Var;
        c(canvas);
        super.dispatchDraw(canvas);
        k09 k09Var2 = this.G;
        if (k09Var2 != null && k09Var2.getVisibility() == 0) {
            lf9 fastScroll = this.h.getFastScroll();
            if (fastScroll != null) {
                float M = bm.M(36.0f) + fastScroll.getScrollBarY();
                if (this.F == 9) {
                    M += bm.M(64.0f);
                }
                int i = this.F;
                if (i == 8 || rsa.x0(i)) {
                    M += bm.M(42.0f);
                }
                this.G.setPivotX(k09Var.getMeasuredWidth());
                this.G.setPivotY(0.0f);
                this.G.setTranslationX((getMeasuredWidth() - this.G.getMeasuredWidth()) - bm.M(16.0f));
                this.G.setTranslationY(M);
            }
            if (fastScroll.getProgress() > 0.85f) {
                rsa.q1(this, null, false);
            }
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.n) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.P && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
