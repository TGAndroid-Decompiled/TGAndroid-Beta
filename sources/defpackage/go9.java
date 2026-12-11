package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;
public final class go9 extends ImageView implements bwb {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final ewb h;
    public boolean n;
    public boolean r;
    public boolean s;

    public go9(int i, ewb ewbVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = jwb.d6;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = ewbVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        n7f.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.Di));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.i6));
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
        io9 io9Var = new io9(getContext(), this.b);
        io9Var.d = this.f;
        io9Var.a(this.d);
        setImageDrawable(io9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (this.c) {
            io9 io9Var = new io9(getContext(), i);
            io9Var.d = this.f;
            io9Var.a(this.d);
            am.P3(this, io9Var);
            return;
        }
        am.O3(this, i);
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
        animate.alpha(f).setDuration(320L).setInterpolator(r63.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof io9) {
            ((io9) getDrawable()).a(z);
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
        ewb ewbVar = this.h;
        if (z) {
            if (this.s) {
                i = jwb.Di;
            } else {
                i = jwb.G6;
            }
            int x0 = jwb.x0(null, i, false);
            setBackground(jwb.Z(jwb.v(jwb.w0(this.f, ewbVar), jwb.r1(0.1f, x0)), jwb.r1(0.1f, x0), am.M(this.e), am.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC_IN));
            return;
        }
        setBackground(jwb.Z(jwb.w0(this.f, ewbVar), jwb.w0(jwb.i6, ewbVar), am.M(this.e), am.M(this.e)));
        setColorFilter(new PorterDuffColorFilter(jwb.w0(jwb.G6, ewbVar), PorterDuff.Mode.SRC_IN));
    }
}
