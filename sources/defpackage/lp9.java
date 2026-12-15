package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;
public final class lp9 extends ImageView implements oxb {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final rxb h;
    public boolean n;
    public boolean r;
    public boolean s;

    public lp9(int i, rxb rxbVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = vxb.X5;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = rxbVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        h9f.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.xi));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.c6));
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
        np9 np9Var = new np9(getContext(), this.b);
        np9Var.d = this.f;
        np9Var.a(this.d);
        setImageDrawable(np9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (this.c) {
            np9 np9Var = new np9(getContext(), i);
            np9Var.d = this.f;
            np9Var.a(this.d);
            bm.P3(this, np9Var);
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
        if (getDrawable() instanceof np9) {
            ((np9) getDrawable()).a(z);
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
        rxb rxbVar = this.h;
        if (z) {
            if (this.s) {
                i = vxb.xi;
            } else {
                i = vxb.A6;
            }
            int v0 = vxb.v0(null, i, false);
            setBackground(vxb.W(vxb.s(vxb.u0(this.f, rxbVar), vxb.p1(0.1f, v0)), vxb.p1(0.1f, v0), bm.M(this.e), bm.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            return;
        }
        setBackground(vxb.W(vxb.u0(this.f, rxbVar), vxb.u0(vxb.c6, rxbVar), bm.M(this.e), bm.M(this.e)));
        setColorFilter(new PorterDuffColorFilter(vxb.u0(vxb.A6, rxbVar), PorterDuff.Mode.SRC_IN));
    }
}
