package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;
public final class sp9 extends ImageView implements zxb {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final cyb h;
    public boolean n;
    public boolean r;
    public boolean s;

    public sp9(int i, cyb cybVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = gyb.X5;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = cybVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        v9f.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.xi));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.c6));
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
        up9 up9Var = new up9(getContext(), this.b);
        up9Var.d = this.f;
        up9Var.a(this.d);
        setImageDrawable(up9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (this.c) {
            up9 up9Var = new up9(getContext(), i);
            up9Var.d = this.f;
            up9Var.a(this.d);
            bm.P3(this, up9Var);
            return;
        }
        bm.O3(this, i);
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
        animate.alpha(f).setDuration(320L).setInterpolator(f73.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof up9) {
            ((up9) getDrawable()).a(z);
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
        cyb cybVar = this.h;
        if (z) {
            if (this.s) {
                i = gyb.xi;
            } else {
                i = gyb.A6;
            }
            int v0 = gyb.v0(null, i, false);
            setBackground(gyb.W(gyb.s(gyb.u0(this.f, cybVar), gyb.p1(0.1f, v0)), gyb.p1(0.1f, v0), bm.M(this.e), bm.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            return;
        }
        setBackground(gyb.W(gyb.u0(this.f, cybVar), gyb.u0(gyb.c6, cybVar), bm.M(this.e), bm.M(this.e)));
        setColorFilter(new PorterDuffColorFilter(gyb.u0(gyb.A6, cybVar), PorterDuff.Mode.SRC_IN));
    }
}
