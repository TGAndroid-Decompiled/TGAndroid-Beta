package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;
public final class mj9 extends ImageView implements tqb {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final wqb h;
    public boolean n;
    public boolean r;
    public boolean s;

    public mj9(int i, wqb wqbVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = brb.d6;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = wqbVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        s1f.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.Fi));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.i6));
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
        oj9 oj9Var = new oj9(getContext(), this.b);
        oj9Var.d = this.f;
        oj9Var.a(this.d);
        setImageDrawable(oj9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (this.c) {
            oj9 oj9Var = new oj9(getContext(), i);
            oj9Var.d = this.f;
            oj9Var.a(this.d);
            hm.M3(this, oj9Var);
            return;
        }
        hm.L3(this, i);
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
        animate.alpha(f).setDuration(320L).setInterpolator(r53.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof oj9) {
            ((oj9) getDrawable()).a(z);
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
        wqb wqbVar = this.h;
        if (z) {
            if (this.s) {
                i = brb.Fi;
            } else {
                i = brb.G6;
            }
            int w0 = brb.w0(null, i, false);
            setBackground(brb.Z(brb.v(brb.v0(this.f, wqbVar), brb.p1(0.1f, w0)), brb.p1(0.1f, w0), hm.L(this.e), hm.L(this.e)));
            setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            return;
        }
        setBackground(brb.Z(brb.v0(this.f, wqbVar), brb.v0(brb.i6, wqbVar), hm.L(this.e), hm.L(this.e)));
        setColorFilter(new PorterDuffColorFilter(brb.v0(brb.G6, wqbVar), PorterDuff.Mode.SRC_IN));
    }
}
