package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
public abstract class hza extends FrameLayout {
    public static final int T = 0;
    public d79 H;
    public gka I;
    public boolean J;
    public int K;
    public boolean L;
    public float M;
    public final z32 N;
    public zg5 O;
    public boolean P;
    public final Paint Q;
    public f6c R;
    public Drawable S;
    public long a;
    public boolean b;
    public ObjectAnimator c;
    public pg3 d;
    public un9 e;
    public un9 f;
    public txa h;
    public bya n;
    public dya r;
    public rxa s;
    public aya w;
    public f87 x;
    public int y;

    public hza(Context context) {
        super(context);
        this.N = new z32();
        this.Q = new Paint();
    }

    public static void a(hza hzaVar, boolean z) {
        hzaVar.setDrawPageBackground(z);
    }

    public static void b(hza hzaVar, Drawable drawable) {
        hzaVar.setWallpaper(drawable);
    }

    public void setDrawPageBackground(boolean z) {
        if (this.P != z) {
            this.P = z;
            invalidate();
        }
    }

    public void setWallpaper(Drawable drawable) {
        Drawable drawable2 = this.S;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            this.S = drawable;
            if (drawable != null) {
                drawable.setCallback(this);
            }
            invalidate();
        }
    }

    public final void c(Canvas canvas) {
        int min = Math.min(0, this.h.getTop());
        int max = Math.max(getHeight(), this.h.getBottom());
        int M = cm.M(2.0f);
        if (this.S != null) {
            canvas.save();
            int i = -M;
            canvas.clipRect(i, min, getWidth() + M, max);
            this.S.setBounds(i, min, getWidth() + M, max);
            this.S.draw(canvas);
            canvas.restore();
        } else if (this.P) {
            int u0 = j6c.u0(j6c.U6, this.R);
            Paint paint = this.Q;
            paint.setColor(u0);
            canvas.drawRect(-M, min, getWidth() + M, max, paint);
        }
    }

    public final float d() {
        if (e()) {
            bh5 bh5Var = this.O.c;
            return bh5.i(bh5Var.a(0), bh5Var.a(1), bh5Var.G);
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
        d79 d79Var;
        c(canvas);
        super.dispatchDraw(canvas);
        d79 d79Var2 = this.H;
        if (d79Var2 != null && d79Var2.getVisibility() == 0) {
            im9 fastScroll = this.h.getFastScroll();
            if (fastScroll != null) {
                float M = cm.M(36.0f) + fastScroll.getScrollBarY();
                if (this.y == 9) {
                    M += cm.M(64.0f);
                }
                int i = this.y;
                if (i == 8 || m0b.y0(i)) {
                    M += cm.M(42.0f);
                }
                this.H.setPivotX(d79Var.getMeasuredWidth());
                this.H.setPivotY(0.0f);
                this.H.setTranslationX((getMeasuredWidth() - this.H.getMeasuredWidth()) - cm.M(16.0f));
                this.H.setTranslationY(M);
            }
            if (fastScroll.getProgress() > 0.85f) {
                m0b.r1(this, null, false);
            }
        }
    }

    public final boolean e() {
        zg5 zg5Var = this.O;
        if (zg5Var != null && zg5Var.g()) {
            return true;
        }
        return false;
    }

    public final void f(p0b p0bVar) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (e()) {
            p0bVar.d0 = false;
            p0bVar.c0 = false;
            p0bVar.e0 = false;
            return;
        }
        this.h.getClass();
        int U = RecyclerView.U(p0bVar);
        int i = this.s.J;
        if (U >= 0 && U < i) {
            z = true;
        } else {
            z = false;
        }
        p0bVar.e0 = z;
        int i2 = U % i;
        if (i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        p0bVar.c0 = z2;
        if (i2 == i - 1) {
            z3 = true;
        }
        p0bVar.d0 = z3;
    }

    public final void g() {
        int childCount = this.h.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.h.getChildAt(i);
            if (childAt instanceof p0b) {
                f((p0b) childAt);
                childAt.invalidate();
            }
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.S && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
