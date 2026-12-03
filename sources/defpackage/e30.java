package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class e30 extends kc9 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public c30 f;
    public boolean h;
    public final f30 n;

    public e30(f30 f30Var, Activity activity) {
        this.n = f30Var;
        this.c = activity;
    }

    @Override
    public final boolean D(od9 od9Var) {
        if (this.n.k2 && od9Var.b() == 0) {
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
        uq3 uq3Var = Utilities.g;
        c30 c30Var = new c30(this, str, (byte) 0);
        this.f = c30Var;
        uq3Var.d(c30Var, 300L);
    }

    @Override
    public final int b() {
        int size;
        f30 f30Var = this.n;
        boolean z = f30Var.k2;
        if (f30Var.l1) {
            size = this.d.size();
        } else if (f30Var.m2.size() > 1) {
            size = f30Var.m2.size();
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
        f30 f30Var = this.n;
        View view = f30Var.k1;
        n20 n20Var = f30Var.n1;
        int i = 0;
        if (f30Var.m2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.h) {
            if (f30Var.m2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.h = z2;
            if (z2) {
                n20Var.setVisibility(0);
                n20Var.setTranslationY(ol.q.y);
                n20Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final e30 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        e30 e30Var = this.b;
                        switch (b) {
                            case 0:
                                e30Var.n.b.invalidate();
                                return;
                            default:
                                e30Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(j63.h).start();
            } else {
                n20Var.animate().translationY(ol.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final e30 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        e30 e30Var = this.b;
                        switch (b) {
                            case 0:
                                e30Var.n.b.invalidate();
                                return;
                            default:
                                e30Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(j63.h).withEndAction(new e00(this, (byte) 4)).start();
            }
        }
        int size = f30Var.m2.size();
        i20 i20Var = f30Var.t1;
        if (size > 1) {
            uub.h(wtb.Ij, f30Var.H0, i20Var);
            view.setVisibility(0);
            n20Var.setPadding(0, n20Var.getPaddingTop(), 0, ol.M(231.0f));
        } else {
            uub.h(wtb.Ij, f30Var.H0, i20Var);
            view.setVisibility(0);
            n20Var.setPadding(0, n20Var.getPaddingTop(), 0, 0);
        }
        f30Var.q1.setVisibility((f30Var.m1 && f30Var.p1.b() == 0) ? 8 : 8);
        f30Var.O0();
    }

    @Override
    public final void t(defpackage.od9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e30.t(od9, int):void");
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        int i2 = 1;
        if (i == 1) {
            h82 h82Var = new h82(activity, (byte) 3);
            h82Var.setTag(-33024);
            return new od9(h82Var);
        }
        if (MediaController.y().D0 == null) {
            i2 = 0;
        }
        return new od9(new g30(i2, this.n.H0, activity));
    }
}
