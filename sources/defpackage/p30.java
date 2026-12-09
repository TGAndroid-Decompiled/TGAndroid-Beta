package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class p30 extends gf9 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public n30 f;
    public boolean h;
    public final q30 n;

    public p30(q30 q30Var, Activity activity) {
        this.n = q30Var;
        this.c = activity;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        if (this.n.k2 && ig9Var.b() == 0) {
            return false;
        }
        return true;
    }

    public final void E(String str) {
        if (this.f != null) {
            Utilities.g.a(this.f);
            this.f = null;
        }
        if (str == null) {
            this.e = null;
            this.d.clear();
            f();
            return;
        }
        dr3 dr3Var = Utilities.g;
        n30 n30Var = new n30(this, str, (byte) 0);
        this.f = n30Var;
        dr3Var.c(n30Var, 300L);
    }

    @Override
    public final int b() {
        int size;
        q30 q30Var = this.n;
        boolean z = q30Var.k2;
        if (q30Var.l1) {
            size = this.d.size();
        } else if (q30Var.m2.size() > 1) {
            size = q30Var.m2.size();
        } else {
            return 0;
        }
        return size + (z ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (this.n.k2 && i == 0) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void f() {
        boolean z;
        boolean z2;
        super.f();
        q30 q30Var = this.n;
        View view = q30Var.k1;
        y20 y20Var = q30Var.n1;
        int i = 0;
        if (q30Var.m2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.h) {
            if (q30Var.m2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.h = z2;
            if (z2) {
                y20Var.setVisibility(0);
                y20Var.setTranslationY(bm.q.y);
                y20Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final p30 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        p30 p30Var = this.b;
                        switch (b) {
                            case 0:
                                p30Var.n.b.invalidate();
                                return;
                            default:
                                p30Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(t63.h).start();
            } else {
                y20Var.animate().translationY(bm.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final p30 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        p30 p30Var = this.b;
                        switch (b) {
                            case 0:
                                p30Var.n.b.invalidate();
                                return;
                            default:
                                p30Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(t63.h).withEndAction(new bz(this, (byte) 6)).start();
            }
        }
        int size = q30Var.m2.size();
        t20 t20Var = q30Var.t1;
        if (size > 1) {
            lxb.h(nwb.Gj, q30Var.H0, t20Var);
            view.setVisibility(0);
            y20Var.setPadding(0, y20Var.getPaddingTop(), 0, bm.M(231.0f));
        } else {
            lxb.h(nwb.Gj, q30Var.H0, t20Var);
            view.setVisibility(0);
            y20Var.setPadding(0, y20Var.getPaddingTop(), 0, 0);
        }
        q30Var.q1.setVisibility((q30Var.m1 && q30Var.p1.b() == 0) ? 8 : 8);
        q30Var.O0();
    }

    @Override
    public final void t(defpackage.ig9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p30.t(ig9, int):void");
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        int i2 = 1;
        if (i == 1) {
            q82 q82Var = new q82(activity, (byte) 3);
            q82Var.setTag(-33024);
            return new ig9(q82Var);
        }
        if (MediaController.z().D0 == null) {
            i2 = 0;
        }
        return new ig9(new r30(i2, this.n.H0, activity));
    }
}
