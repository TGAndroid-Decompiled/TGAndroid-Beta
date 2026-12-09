package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public abstract class eqa extends FrameLayout {
    public z17 E;
    public int F;
    public mz8 G;
    public wx9 H;
    public boolean I;
    public int J;
    public boolean K;
    public float L;
    public boolean M;
    public final Paint N;
    public iwb O;
    public Drawable P;
    public long a;
    public boolean b;
    public ObjectAnimator c;
    public je3 d;
    public ag9 e;
    public ag9 f;
    public ooa h;
    public dqa n;
    public poa r;
    public yoa s;
    public apa w;
    public moa x;
    public xoa y;

    public eqa(Context context) {
        super(context);
        this.N = new Paint();
    }

    public static void a(eqa eqaVar, boolean z) {
        eqaVar.setDrawPageBackground(z);
    }

    public static void b(eqa eqaVar, Drawable drawable) {
        eqaVar.setWallpaper(drawable);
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
            int w0 = nwb.w0(nwb.a7, this.O);
            Paint paint = this.N;
            paint.setColor(w0);
            canvas.drawRect(-M, min, getWidth() + M, max, paint);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        mz8 mz8Var;
        c(canvas);
        super.dispatchDraw(canvas);
        mz8 mz8Var2 = this.G;
        if (mz8Var2 != null && mz8Var2.getVisibility() == 0) {
            oe9 fastScroll = this.h.getFastScroll();
            if (fastScroll != null) {
                float M = bm.M(36.0f) + fastScroll.getScrollBarY();
                if (this.F == 9) {
                    M += bm.M(64.0f);
                }
                int i = this.F;
                if (i == 8 || kra.x0(i)) {
                    M += bm.M(42.0f);
                }
                this.G.setPivotX(mz8Var.getMeasuredWidth());
                this.G.setPivotY(0.0f);
                this.G.setTranslationX((getMeasuredWidth() - this.G.getMeasuredWidth()) - bm.M(16.0f));
                this.G.setTranslationY(M);
            }
            if (fastScroll.getProgress() > 0.85f) {
                kra.q1(this, null, false);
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
