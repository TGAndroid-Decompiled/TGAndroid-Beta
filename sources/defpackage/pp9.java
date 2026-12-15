package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;
public final class pp9 extends ImageView implements vxb {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final yxb h;
    public boolean n;
    public boolean r;
    public boolean s;

    public pp9(int i, yxb yxbVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = cyb.X5;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = yxbVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        r9f.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.xi));
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.c6));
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
        rp9 rp9Var = new rp9(getContext(), this.b);
        rp9Var.d = this.f;
        rp9Var.a(this.d);
        setImageDrawable(rp9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (this.c) {
            rp9 rp9Var = new rp9(getContext(), i);
            rp9Var.d = this.f;
            rp9Var.a(this.d);
            bm.P3(this, rp9Var);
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
        if (getDrawable() instanceof rp9) {
            ((rp9) getDrawable()).a(z);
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
        yxb yxbVar = this.h;
        if (z) {
            if (this.s) {
                i = cyb.xi;
            } else {
                i = cyb.A6;
            }
            int v0 = cyb.v0(null, i, false);
            setBackground(cyb.W(cyb.s(cyb.u0(this.f, yxbVar), cyb.p1(0.1f, v0)), cyb.p1(0.1f, v0), bm.M(this.e), bm.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            return;
        }
        setBackground(cyb.W(cyb.u0(this.f, yxbVar), cyb.u0(cyb.c6, yxbVar), bm.M(this.e), bm.M(this.e)));
        setColorFilter(new PorterDuffColorFilter(cyb.u0(cyb.A6, yxbVar), PorterDuff.Mode.SRC_IN));
    }
}
