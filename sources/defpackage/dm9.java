package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;
public final class dm9 extends ImageView implements ptb {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final stb h;
    public boolean n;
    public boolean r;
    public boolean s;

    public dm9(int i, stb stbVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = xtb.d6;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = stbVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        e5f.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.Fi));
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.i6));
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
        fm9 fm9Var = new fm9(getContext(), this.b);
        fm9Var.d = this.f;
        fm9Var.a(this.d);
        setImageDrawable(fm9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (this.c) {
            fm9 fm9Var = new fm9(getContext(), i);
            fm9Var.d = this.f;
            fm9Var.a(this.d);
            ol.N3(this, fm9Var);
            return;
        }
        ol.M3(this, i);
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
        animate.alpha(f).setDuration(320L).setInterpolator(j63.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof fm9) {
            ((fm9) getDrawable()).a(z);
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
        stb stbVar = this.h;
        if (z) {
            if (this.s) {
                i = xtb.Fi;
            } else {
                i = xtb.G6;
            }
            int w0 = xtb.w0(null, i, false);
            setBackground(xtb.Z(xtb.v(xtb.v0(this.f, stbVar), xtb.p1(0.1f, w0)), xtb.p1(0.1f, w0), ol.M(this.e), ol.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            return;
        }
        setBackground(xtb.Z(xtb.v0(this.f, stbVar), xtb.v0(xtb.i6, stbVar), ol.M(this.e), ol.M(this.e)));
        setColorFilter(new PorterDuffColorFilter(xtb.v0(xtb.G6, stbVar), PorterDuff.Mode.SRC_IN));
    }
}
