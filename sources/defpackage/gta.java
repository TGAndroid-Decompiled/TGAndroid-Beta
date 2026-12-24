package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public abstract class gta extends FrameLayout {
    public static final int Q = 0;
    public y19 E;
    public qma F;
    public boolean G;
    public int H;
    public boolean I;
    public float J;
    public final q22 K;
    public pc5 L;
    public boolean M;
    public final Paint N;
    public k0c O;
    public Drawable P;
    public long a;
    public boolean b;
    public ObjectAnimator c;
    public qe3 d;
    public ui9 e;
    public ui9 f;
    public tra h;
    public bsa n;
    public dsa r;
    public rra s;
    public asa w;
    public q37 x;
    public int y;

    public gta(Context context) {
        super(context);
        this.K = new q22();
        this.N = new Paint();
    }

    public static void a(gta gtaVar, boolean z) {
        gtaVar.setDrawPageBackground(z);
    }

    public static void b(gta gtaVar, Drawable drawable) {
        gtaVar.setWallpaper(drawable);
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
            int u0 = p0c.u0(p0c.U6, this.O);
            Paint paint = this.N;
            paint.setColor(u0);
            canvas.drawRect(-M, min, getWidth() + M, max, paint);
        }
    }

    public final float d() {
        if (e()) {
            rc5 rc5Var = this.L.c;
            return rc5.i(rc5Var.a(0), rc5Var.a(1), rc5Var.G);
        }
        int childCount = this.h.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.h.getChildAt(i);
            this.h.getClass();
            if (RecyclerView.U(childAt) == 0) {
                return childAt.getTop();
            }
        }
        return Float.NaN;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        y19 y19Var;
        c(canvas);
        super.dispatchDraw(canvas);
        y19 y19Var2 = this.E;
        if (y19Var2 != null && y19Var2.getVisibility() == 0) {
            ih9 fastScroll = this.h.getFastScroll();
            if (fastScroll != null) {
                float M = bm.M(36.0f) + fastScroll.getScrollBarY();
                if (this.y == 9) {
                    M += bm.M(64.0f);
                }
                int i = this.y;
                if (i == 8 || kua.z0(i)) {
                    M += bm.M(42.0f);
                }
                this.E.setPivotX(y19Var.getMeasuredWidth());
                this.E.setPivotY(0.0f);
                this.E.setTranslationX((getMeasuredWidth() - this.E.getMeasuredWidth()) - bm.M(16.0f));
                this.E.setTranslationY(M);
            }
            if (fastScroll.getProgress() > 0.85f) {
                kua.s1(this, null, false);
            }
        }
    }

    public final boolean e() {
        pc5 pc5Var = this.L;
        if (pc5Var != null && pc5Var.g()) {
            return true;
        }
        return false;
    }

    public final void f(nua nuaVar) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (e()) {
            nuaVar.a0 = false;
            nuaVar.W = false;
            nuaVar.b0 = false;
            return;
        }
        this.h.getClass();
        int U = RecyclerView.U(nuaVar);
        int i = this.s.J;
        if (U >= 0 && U < i) {
            z = true;
        } else {
            z = false;
        }
        nuaVar.b0 = z;
        int i2 = U % i;
        if (i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        nuaVar.W = z2;
        if (i2 == i - 1) {
            z3 = true;
        }
        nuaVar.a0 = z3;
    }

    public final void g() {
        int childCount = this.h.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.h.getChildAt(i);
            if (childAt instanceof nua) {
                f((nua) childAt);
                childAt.invalidate();
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.P && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
