package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
public abstract class jpa extends FrameLayout {
    public v07 E;
    public int F;
    public gy8 G;
    public b4a H;
    public boolean I;
    public int J;
    public boolean K;
    public float L;
    public boolean M;
    public final Paint N;
    public nvb O;
    public Drawable P;
    public long a;
    public boolean b;
    public ObjectAnimator c;
    public ee3 d;
    public we9 e;
    public we9 f;
    public tna h;
    public ipa n;
    public una r;
    public doa s;
    public foa w;
    public rna x;
    public coa y;

    public jpa(Context context) {
        super(context);
        this.N = new Paint();
    }

    public static void a(jpa jpaVar, boolean z) {
        jpaVar.setDrawPageBackground(z);
    }

    public static void b(jpa jpaVar, Drawable drawable) {
        jpaVar.setWallpaper(drawable);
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
        int M = ul.M(2.0f);
        if (this.P != null) {
            canvas.save();
            int i = -M;
            canvas.clipRect(i, min, getWidth() + M, max);
            this.P.setBounds(i, min, getWidth() + M, max);
            this.P.draw(canvas);
            canvas.restore();
        } else if (this.M) {
            int w0 = svb.w0(svb.a7, this.O);
            Paint paint = this.N;
            paint.setColor(w0);
            canvas.drawRect(-M, min, getWidth() + M, max, paint);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        gy8 gy8Var;
        c(canvas);
        super.dispatchDraw(canvas);
        gy8 gy8Var2 = this.G;
        if (gy8Var2 != null && gy8Var2.getVisibility() == 0) {
            jd9 fastScroll = this.h.getFastScroll();
            if (fastScroll != null) {
                float M = ul.M(36.0f) + fastScroll.getScrollBarY();
                if (this.F == 9) {
                    M += ul.M(64.0f);
                }
                int i = this.F;
                if (i == 8 || oqa.x0(i)) {
                    M += ul.M(42.0f);
                }
                this.G.setPivotX(gy8Var.getMeasuredWidth());
                this.G.setPivotY(0.0f);
                this.G.setTranslationX((getMeasuredWidth() - this.G.getMeasuredWidth()) - ul.M(16.0f));
                this.G.setTranslationY(M);
            }
            if (fastScroll.getProgress() > 0.85f) {
                oqa.q1(this, null, false);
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
