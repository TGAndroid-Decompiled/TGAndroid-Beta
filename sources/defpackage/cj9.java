package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;
public final class cj9 extends ImageView implements hqb {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final kqb h;
    public boolean n;
    public boolean r;
    public boolean s;

    public cj9(int i, kqb kqbVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = pqb.d6;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = kqbVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        g1f.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.Fi));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.i6));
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
        ej9 ej9Var = new ej9(getContext(), this.b);
        ej9Var.d = this.f;
        ej9Var.a(this.d);
        setImageDrawable(ej9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (this.c) {
            ej9 ej9Var = new ej9(getContext(), i);
            ej9Var.d = this.f;
            ej9Var.a(this.d);
            gl.N3(this, ej9Var);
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
        animate.alpha(f).setDuration(320L).setInterpolator(t43.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof ej9) {
            ((ej9) getDrawable()).a(z);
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
        kqb kqbVar = this.h;
        if (z) {
            if (this.s) {
                i = pqb.Fi;
            } else {
                i = pqb.G6;
            }
            int w0 = pqb.w0(null, i, false);
            setBackground(pqb.Z(pqb.v(pqb.v0(this.f, kqbVar), pqb.p1(0.1f, w0)), pqb.p1(0.1f, w0), gl.M(this.e), gl.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            return;
        }
        setBackground(pqb.Z(pqb.v0(this.f, kqbVar), pqb.v0(pqb.i6, kqbVar), gl.M(this.e), gl.M(this.e)));
        setColorFilter(new PorterDuffColorFilter(pqb.v0(pqb.G6, kqbVar), PorterDuff.Mode.SRC_IN));
    }
}
