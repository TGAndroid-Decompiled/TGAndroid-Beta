package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public abstract class kra extends FrameLayout {
    public k27 E;
    public int F;
    public j09 G;
    public ty9 H;
    public boolean I;
    public int J;
    public boolean K;
    public float L;
    public boolean M;
    public final Paint N;
    public yxb O;
    public Drawable P;
    public long a;
    public boolean b;
    public ObjectAnimator c;
    public ve3 d;
    public wg9 e;
    public wg9 f;
    public tpa h;
    public jra n;
    public upa r;
    public dqa s;
    public fqa w;
    public rpa x;
    public cqa y;

    public kra(Context context) {
        super(context);
        this.N = new Paint();
    }

    public static void a(kra kraVar, boolean z) {
        kraVar.setDrawPageBackground(z);
    }

    public static void b(kra kraVar, Drawable drawable) {
        kraVar.setWallpaper(drawable);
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
            int u0 = cyb.u0(cyb.U6, this.O);
            Paint paint = this.N;
            paint.setColor(u0);
            canvas.drawRect(-M, min, getWidth() + M, max, paint);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        j09 j09Var;
        c(canvas);
        super.dispatchDraw(canvas);
        j09 j09Var2 = this.G;
        if (j09Var2 != null && j09Var2.getVisibility() == 0) {
            kf9 fastScroll = this.h.getFastScroll();
            if (fastScroll != null) {
                float M = bm.M(36.0f) + fastScroll.getScrollBarY();
                if (this.F == 9) {
                    M += bm.M(64.0f);
                }
                int i = this.F;
                if (i == 8 || qsa.x0(i)) {
                    M += bm.M(42.0f);
                }
                this.G.setPivotX(j09Var.getMeasuredWidth());
                this.G.setPivotY(0.0f);
                this.G.setTranslationX((getMeasuredWidth() - this.G.getMeasuredWidth()) - bm.M(16.0f));
                this.G.setTranslationY(M);
            }
            if (fastScroll.getProgress() > 0.85f) {
                qsa.q1(this, null, false);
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
