package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public abstract class pna extends FrameLayout {
    public e07 E;
    public int F;
    public sw8 G;
    public kca H;
    public boolean I;
    public int J;
    public boolean K;
    public float L;
    public boolean M;
    public final Paint N;
    public stb O;
    public Drawable P;
    public long a;
    public boolean b;
    public ObjectAnimator c;
    public zd3 d;
    public hd9 e;
    public hd9 f;
    public zla h;
    public ona n;
    public ama r;
    public jma s;
    public lma w;
    public xla x;
    public ima y;

    public pna(Context context) {
        super(context);
        this.N = new Paint();
    }

    public static void a(pna pnaVar, boolean z) {
        pnaVar.setDrawPageBackground(z);
    }

    public static void b(pna pnaVar, Drawable drawable) {
        pnaVar.setWallpaper(drawable);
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
        int M = pl.M(2.0f);
        if (this.P != null) {
            canvas.save();
            int i = -M;
            canvas.clipRect(i, min, getWidth() + M, max);
            this.P.setBounds(i, min, getWidth() + M, max);
            this.P.draw(canvas);
            canvas.restore();
        } else if (this.M) {
            int v0 = wtb.v0(wtb.a7, this.O);
            Paint paint = this.N;
            paint.setColor(v0);
            canvas.drawRect(-M, min, getWidth() + M, max, paint);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        sw8 sw8Var;
        c(canvas);
        super.dispatchDraw(canvas);
        sw8 sw8Var2 = this.G;
        if (sw8Var2 != null && sw8Var2.getVisibility() == 0) {
            tb9 fastScroll = this.h.getFastScroll();
            if (fastScroll != null) {
                float M = pl.M(36.0f) + fastScroll.getScrollBarY();
                if (this.F == 9) {
                    M += pl.M(64.0f);
                }
                int i = this.F;
                if (i == 8 || uoa.x0(i)) {
                    M += pl.M(42.0f);
                }
                this.G.setPivotX(sw8Var.getMeasuredWidth());
                this.G.setPivotY(0.0f);
                this.G.setTranslationX((getMeasuredWidth() - this.G.getMeasuredWidth()) - pl.M(16.0f));
                this.G.setTranslationY(M);
            }
            if (fastScroll.getProgress() > 0.85f) {
                uoa.q1(this, null, false);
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
