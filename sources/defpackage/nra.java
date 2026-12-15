package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public abstract class nra extends FrameLayout {
    public n27 E;
    public int F;
    public m09 G;
    public wy9 H;
    public boolean I;
    public int J;
    public boolean K;
    public float L;
    public boolean M;
    public final Paint N;
    public cyb O;
    public Drawable P;
    public long a;
    public boolean b;
    public ObjectAnimator c;
    public ve3 d;
    public zg9 e;
    public zg9 f;
    public wpa h;
    public mra n;
    public xpa r;
    public gqa s;
    public iqa w;
    public upa x;
    public fqa y;

    public nra(Context context) {
        super(context);
        this.N = new Paint();
    }

    public static void a(nra nraVar, boolean z) {
        nraVar.setDrawPageBackground(z);
    }

    public static void b(nra nraVar, Drawable drawable) {
        nraVar.setWallpaper(drawable);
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
            int u0 = gyb.u0(gyb.U6, this.O);
            Paint paint = this.N;
            paint.setColor(u0);
            canvas.drawRect(-M, min, getWidth() + M, max, paint);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        m09 m09Var;
        c(canvas);
        super.dispatchDraw(canvas);
        m09 m09Var2 = this.G;
        if (m09Var2 != null && m09Var2.getVisibility() == 0) {
            nf9 fastScroll = this.h.getFastScroll();
            if (fastScroll != null) {
                float M = bm.M(36.0f) + fastScroll.getScrollBarY();
                if (this.F == 9) {
                    M += bm.M(64.0f);
                }
                int i = this.F;
                if (i == 8 || tsa.x0(i)) {
                    M += bm.M(42.0f);
                }
                this.G.setPivotX(m09Var.getMeasuredWidth());
                this.G.setPivotY(0.0f);
                this.G.setTranslationX((getMeasuredWidth() - this.G.getMeasuredWidth()) - bm.M(16.0f));
                this.G.setTranslationY(M);
            }
            if (fastScroll.getProgress() > 0.85f) {
                tsa.q1(this, null, false);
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
