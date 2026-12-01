package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;
public final class jl9 extends ImageView implements ssb {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final vsb h;
    public boolean n;
    public boolean r;
    public boolean s;

    public jl9(int i, vsb vsbVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = zsb.d6;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = vsbVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        c4f.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.Fi));
        hashSet.add(Integer.valueOf(zsb.G6));
        hashSet.add(Integer.valueOf(zsb.i6));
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
        ll9 ll9Var = new ll9(getContext(), this.b);
        ll9Var.d = this.f;
        ll9Var.a(this.d);
        setImageDrawable(ll9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (this.c) {
            ll9 ll9Var = new ll9(getContext(), i);
            ll9Var.d = this.f;
            ll9Var.a(this.d);
            gl.N3(this, ll9Var);
            return;
        }
        gl.M3(this, i);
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
        animate.alpha(f).setDuration(320L).setInterpolator(q53.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof ll9) {
            ((ll9) getDrawable()).a(z);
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
        vsb vsbVar = this.h;
        if (z) {
            if (this.s) {
                i = zsb.Fi;
            } else {
                i = zsb.G6;
            }
            int w0 = zsb.w0(null, i, false);
            setBackground(zsb.Z(zsb.v(zsb.v0(this.f, vsbVar), zsb.p1(0.1f, w0)), zsb.p1(0.1f, w0), gl.M(this.e), gl.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            return;
        }
        setBackground(zsb.Z(zsb.v0(this.f, vsbVar), zsb.v0(zsb.i6, vsbVar), gl.M(this.e), gl.M(this.e)));
        setColorFilter(new PorterDuffColorFilter(zsb.v0(zsb.G6, vsbVar), PorterDuff.Mode.SRC_IN));
    }
}
