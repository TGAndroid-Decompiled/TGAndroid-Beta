package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;
public final class to9 extends ImageView implements tie {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final wie h;
    public boolean n;
    public boolean r;
    public boolean s;

    public to9(int i, wie wieVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = aje.X5;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = wieVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        cxh.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.xi));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.c6));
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
        vo9 vo9Var = new vo9(getContext(), this.b);
        vo9Var.d = this.f;
        vo9Var.a(this.d);
        setImageDrawable(vo9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (this.c) {
            vo9 vo9Var = new vo9(getContext(), i);
            vo9Var.d = this.f;
            vo9Var.a(this.d);
            nm.R3(this, vo9Var);
            return;
        }
        nm.Q3(this, i);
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
        animate.alpha(f).setDuration(320L).setInterpolator(h63.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof vo9) {
            ((vo9) getDrawable()).a(z);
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
        wie wieVar = this.h;
        if (z) {
            if (this.s) {
                i = aje.xi;
            } else {
                i = aje.A6;
            }
            int v0 = aje.v0(null, i, false);
            setBackground(aje.X(aje.s(aje.u0(this.f, wieVar), aje.q1(0.1f, v0)), aje.q1(0.1f, v0), nm.M(this.e), nm.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            return;
        }
        setBackground(aje.X(aje.u0(this.f, wieVar), aje.u0(aje.c6, wieVar), nm.M(this.e), nm.M(this.e)));
        setColorFilter(new PorterDuffColorFilter(aje.u0(aje.A6, wieVar), PorterDuff.Mode.SRC_IN));
    }
}
