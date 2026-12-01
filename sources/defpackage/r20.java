package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class r20 extends tb9 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public p20 f;
    public boolean h;
    public final s20 n;

    public r20(s20 s20Var, Activity activity) {
        this.n = s20Var;
        this.c = activity;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        if (this.n.k2 && zc9Var.b() == 0) {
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
        zp3 zp3Var = Utilities.g;
        p20 p20Var = new p20(this, str, (byte) 0);
        this.f = p20Var;
        zp3Var.d(p20Var, 300L);
    }

    @Override
    public final int b() {
        int size;
        s20 s20Var = this.n;
        boolean z = s20Var.k2;
        if (s20Var.l1) {
            size = this.d.size();
        } else if (s20Var.m2.size() > 1) {
            size = s20Var.m2.size();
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
        s20 s20Var = this.n;
        View view = s20Var.k1;
        a20 a20Var = s20Var.n1;
        int i = 0;
        if (s20Var.m2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.h) {
            if (s20Var.m2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.h = z2;
            if (z2) {
                a20Var.setVisibility(0);
                a20Var.setTranslationY(gl.q.y);
                a20Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final r20 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        r20 r20Var = this.b;
                        switch (b) {
                            case 0:
                                r20Var.n.b.invalidate();
                                return;
                            default:
                                r20Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(q53.h).start();
            } else {
                a20Var.animate().translationY(gl.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final r20 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        r20 r20Var = this.b;
                        switch (b) {
                            case 0:
                                r20Var.n.b.invalidate();
                                return;
                            default:
                                r20Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(q53.h).withEndAction(new rz(this, (byte) 4)).start();
            }
        }
        int size = s20Var.m2.size();
        v10 v10Var = s20Var.t1;
        if (size > 1) {
            cub.h(etb.Ij, s20Var.H0, v10Var);
            view.setVisibility(0);
            a20Var.setPadding(0, a20Var.getPaddingTop(), 0, gl.M(231.0f));
        } else {
            cub.h(etb.Ij, s20Var.H0, v10Var);
            view.setVisibility(0);
            a20Var.setPadding(0, a20Var.getPaddingTop(), 0, 0);
        }
        s20Var.q1.setVisibility((s20Var.m1 && s20Var.p1.b() == 0) ? 8 : 8);
        s20Var.O0();
    }

    @Override
    public final void t(defpackage.zc9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r20.t(zc9, int):void");
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        int i2 = 1;
        if (i == 1) {
            u72 u72Var = new u72(activity, (byte) 3);
            u72Var.setTag(-33024);
            return new zc9(u72Var);
        }
        if (MediaController.z().D0 == null) {
            i2 = 0;
        }
        return new zc9(new t20(i2, this.n.H0, activity));
    }
}
