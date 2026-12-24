package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;
public final class or9 extends ImageView implements h0c {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final k0c h;
    public boolean n;
    public boolean r;
    public boolean s;

    public or9(int i, k0c k0cVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = p0c.X5;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = k0cVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        bdf.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.xi));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.c6));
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
        qr9 qr9Var = new qr9(getContext(), this.b);
        qr9Var.d = this.f;
        qr9Var.a(this.d);
        setImageDrawable(qr9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (this.c) {
            qr9 qr9Var = new qr9(getContext(), i);
            qr9Var.d = this.f;
            qr9Var.a(this.d);
            bm.Q3(this, qr9Var);
            return;
        }
        bm.P3(this, i);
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
        animate.alpha(f).setDuration(320L).setInterpolator(a73.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof qr9) {
            ((qr9) getDrawable()).a(z);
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
        k0c k0cVar = this.h;
        if (z) {
            if (this.s) {
                i = p0c.xi;
            } else {
                i = p0c.A6;
            }
            int v0 = p0c.v0(null, i, false);
            setBackground(p0c.X(p0c.s(p0c.u0(this.f, k0cVar), p0c.p1(0.1f, v0)), p0c.p1(0.1f, v0), bm.M(this.e), bm.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            return;
        }
        setBackground(p0c.X(p0c.u0(this.f, k0cVar), p0c.u0(p0c.c6, k0cVar), bm.M(this.e), bm.M(this.e)));
        setColorFilter(new PorterDuffColorFilter(p0c.u0(p0c.A6, k0cVar), PorterDuff.Mode.SRC_IN));
    }
}
