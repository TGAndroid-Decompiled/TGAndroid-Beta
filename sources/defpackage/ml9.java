package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import java.util.HashSet;
public final class ml9 extends ImageView implements vsb {
    public final int a;
    public int b;
    public boolean c;
    public boolean d;
    public byte e;
    public int f;
    public final ysb h;
    public boolean n;
    public boolean r;
    public boolean s;

    public ml9(int i, ysb ysbVar, Context context) {
        super(context);
        this.e = (byte) 20;
        this.f = ctb.d6;
        this.n = true;
        this.s = true;
        this.b = i;
        this.a = i;
        this.h = ysbVar;
        if (i != 0) {
            setImageResource(i);
        }
        setScaleType(ImageView.ScaleType.CENTER);
        f4f.a(this);
        updateColors();
    }

    public final void a() {
        e(this.a);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.Fi));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.i6));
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
        ol9 ol9Var = new ol9(getContext(), this.b);
        ol9Var.d = this.f;
        ol9Var.a(this.d);
        setImageDrawable(ol9Var);
    }

    public final void e(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        if (this.c) {
            ol9 ol9Var = new ol9(getContext(), i);
            ol9Var.d = this.f;
            ol9Var.a(this.d);
            gl.N3(this, ol9Var);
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
        animate.alpha(f).setDuration(320L).setInterpolator(q53.h).start();
    }

    public void setPremiumLocked(boolean z) {
        this.d = z;
        if (getDrawable() instanceof ol9) {
            ((ol9) getDrawable()).a(z);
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
        ysb ysbVar = this.h;
        if (z) {
            if (this.s) {
                i = ctb.Fi;
            } else {
                i = ctb.G6;
            }
            int w0 = ctb.w0(null, i, false);
            setBackground(ctb.Z(ctb.v(ctb.v0(this.f, ysbVar), ctb.p1(0.1f, w0)), ctb.p1(0.1f, w0), gl.M(this.e), gl.M(this.e)));
            setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            return;
        }
        setBackground(ctb.Z(ctb.v0(this.f, ysbVar), ctb.v0(ctb.i6, ysbVar), gl.M(this.e), gl.M(this.e)));
        setColorFilter(new PorterDuffColorFilter(ctb.v0(ctb.G6, ysbVar), PorterDuff.Mode.SRC_IN));
    }
}
