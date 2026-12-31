package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class d40 extends qb9 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public b40 f;
    public boolean h;
    public final e40 n;

    public d40(e40 e40Var, Activity activity) {
        this.n = e40Var;
        this.c = activity;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        if (this.n.n2 && rc9Var.b() == 0) {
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
        tq3 tq3Var = Utilities.g;
        b40 b40Var = new b40(this, str, (byte) 0);
        this.f = b40Var;
        tq3Var.c(b40Var, 300L);
    }

    @Override
    public final int b() {
        int size;
        e40 e40Var = this.n;
        boolean z = e40Var.n2;
        if (e40Var.o1) {
            size = this.d.size();
        } else if (e40Var.p2.size() > 1) {
            size = e40Var.p2.size();
        } else {
            return 0;
        }
        return size + (z ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (this.n.n2 && i == 0) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void f() {
        boolean z;
        boolean z2;
        super.f();
        e40 e40Var = this.n;
        View view = e40Var.n1;
        m30 m30Var = e40Var.q1;
        int i = 0;
        if (e40Var.p2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.h) {
            if (e40Var.p2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.h = z2;
            if (z2) {
                m30Var.setVisibility(0);
                m30Var.setTranslationY(pm.q.y);
                m30Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final d40 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        d40 d40Var = this.b;
                        switch (b) {
                            case 0:
                                d40Var.n.b.invalidate();
                                return;
                            default:
                                d40Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(t43.h).start();
            } else {
                m30Var.animate().translationY(pm.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final d40 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        d40 d40Var = this.b;
                        switch (b) {
                            case 0:
                                d40Var.n.b.invalidate();
                                return;
                            default:
                                d40Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(t43.h).withEndAction(new mz(this, (byte) 7)).start();
            }
        }
        int size = e40Var.p2.size();
        h30 h30Var = e40Var.w1;
        if (size > 1) {
            bwe.h(ave.Aj, e40Var.K0, h30Var);
            view.setVisibility(0);
            m30Var.setPadding(0, m30Var.getPaddingTop(), 0, pm.M(231.0f));
        } else {
            bwe.h(ave.Aj, e40Var.K0, h30Var);
            view.setVisibility(0);
            m30Var.setPadding(0, m30Var.getPaddingTop(), 0, 0);
        }
        e40Var.t1.setVisibility((e40Var.p1 && e40Var.s1.b() == 0) ? 8 : 8);
        e40Var.P0();
    }

    @Override
    public final void t(defpackage.rc9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d40.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        int i2 = 1;
        if (i == 1) {
            b72 b72Var = new b72(activity, (byte) 3);
            b72Var.setTag(-33024);
            return new rc9(b72Var);
        }
        if (MediaController.x().G0 == null) {
            i2 = 0;
        }
        return new rc9(new f40(i2, this.n.K0, activity));
    }
}
