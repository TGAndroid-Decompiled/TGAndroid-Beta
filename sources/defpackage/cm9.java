package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;
public final class cm9 extends ImageView implements otb {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final rtb h;
    public boolean n;
    public boolean r;
    public boolean s;

    public cm9(int i, rtb rtbVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = wtb.d6;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = rtbVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        d5f.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.Fi));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.i6));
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
        em9 em9Var = new em9(getContext(), this.b);
        em9Var.d = this.f;
        em9Var.a(this.d);
        setImageDrawable(em9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (this.c) {
            em9 em9Var = new em9(getContext(), i);
            em9Var.d = this.f;
            em9Var.a(this.d);
            ol.N3(this, em9Var);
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
        if (getDrawable() instanceof em9) {
            ((em9) getDrawable()).a(z);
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
        rtb rtbVar = this.h;
        if (z) {
            if (this.s) {
                i = wtb.Fi;
            } else {
                i = wtb.G6;
            }
            int w0 = wtb.w0(null, i, false);
            setBackground(wtb.Z(wtb.v(wtb.v0(this.f, rtbVar), wtb.p1(0.1f, w0)), wtb.p1(0.1f, w0), ol.M(this.e), ol.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            return;
        }
        setBackground(wtb.Z(wtb.v0(this.f, rtbVar), wtb.v0(wtb.i6, rtbVar), ol.M(this.e), ol.M(this.e)));
        setColorFilter(new PorterDuffColorFilter(wtb.v0(wtb.G6, rtbVar), PorterDuff.Mode.SRC_IN));
    }
}
