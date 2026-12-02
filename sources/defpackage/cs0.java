package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class cs0 extends ub9 {
    public final Context c;
    public kbb e;
    public cs0 f;
    public ns2 h;
    public boolean r;
    public final ds0 s;
    public final ArrayList d = new ArrayList();
    public final ArrayList n = new ArrayList();

    public cs0(ds0 ds0Var, Context context) {
        this.s = ds0Var;
        this.c = context;
        M();
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        t87 t87Var;
        TL_stories.StoryItem storyItem;
        kbb kbbVar = this.e;
        if (kbbVar != null && i >= 0 && i < kbbVar.i.size() && (t87Var = (t87) this.e.i.get(i)) != null && (storyItem = t87Var.l) != null) {
            return pf6.e0(storyItem.date, true);
        }
        return null;
    }

    @Override
    public final void G(mc9 mc9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = mc9Var.getChildAt(0).getMeasuredHeight();
        cs0 cs0Var = this.f;
        ds0 ds0Var = this.s;
        if (this == cs0Var) {
            i = ds0Var.e;
        } else {
            i = ds0Var.d;
        }
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = mc9Var.getMeasuredHeight() - mc9Var.getPaddingTop();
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
        qla qlaVar = this.s.a0;
        if (this.e != null && (X1 = zg7.s1(qlaVar.b).X1(Long.valueOf(qlaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
            return true;
        }
        return false;
    }

    public final void M() {
        int max;
        if (this.e != null) {
            ds0 ds0Var = this.s;
            if ((!ds0Var.J || (ds0Var.I && b() > 1)) && b() > 0) {
                boolean z = false;
                if (b() < 5) {
                    max = Math.max(1, b());
                    ds0Var.d = max;
                    if (max == 1) {
                        z = true;
                    }
                    ds0Var.I = z;
                } else if (ds0Var.I || (max = ds0Var.d) == 1) {
                    ds0Var.I = false;
                    max = Math.max(2, mka.p1);
                    ds0Var.d = max;
                }
                ds0Var.h.x1(max);
                ds0Var.J = true;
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
        kbb kbbVar = this.e;
        boolean A = op8.A(kbbVar);
        ds0 ds0Var = this.s;
        if (A) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = zg7.s1(this.e.c).O1().E(ds0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    wbb wbbVar = (wbb) E.get(i);
                    wdb wdbVar = wbbVar.c;
                    if (wdbVar != null && !wdbVar.g && TextUtils.equals(wdbVar.K0, kbbVar.E)) {
                        arrayList.add(wbbVar);
                    }
                }
            }
        }
        super.f();
        cs0 cs0Var = this.f;
        if (cs0Var != null) {
            cs0Var.f();
        }
        if (this != ds0Var.x) {
            M();
            ds0Var.c();
        }
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        if (this.e != null) {
            View view = pd9Var.a;
            if (!(view instanceof yoa)) {
                return;
            }
            yoa yoaVar = (yoa) view;
            yoaVar.e0 = true;
            ds0 ds0Var = this.s;
            ArrayList arrayList = this.d;
            if (i >= 0 && i < arrayList.size()) {
                wbb wbbVar = (wbb) arrayList.get(i);
                yoaVar.g0 = false;
                t87 t87Var = wbbVar.L;
                if (t87Var == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = wbbVar.a;
                    int i5 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i5;
                    tL_storyItem.id = i5;
                    tL_storyItem.attachPath = wbbVar.f;
                    t87 t87Var2 = new t87(this.e.c, tL_storyItem);
                    wbbVar.L = t87Var2;
                    t87Var2.m = wbbVar;
                    t87Var = t87Var2;
                }
                if (this == this.f) {
                    i4 = ds0Var.e;
                } else {
                    i4 = ds0Var.d;
                }
                yoaVar.k(i4, t87Var, false);
                yoaVar.e0 = true;
                yoaVar.setReorder(false);
                yoaVar.i(false, false);
                return;
            }
            int size = i - arrayList.size();
            if (size >= 0 && size < this.e.i.size()) {
                t87 t87Var3 = (t87) this.e.i.get(size);
                if (t87Var3 != null && this.e.m(t87Var3.e1())) {
                    z = true;
                } else {
                    z = false;
                }
                yoaVar.g0 = z;
                yoaVar.setReorder(true);
                if (this == this.f) {
                    i3 = ds0Var.e;
                } else {
                    i3 = ds0Var.d;
                }
                yoaVar.k(i3, t87Var3, false);
                qla qlaVar = ds0Var.a0;
                if (qlaVar.H.F1 && t87Var3 != null) {
                    yoaVar.i(qlaVar.c(t87Var3), true);
                    return;
                } else {
                    yoaVar.i(false, false);
                    return;
                }
            }
            yoaVar.g0 = false;
            if (this == this.f) {
                i2 = ds0Var.e;
            } else {
                i2 = ds0Var.d;
            }
            yoaVar.k(i2, null, false);
            yoaVar.e0 = true;
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        qla qlaVar = this.s.a0;
        if (this.h == null) {
            this.h = new ns2(viewGroup.getContext(), qlaVar.c);
        }
        yoa yoaVar = new yoa(this.c, this.h, qlaVar.b);
        yoaVar.x0 = true;
        yoaVar.setGradientView(null);
        yoaVar.e0 = true;
        return new pd9(yoaVar);
    }

    @Override
    public final void I() {
    }
}
