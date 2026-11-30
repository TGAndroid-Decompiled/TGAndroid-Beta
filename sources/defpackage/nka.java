package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public abstract class nka extends FrameLayout {
    public lx6 E;
    public int F;
    public ot8 G;
    public x9a H;
    public boolean I;
    public int J;
    public boolean K;
    public float L;
    public boolean M;
    public final Paint N;
    public kqb O;
    public Drawable P;
    public long a;
    public boolean b;
    public ObjectAnimator c;
    public ic3 d;
    public fa9 e;
    public fa9 f;
    public xia h;
    public mka n;
    public yia r;
    public hja s;
    public jja w;
    public via x;
    public gja y;

    public nka(Context context) {
        super(context);
        this.N = new Paint();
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
        int M = gl.M(2.0f);
        if (this.P != null) {
            canvas.save();
            int i = -M;
            canvas.clipRect(i, min, getWidth() + M, max);
            this.P.setBounds(i, min, getWidth() + M, max);
            this.P.draw(canvas);
            canvas.restore();
        } else if (this.M) {
            int v0 = pqb.v0(pqb.a7, this.O);
            Paint paint = this.N;
            paint.setColor(v0);
            canvas.drawRect(-M, min, getWidth() + M, max, paint);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ot8 ot8Var;
        c(canvas);
        super.dispatchDraw(canvas);
        ot8 ot8Var2 = this.G;
        if (ot8Var2 != null && ot8Var2.getVisibility() == 0) {
            s89 fastScroll = this.h.getFastScroll();
            if (fastScroll != null) {
                float M = gl.M(36.0f) + fastScroll.getScrollBarY();
                if (this.F == 9) {
                    M += gl.M(64.0f);
                }
                int i = this.F;
                if (i == 8 || sla.t0(i)) {
                    M += gl.M(42.0f);
                }
                this.G.setPivotX(ot8Var.getMeasuredWidth());
                this.G.setPivotY(0.0f);
                this.G.setTranslationX((getMeasuredWidth() - this.G.getMeasuredWidth()) - gl.M(16.0f));
                this.G.setTranslationY(M);
            }
            if (fastScroll.getProgress() > 0.85f) {
                sla.m1(this, null, false);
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
