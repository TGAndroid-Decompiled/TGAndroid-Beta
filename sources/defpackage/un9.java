package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;
public final class un9 extends ImageView implements kvb {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final nvb h;
    public boolean n;
    public boolean r;
    public boolean s;

    public un9(int i, nvb nvbVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = svb.d6;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = nvbVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        b7f.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Di));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.i6));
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
        wn9 wn9Var = new wn9(getContext(), this.b);
        wn9Var.d = this.f;
        wn9Var.a(this.d);
        setImageDrawable(wn9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (this.c) {
            wn9 wn9Var = new wn9(getContext(), i);
            wn9Var.d = this.f;
            wn9Var.a(this.d);
            ul.O3(this, wn9Var);
            return;
        }
        ul.N3(this, i);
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
        animate.alpha(f).setDuration(320L).setInterpolator(n63.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof wn9) {
            ((wn9) getDrawable()).a(z);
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
        nvb nvbVar = this.h;
        if (z) {
            if (this.s) {
                i = svb.Di;
            } else {
                i = svb.G6;
            }
            int x0 = svb.x0(null, i, false);
            setBackground(svb.Z(svb.v(svb.w0(this.f, nvbVar), svb.r1(0.1f, x0)), svb.r1(0.1f, x0), ul.M(this.e), ul.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC_IN));
            return;
        }
        setBackground(svb.Z(svb.w0(this.f, nvbVar), svb.w0(svb.i6, nvbVar), ul.M(this.e), ul.M(this.e)));
        setColorFilter(new PorterDuffColorFilter(svb.w0(svb.G6, nvbVar), PorterDuff.Mode.SRC_IN));
    }
}
