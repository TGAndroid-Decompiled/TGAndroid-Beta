package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class o30 extends xe9 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public m30 f;
    public boolean h;
    public final p30 n;

    public o30(p30 p30Var, Activity activity) {
        this.n = p30Var;
        this.c = activity;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (this.n.k2 && zf9Var.b() == 0) {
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
        cr3 cr3Var = Utilities.g;
        m30 m30Var = new m30(this, str, (byte) 0);
        this.f = m30Var;
        cr3Var.c(m30Var, 300L);
    }

    @Override
    public final int b() {
        int size;
        p30 p30Var = this.n;
        boolean z = p30Var.k2;
        if (p30Var.l1) {
            size = this.d.size();
        } else if (p30Var.m2.size() > 1) {
            size = p30Var.m2.size();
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
        p30 p30Var = this.n;
        View view = p30Var.k1;
        x20 x20Var = p30Var.n1;
        int i = 0;
        if (p30Var.m2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.h) {
            if (p30Var.m2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.h = z2;
            if (z2) {
                x20Var.setVisibility(0);
                x20Var.setTranslationY(am.q.y);
                x20Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final o30 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        o30 o30Var = this.b;
                        switch (b) {
                            case 0:
                                o30Var.n.b.invalidate();
                                return;
                            default:
                                o30Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(r63.h).start();
            } else {
                x20Var.animate().translationY(am.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final o30 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        o30 o30Var = this.b;
                        switch (b) {
                            case 0:
                                o30Var.n.b.invalidate();
                                return;
                            default:
                                o30Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(r63.h).withEndAction(new tz(this, (byte) 5)).start();
            }
        }
        int size = p30Var.m2.size();
        s20 s20Var = p30Var.t1;
        if (size > 1) {
            hxb.h(jwb.Gj, p30Var.H0, s20Var);
            view.setVisibility(0);
            x20Var.setPadding(0, x20Var.getPaddingTop(), 0, am.M(231.0f));
        } else {
            hxb.h(jwb.Gj, p30Var.H0, s20Var);
            view.setVisibility(0);
            x20Var.setPadding(0, x20Var.getPaddingTop(), 0, 0);
        }
        p30Var.q1.setVisibility((p30Var.m1 && p30Var.p1.b() == 0) ? 8 : 8);
        p30Var.O0();
    }

    @Override
    public final void t(defpackage.zf9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o30.t(zf9, int):void");
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        int i2 = 1;
        if (i == 1) {
            n82 n82Var = new n82(activity, (byte) 3);
            n82Var.setTag(-33024);
            return new zf9(n82Var);
        }
        if (MediaController.y().D0 == null) {
            i2 = 0;
        }
        return new zf9(new q30(i2, this.n.H0, activity));
    }
}
