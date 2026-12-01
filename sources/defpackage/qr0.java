package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class qr0 extends cb9 {
    public final Context c;
    public rab e;
    public qr0 f;
    public as2 h;
    public boolean r;
    public final rr0 s;
    public final ArrayList d = new ArrayList();
    public final ArrayList n = new ArrayList();

    public qr0(rr0 rr0Var, Context context) {
        this.s = rr0Var;
        this.c = context;
        M();
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        z77 z77Var;
        TL_stories.StoryItem storyItem;
        rab rabVar = this.e;
        if (rabVar != null && i >= 0 && i < rabVar.i.size() && (z77Var = (z77) this.e.i.get(i)) != null && (storyItem = z77Var.l) != null) {
            return ue6.e0(storyItem.date, true);
        }
        return null;
    }

    @Override
    public final void G(ub9 ub9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = ub9Var.getChildAt(0).getMeasuredHeight();
        qr0 qr0Var = this.f;
        rr0 rr0Var = this.s;
        if (this == qr0Var) {
            i = rr0Var.e;
        } else {
            i = rr0Var.d;
        }
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = ub9Var.getMeasuredHeight() - ub9Var.getPaddingTop();
        if (measuredHeight == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
            return;
        }
        float f2 = f * (ceil - measuredHeight2);
        iArr[0] = ((int) (f2 / measuredHeight)) * i;
        iArr[1] = ((int) f2) % measuredHeight;
    }

    public final boolean L(int i) {
        TLRPC.User X1;
        bla blaVar = this.s.a0;
        if (this.e != null && (X1 = fg7.s1(blaVar.b).X1(Long.valueOf(blaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
            return true;
        }
        return false;
    }

    public final void M() {
        int max;
        if (this.e != null) {
            rr0 rr0Var = this.s;
            if ((!rr0Var.J || (rr0Var.I && b() > 1)) && b() > 0) {
                boolean z = false;
                if (b() < 5) {
                    max = Math.max(1, b());
                    rr0Var.d = max;
                    if (max == 1) {
                        z = true;
                    }
                    rr0Var.I = z;
                } else if (rr0Var.I || (max = rr0Var.d) == 1) {
                    rr0Var.I = false;
                    max = Math.max(2, wja.q1);
                    rr0Var.d = max;
                }
                rr0Var.h.x1(max);
                rr0Var.J = true;
            }
        }
    }

    @Override
    public final int b() {
        if (this.e == null) {
            return 0;
        }
        return this.e.i.size() + this.d.size();
    }

    @Override
    public final int d(int i) {
        return 19;
    }

    @Override
    public final int e() {
        return b();
    }

    @Override
    public void f() {
        rab rabVar = this.e;
        boolean A = zo8.A(rabVar);
        rr0 rr0Var = this.s;
        if (A) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = fg7.s1(this.e.c).O1().E(rr0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    dbb dbbVar = (dbb) E.get(i);
                    ddb ddbVar = dbbVar.c;
                    if (ddbVar != null && !ddbVar.g && TextUtils.equals(ddbVar.K0, rabVar.E)) {
                        arrayList.add(dbbVar);
                    }
                }
            }
        }
        super.f();
        qr0 qr0Var = this.f;
        if (qr0Var != null) {
            qr0Var.f();
        }
        if (this != rr0Var.x) {
            M();
            rr0Var.c();
        }
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        if (this.e != null) {
            View view = zc9Var.a;
            if (!(view instanceof joa)) {
                return;
            }
            joa joaVar = (joa) view;
            joaVar.e0 = true;
            rr0 rr0Var = this.s;
            ArrayList arrayList = this.d;
            if (i >= 0 && i < arrayList.size()) {
                dbb dbbVar = (dbb) arrayList.get(i);
                joaVar.g0 = false;
                z77 z77Var = dbbVar.L;
                if (z77Var == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = dbbVar.a;
                    int i5 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i5;
                    tL_storyItem.id = i5;
                    tL_storyItem.attachPath = dbbVar.f;
                    z77 z77Var2 = new z77(this.e.c, tL_storyItem);
                    dbbVar.L = z77Var2;
                    z77Var2.m = dbbVar;
                    z77Var = z77Var2;
                }
                if (this == this.f) {
                    i4 = rr0Var.e;
                } else {
                    i4 = rr0Var.d;
                }
                joaVar.k(i4, z77Var, false);
                joaVar.e0 = true;
                joaVar.setReorder(false);
                joaVar.i(false, false);
                return;
            }
            int size = i - arrayList.size();
            if (size >= 0 && size < this.e.i.size()) {
                z77 z77Var3 = (z77) this.e.i.get(size);
                if (z77Var3 != null && this.e.m(z77Var3.e1())) {
                    z = true;
                } else {
                    z = false;
                }
                joaVar.g0 = z;
                joaVar.setReorder(true);
                if (this == this.f) {
                    i3 = rr0Var.e;
                } else {
                    i3 = rr0Var.d;
                }
                joaVar.k(i3, z77Var3, false);
                bla blaVar = rr0Var.a0;
                if (blaVar.H.F1 && z77Var3 != null) {
                    joaVar.i(blaVar.c(z77Var3), true);
                    return;
                } else {
                    joaVar.i(false, false);
                    return;
                }
            }
            joaVar.g0 = false;
            if (this == this.f) {
                i2 = rr0Var.e;
            } else {
                i2 = rr0Var.d;
            }
            joaVar.k(i2, null, false);
            joaVar.e0 = true;
        }
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        bla blaVar = this.s.a0;
        if (this.h == null) {
            this.h = new as2(viewGroup.getContext(), blaVar.c);
        }
        joa joaVar = new joa(this.c, this.h, blaVar.b);
        joaVar.x0 = true;
        joaVar.setGradientView(null);
        joaVar.e0 = true;
        return new zc9(joaVar);
    }

    @Override
    public final void I() {
    }
}
