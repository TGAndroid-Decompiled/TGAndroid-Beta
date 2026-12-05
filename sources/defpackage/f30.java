package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class f30 extends sd9 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public d30 f;
    public boolean h;
    public final g30 n;

    public f30(g30 g30Var, Activity activity) {
        this.n = g30Var;
        this.c = activity;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        if (this.n.k2 && ue9Var.b() == 0) {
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
        vq3 vq3Var = Utilities.g;
        d30 d30Var = new d30(this, str, (byte) 0);
        this.f = d30Var;
        vq3Var.c(d30Var, 300L);
    }

    @Override
    public final int b() {
        int size;
        g30 g30Var = this.n;
        boolean z = g30Var.k2;
        if (g30Var.l1) {
            size = this.d.size();
        } else if (g30Var.m2.size() > 1) {
            size = g30Var.m2.size();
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
        g30 g30Var = this.n;
        View view = g30Var.k1;
        o20 o20Var = g30Var.n1;
        int i = 0;
        if (g30Var.m2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.h) {
            if (g30Var.m2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.h = z2;
            if (z2) {
                o20Var.setVisibility(0);
                o20Var.setTranslationY(pl.q.y);
                o20Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final f30 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        f30 f30Var = this.b;
                        switch (b) {
                            case 0:
                                f30Var.n.b.invalidate();
                                return;
                            default:
                                f30Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(j63.h).start();
            } else {
                o20Var.animate().translationY(pl.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final f30 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        f30 f30Var = this.b;
                        switch (b) {
                            case 0:
                                f30Var.n.b.invalidate();
                                return;
                            default:
                                f30Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(j63.h).withEndAction(new f00(this, (byte) 4)).start();
            }
        }
        int size = g30Var.m2.size();
        j20 j20Var = g30Var.t1;
        if (size > 1) {
            jwb.h(lvb.Ij, g30Var.H0, j20Var);
            view.setVisibility(0);
            o20Var.setPadding(0, o20Var.getPaddingTop(), 0, pl.M(231.0f));
        } else {
            jwb.h(lvb.Ij, g30Var.H0, j20Var);
            view.setVisibility(0);
            o20Var.setPadding(0, o20Var.getPaddingTop(), 0, 0);
        }
        g30Var.q1.setVisibility((g30Var.m1 && g30Var.p1.b() == 0) ? 8 : 8);
        g30Var.O0();
    }

    @Override
    public final void t(defpackage.ue9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f30.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        int i2 = 1;
        if (i == 1) {
            h82 h82Var = new h82(activity, (byte) 3);
            h82Var.setTag(-33024);
            return new ue9(h82Var);
        }
        if (MediaController.z().D0 == null) {
            i2 = 0;
        }
        return new ue9(new h30(i2, this.n.H0, activity));
    }
}
