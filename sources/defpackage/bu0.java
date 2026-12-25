package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public abstract class bu0 extends cn9 {
    public final Context c;
    public hob e;
    public ov2 f;
    public boolean n;
    public final cu0 r;
    public final ArrayList d = new ArrayList();
    public final ArrayList h = new ArrayList();

    public bu0(cu0 cu0Var, Context context) {
        this.r = cu0Var;
        this.c = context;
        M();
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        qh7 qh7Var;
        TL_stories.StoryItem storyItem;
        hob hobVar = this.e;
        if (hobVar != null && i >= 0 && i < hobVar.i.size() && (qh7Var = (qh7) this.e.i.get(i)) != null && (storyItem = qh7Var.l) != null) {
            return uo6.e0(storyItem.date, true);
        }
        return null;
    }

    @Override
    public final void G(un9 un9Var, float f, int[] iArr) {
        int measuredHeight = un9Var.getChildAt(0).getMeasuredHeight();
        cu0 cu0Var = this.r;
        int i = measuredHeight + cu0Var.f.b;
        int i2 = cu0Var.b;
        int ceil = (int) (Math.ceil(b() / i2) * i);
        int measuredHeight2 = un9Var.getMeasuredHeight() - un9Var.getPaddingTop();
        if (i == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
            return;
        }
        float f2 = f * (ceil - measuredHeight2);
        iArr[0] = ((int) (f2 / i)) * i2;
        iArr[1] = ((int) f2) % i;
    }

    public final boolean L(int i) {
        TLRPC.User b2;
        cya cyaVar = this.r.J;
        if (this.e != null && (b2 = cq7.w1(cyaVar.b).b2(Long.valueOf(cyaVar.d))) != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit) {
            return true;
        }
        return false;
    }

    public final void M() {
        if (this.e != null) {
            cu0 cu0Var = this.r;
            if ((!cu0Var.H || (cu0Var.y && b() > 1)) && b() > 0) {
                boolean z = false;
                if (b() < 5) {
                    int max = Math.max(1, b());
                    cu0Var.b = max;
                    if (max == 1) {
                        z = true;
                    }
                    cu0Var.y = z;
                } else if (cu0Var.y || cu0Var.b == 1) {
                    cu0Var.y = false;
                    cu0Var.b = Utilities.j(xwa.q1, 6, 2);
                }
                ci5 ci5Var = cu0Var.h;
                if (ci5Var != null) {
                    ci5Var.c();
                }
                cu0Var.d.x1(cu0Var.b);
                cu0Var.H = true;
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
        hob hobVar = this.e;
        boolean B = k09.B(hobVar);
        cu0 cu0Var = this.r;
        if (B) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = cq7.w1(this.e.c).S1().E(cu0Var.J.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    tob tobVar = (tob) E.get(i);
                    crb crbVar = tobVar.c;
                    if (crbVar != null && !crbVar.g && TextUtils.equals(crbVar.K0, hobVar.E)) {
                        arrayList.add(tobVar);
                    }
                }
            }
        }
        super.f();
        M();
        int i2 = cu0.K;
        cu0Var.c();
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        if (this.e != null) {
            View view = vo9Var.a;
            if (!(view instanceof d1b)) {
                return;
            }
            d1b d1bVar = (d1b) view;
            d1bVar.h0 = true;
            ArrayList arrayList = this.d;
            cu0 cu0Var = this.r;
            if (i >= 0 && i < arrayList.size()) {
                tob tobVar = (tob) arrayList.get(i);
                d1bVar.j0 = false;
                qh7 qh7Var = tobVar.O;
                if (qh7Var == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = tobVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i2;
                    tL_storyItem.id = i2;
                    tL_storyItem.attachPath = tobVar.f;
                    qh7 qh7Var2 = new qh7(this.e.c, tL_storyItem);
                    tobVar.O = qh7Var2;
                    qh7Var2.m = tobVar;
                    qh7Var = qh7Var2;
                }
                d1bVar.k(cu0Var.b, qh7Var, false);
                d1bVar.h0 = true;
                d1bVar.setReorder(false);
                d1bVar.j(false, false);
                return;
            }
            int size = i - arrayList.size();
            if (size >= 0 && size < this.e.i.size()) {
                qh7 qh7Var3 = (qh7) this.e.i.get(size);
                if (qh7Var3 != null && this.e.m(qh7Var3.i1())) {
                    z = true;
                } else {
                    z = false;
                }
                d1bVar.j0 = z;
                d1bVar.setReorder(true);
                d1bVar.k(cu0Var.b, qh7Var3, false);
                cya cyaVar = cu0Var.J;
                if (cyaVar.L.r1 && qh7Var3 != null) {
                    d1bVar.j(cyaVar.c(qh7Var3), true);
                    return;
                } else {
                    d1bVar.j(false, false);
                    return;
                }
            }
            d1bVar.j0 = false;
            d1bVar.k(cu0Var.b, null, false);
            d1bVar.h0 = true;
        }
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        cya cyaVar = this.r.J;
        if (this.f == null) {
            this.f = new ov2(viewGroup.getContext(), cyaVar.c);
        }
        d1b d1bVar = new d1b(this.c, this.f, cyaVar.b);
        d1bVar.setSpaced(true);
        d1bVar.A0 = true;
        d1bVar.setGradientView(null);
        d1bVar.h0 = true;
        return new vo9(d1bVar);
    }

    @Override
    public final void I() {
    }
}
