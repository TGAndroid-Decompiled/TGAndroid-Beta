package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;
public final class gx9 extends ImageView implements w6c {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final z6c h;
    public boolean n;
    public boolean r;
    public boolean s;

    public gx9(int i, z6c z6cVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = d7c.X5;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = z6cVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        slf.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.xi));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.c6));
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
        ix9 ix9Var = new ix9(getContext(), this.b);
        ix9Var.d = this.f;
        ix9Var.a(this.d);
        setImageDrawable(ix9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (this.c) {
            ix9 ix9Var = new ix9(getContext(), i);
            ix9Var.d = this.f;
            ix9Var.a(this.d);
            cn.Q3(this, ix9Var);
            return;
        }
        cn.P3(this, i);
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
        animate.alpha(f).setDuration(320L).setInterpolator(k93.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof ix9) {
            ((ix9) getDrawable()).a(z);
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
        z6c z6cVar = this.h;
        if (z) {
            if (this.s) {
                i = d7c.xi;
            } else {
                i = d7c.A6;
            }
            int v0 = d7c.v0(null, i, false);
            setBackground(d7c.X(d7c.s(d7c.u0(this.f, z6cVar), d7c.q1(0.1f, v0)), d7c.q1(0.1f, v0), cn.M(this.e), cn.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            return;
        }
        setBackground(d7c.X(d7c.u0(this.f, z6cVar), d7c.u0(d7c.c6, z6cVar), cn.M(this.e), cn.M(this.e)));
        setColorFilter(new PorterDuffColorFilter(d7c.u0(d7c.A6, z6cVar), PorterDuff.Mode.SRC_IN));
    }
}
