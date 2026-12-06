package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class k30 extends be9 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public i30 f;
    public boolean h;
    public final l30 n;

    public k30(l30 l30Var, Activity activity) {
        this.n = l30Var;
        this.c = activity;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        if (this.n.k2 && ef9Var.b() == 0) {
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
        ar3 ar3Var = Utilities.g;
        i30 i30Var = new i30(this, str, (byte) 0);
        this.f = i30Var;
        ar3Var.c(i30Var, 300L);
    }

    @Override
    public final int b() {
        int size;
        l30 l30Var = this.n;
        boolean z = l30Var.k2;
        if (l30Var.l1) {
            size = this.d.size();
        } else if (l30Var.m2.size() > 1) {
            size = l30Var.m2.size();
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
        l30 l30Var = this.n;
        View view = l30Var.k1;
        t20 t20Var = l30Var.n1;
        int i = 0;
        if (l30Var.m2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.h) {
            if (l30Var.m2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.h = z2;
            if (z2) {
                t20Var.setVisibility(0);
                t20Var.setTranslationY(ul.q.y);
                t20Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final k30 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        k30 k30Var = this.b;
                        switch (b) {
                            case 0:
                                k30Var.n.b.invalidate();
                                return;
                            default:
                                k30Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(n63.h).start();
            } else {
                t20Var.animate().translationY(ul.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final k30 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        k30 k30Var = this.b;
                        switch (b) {
                            case 0:
                                k30Var.n.b.invalidate();
                                return;
                            default:
                                k30Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(n63.h).withEndAction(new k00(this, (byte) 4)).start();
            }
        }
        int size = l30Var.m2.size();
        o20 o20Var = l30Var.t1;
        if (size > 1) {
            qwb.h(svb.Gj, l30Var.H0, o20Var);
            view.setVisibility(0);
            t20Var.setPadding(0, t20Var.getPaddingTop(), 0, ul.M(231.0f));
        } else {
            qwb.h(svb.Gj, l30Var.H0, o20Var);
            view.setVisibility(0);
            t20Var.setPadding(0, t20Var.getPaddingTop(), 0, 0);
        }
        l30Var.q1.setVisibility((l30Var.m1 && l30Var.p1.b() == 0) ? 8 : 8);
        l30Var.O0();
    }

    @Override
    public final void t(defpackage.ef9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k30.t(ef9, int):void");
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        int i2 = 1;
        if (i == 1) {
            m82 m82Var = new m82(activity, (byte) 3);
            m82Var.setTag(-33024);
            return new ef9(m82Var);
        }
        if (MediaController.z().D0 == null) {
            i2 = 0;
        }
        return new ef9(new m30(i2, this.n.H0, activity));
    }
}
