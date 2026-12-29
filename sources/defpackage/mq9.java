package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;
public final class mq9 extends ImageView implements rle {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final ule h;
    public boolean n;
    public boolean r;
    public boolean s;

    public mq9(int i, ule uleVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = yle.X5;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = uleVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        u0i.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.xi));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.c6));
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
        oq9 oq9Var = new oq9(getContext(), this.b);
        oq9Var.d = this.f;
        oq9Var.a(this.d);
        setImageDrawable(oq9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (this.c) {
            oq9 oq9Var = new oq9(getContext(), i);
            oq9Var.d = this.f;
            oq9Var.a(this.d);
            nm.R3(this, oq9Var);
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
        animate.alpha(f).setDuration(320L).setInterpolator(i63.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof oq9) {
            ((oq9) getDrawable()).a(z);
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
        ule uleVar = this.h;
        if (z) {
            if (this.s) {
                i = yle.xi;
            } else {
                i = yle.A6;
            }
            int v0 = yle.v0(null, i, false);
            setBackground(yle.X(yle.s(yle.u0(this.f, uleVar), yle.q1(0.1f, v0)), yle.q1(0.1f, v0), nm.M(this.e), nm.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            return;
        }
        setBackground(yle.X(yle.u0(this.f, uleVar), yle.u0(yle.c6, uleVar), nm.M(this.e), nm.M(this.e)));
        setColorFilter(new PorterDuffColorFilter(yle.u0(yle.A6, uleVar), PorterDuff.Mode.SRC_IN));
    }
}
