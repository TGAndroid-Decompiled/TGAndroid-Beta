package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;
public final class oo9 extends ImageView implements fwb {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final iwb h;
    public boolean n;
    public boolean r;
    public boolean s;

    public oo9(int i, iwb iwbVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = nwb.d6;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = iwbVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        w7f.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.Di));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.i6));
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
        qo9 qo9Var = new qo9(getContext(), this.b);
        qo9Var.d = this.f;
        qo9Var.a(this.d);
        setImageDrawable(qo9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (this.c) {
            qo9 qo9Var = new qo9(getContext(), i);
            qo9Var.d = this.f;
            qo9Var.a(this.d);
            bm.P3(this, qo9Var);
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
        animate.alpha(f).setDuration(320L).setInterpolator(t63.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof qo9) {
            ((qo9) getDrawable()).a(z);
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
        iwb iwbVar = this.h;
        if (z) {
            if (this.s) {
                i = nwb.Di;
            } else {
                i = nwb.G6;
            }
            int x0 = nwb.x0(null, i, false);
            setBackground(nwb.Z(nwb.v(nwb.w0(this.f, iwbVar), nwb.r1(0.1f, x0)), nwb.r1(0.1f, x0), bm.M(this.e), bm.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC_IN));
            return;
        }
        setBackground(nwb.Z(nwb.w0(this.f, iwbVar), nwb.w0(nwb.i6, iwbVar), bm.M(this.e), bm.M(this.e)));
        setColorFilter(new PorterDuffColorFilter(nwb.w0(nwb.G6, iwbVar), PorterDuff.Mode.SRC_IN));
    }
}
