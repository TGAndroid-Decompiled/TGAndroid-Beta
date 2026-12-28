package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
public final class i40 extends jf9 {
    public final Activity c;
    public ArrayList d = new ArrayList();
    public String e;
    public g40 f;
    public boolean h;
    public final j40 n;

    public i40(j40 j40Var, Activity activity) {
        this.n = j40Var;
        this.c = activity;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        if (this.n.n2 && kg9Var.b() == 0) {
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
        is3 is3Var = Utilities.g;
        g40 g40Var = new g40(this, str, (byte) 0);
        this.f = g40Var;
        is3Var.c(g40Var, 300L);
    }

    @Override
    public final int b() {
        int size;
        j40 j40Var = this.n;
        boolean z = j40Var.n2;
        if (j40Var.o1) {
            size = this.d.size();
        } else if (j40Var.p2.size() > 1) {
            size = j40Var.p2.size();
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
        j40 j40Var = this.n;
        View view = j40Var.n1;
        r30 r30Var = j40Var.q1;
        int i = 0;
        if (j40Var.p2.size() > 1) {
            z = true;
        } else {
            z = false;
        }
        if (z != this.h) {
            if (j40Var.p2.size() > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.h = z2;
            if (z2) {
                r30Var.setVisibility(0);
                r30Var.setTranslationY(nm.q.y);
                r30Var.animate().translationY(0.0f).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final i40 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        i40 i40Var = this.b;
                        switch (b) {
                            case 0:
                                i40Var.n.b.invalidate();
                                return;
                            default:
                                i40Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(h63.h).start();
            } else {
                r30Var.animate().translationY(nm.q.y).setUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) {
                    public final i40 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        byte b = r2;
                        i40 i40Var = this.b;
                        switch (b) {
                            case 0:
                                i40Var.n.b.invalidate();
                                return;
                            default:
                                i40Var.n.b.invalidate();
                                return;
                        }
                    }
                }).setDuration(420L).setInterpolator(h63.h).withEndAction(new qz(this, (byte) 7)).start();
            }
        }
        int size = j40Var.p2.size();
        m30 m30Var = j40Var.w1;
        if (size > 1) {
            cke.h(aje.Aj, j40Var.K0, m30Var);
            view.setVisibility(0);
            r30Var.setPadding(0, r30Var.getPaddingTop(), 0, nm.M(231.0f));
        } else {
            cke.h(aje.Aj, j40Var.K0, m30Var);
            view.setVisibility(0);
            r30Var.setPadding(0, r30Var.getPaddingTop(), 0, 0);
        }
        j40Var.t1.setVisibility((j40Var.p1 && j40Var.s1.b() == 0) ? 8 : 8);
        j40Var.P0();
    }

    @Override
    public final void t(defpackage.kg9 r10, int r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i40.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        Activity activity = this.c;
        int i2 = 1;
        if (i == 1) {
            g82 g82Var = new g82(activity, (byte) 3);
            g82Var.setTag(-33024);
            return new kg9(g82Var);
        }
        if (MediaController.x().G0 == null) {
            i2 = 0;
        }
        return new kg9(new k40(i2, this.n.K0, activity));
    }
}
