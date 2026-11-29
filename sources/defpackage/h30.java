package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class h30 extends t99 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public f30 f;
    public boolean h;
    public final i30 n;

    public h30(i30 i30Var, Activity activity) {
        this.n = i30Var;
        this.c = activity;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (this.n.o2 && xa9Var.b() == 0) {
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
        aq3 aq3Var = Utilities.g;
        f30 f30Var = new f30(this, str, (byte) 0);
        this.f = f30Var;
        aq3Var.d(f30Var, 300L);
    }

    @Override
    public final int b() {
        int size;
        i30 i30Var = this.n;
        boolean z = i30Var.o2;
        if (i30Var.p1) {
            size = this.d.size();
        } else if (i30Var.q2.size() > 1) {
            size = i30Var.q2.size();
        } else {
            return 0;
        }
        return size + (z ? 1 : 0);
    }

    @Override
    public final int d(int i) {
        if (this.n.o2 && i == 0) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void f() {
        boolean z;
        boolean z2;
        super.f();
        i30 i30Var = this.n;
        View view = i30Var.o1;
        p20 p20Var = i30Var.r1;
        int i = 0;
        if (i30Var.q2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.h) {
            if (i30Var.q2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.h = z2;
            if (z2) {
                p20Var.setVisibility(0);
                p20Var.setTranslationY(hm.q.y);
                p20Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final h30 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        h30 h30Var = this.b;
                        switch (b) {
                            case 0:
                                h30Var.n.b.invalidate();
                                return;
                            default:
                                h30Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(r53.h).start();
            } else {
                p20Var.animate().translationY(hm.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final h30 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        h30 h30Var = this.b;
                        switch (b) {
                            case 0:
                                h30Var.n.b.invalidate();
                                return;
                            default:
                                h30Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(r53.h).withEndAction(new f00(this, (byte) 4)).start();
            }
        }
        int size = i30Var.q2.size();
        k20 k20Var = i30Var.x1;
        if (size > 1) {
            asb.h(brb.Ij, i30Var.J0, k20Var);
            view.setVisibility(0);
            p20Var.setPadding(0, p20Var.getPaddingTop(), 0, hm.L(231.0f));
        } else {
            asb.h(brb.Ij, i30Var.J0, k20Var);
            view.setVisibility(0);
            p20Var.setPadding(0, p20Var.getPaddingTop(), 0, 0);
        }
        i30Var.u1.setVisibility((i30Var.q1 && i30Var.t1.b() == 0) ? 8 : 8);
        i30Var.U0();
    }

    @Override
    public final void t(defpackage.xa9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h30.t(xa9, int):void");
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        int i2 = 1;
        if (i == 1) {
            w72 w72Var = new w72(activity, (byte) 3);
            w72Var.setTag(-33024);
            return new xa9(w72Var);
        }
        if (MediaController.z().D0 == null) {
            i2 = 0;
        }
        return new xa9(new j30(i2, this.n.J0, activity));
    }
}
