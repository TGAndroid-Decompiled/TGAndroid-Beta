package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;
public final class pw9 extends ImageView implements c6c {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final f6c h;
    public boolean n;
    public boolean r;
    public boolean s;

    public pw9(int i, f6c f6cVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = j6c.X5;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = f6cVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        nkf.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.xi));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.c6));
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
        rw9 rw9Var = new rw9(getContext(), this.b);
        rw9Var.d = this.f;
        rw9Var.a(this.d);
        setImageDrawable(rw9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (this.c) {
            rw9 rw9Var = new rw9(getContext(), i);
            rw9Var.d = this.f;
            rw9Var.a(this.d);
            cm.P3(this, rw9Var);
            return;
        }
        cm.O3(this, i);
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
        animate.alpha(f).setDuration(320L).setInterpolator(i83.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof rw9) {
            ((rw9) getDrawable()).a(z);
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
        f6c f6cVar = this.h;
        if (z) {
            if (this.s) {
                i = j6c.xi;
            } else {
                i = j6c.A6;
            }
            int v0 = j6c.v0(null, i, false);
            setBackground(j6c.W(j6c.s(j6c.u0(this.f, f6cVar), j6c.p1(0.1f, v0)), j6c.p1(0.1f, v0), cm.M(this.e), cm.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            return;
        }
        setBackground(j6c.W(j6c.u0(this.f, f6cVar), j6c.u0(j6c.c6, f6cVar), cm.M(this.e), cm.M(this.e)));
        setColorFilter(new PorterDuffColorFilter(j6c.u0(j6c.A6, f6cVar), PorterDuff.Mode.SRC_IN));
    }
}
