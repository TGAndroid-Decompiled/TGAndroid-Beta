package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;
public final class qp9 extends ImageView implements xxb {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final ayb h;
    public boolean n;
    public boolean r;
    public boolean s;

    public qp9(int i, ayb aybVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = eyb.X5;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = aybVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        t9f.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.xi));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.c6));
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
        sp9 sp9Var = new sp9(getContext(), this.b);
        sp9Var.d = this.f;
        sp9Var.a(this.d);
        setImageDrawable(sp9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (this.c) {
            sp9 sp9Var = new sp9(getContext(), i);
            sp9Var.d = this.f;
            sp9Var.a(this.d);
            bm.P3(this, sp9Var);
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
        if (getDrawable() instanceof sp9) {
            ((sp9) getDrawable()).a(z);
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
        ayb aybVar = this.h;
        if (z) {
            if (this.s) {
                i = eyb.xi;
            } else {
                i = eyb.A6;
            }
            int v0 = eyb.v0(null, i, false);
            setBackground(eyb.W(eyb.s(eyb.u0(this.f, aybVar), eyb.p1(0.1f, v0)), eyb.p1(0.1f, v0), bm.M(this.e), bm.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            return;
        }
        setBackground(eyb.W(eyb.u0(this.f, aybVar), eyb.u0(eyb.c6, aybVar), bm.M(this.e), bm.M(this.e)));
        setColorFilter(new PorterDuffColorFilter(eyb.u0(eyb.A6, aybVar), PorterDuff.Mode.SRC_IN));
    }
}
