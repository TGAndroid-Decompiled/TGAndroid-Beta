package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;
public final class vk9 extends ImageView implements tue {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final wue h;
    public boolean n;
    public boolean r;
    public boolean s;

    public vk9(int i, wue wueVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = ave.X5;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = wueVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        u8i.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.xi));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(this.f));
    }

    public final void b() {
        if (!this.s) {
            return;
        }
        this.s = false;
        updateColors();
    }

    public final void c(int i) {
        if (this.f == i) {
            return;
        }
        this.f = i;
        updateColors();
    }

    public final void d() {
        this.c = true;
        xk9 xk9Var = new xk9(getContext(), this.b);
        xk9Var.d = this.f;
        xk9Var.a(this.d);
        setImageDrawable(xk9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (this.c) {
            xk9 xk9Var = new xk9(getContext(), i);
            xk9Var.d = this.f;
            xk9Var.a(this.d);
            pm.R3(this, xk9Var);
            return;
        }
        pm.Q3(this, i);
    }

    @Override
    public void setEnabled(boolean z) {
        float f;
        if (this.n == z) {
            return;
        }
        setClickable(z);
        ViewPropertyAnimator animate = animate();
        this.n = z;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        animate.alpha(f).setDuration(320L).setInterpolator(t43.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof xk9) {
            ((xk9) getDrawable()).a(z);
        }
    }

    @Override
    public void setSelected(boolean z) {
        if (this.r == z) {
            return;
        }
        this.r = z;
        updateColors();
    }

    @Override
    public final void updateColors() {
        int i;
        boolean z = this.r;
        wue wueVar = this.h;
        if (z) {
            if (this.s) {
                i = ave.xi;
            } else {
                i = ave.A6;
            }
            int v0 = ave.v0(null, i, false);
            setBackground(ave.X(ave.s(ave.u0(this.f, wueVar), ave.q1(0.1f, v0)), ave.q1(0.1f, v0), pm.M(this.e), pm.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            return;
        }
        setBackground(ave.X(ave.u0(this.f, wueVar), ave.u0(ave.c6, wueVar), pm.M(this.e), pm.M(this.e)));
        setColorFilter(new PorterDuffColorFilter(ave.u0(ave.A6, wueVar), PorterDuff.Mode.SRC_IN));
    }
}
