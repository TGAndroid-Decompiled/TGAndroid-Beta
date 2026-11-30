package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class fr0 extends z99 {
    public final Context c;
    public m9b e;
    public fr0 f;
    public hr2 h;
    public boolean r;
    public final gr0 s;
    public final ArrayList d = new ArrayList();
    public final ArrayList n = new ArrayList();

    public fr0(gr0 gr0Var, Context context) {
        this.s = gr0Var;
        this.c = context;
        M();
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        a77 a77Var;
        TL_stories.StoryItem storyItem;
        m9b m9bVar = this.e;
        if (m9bVar != null && i >= 0 && i < m9bVar.i.size() && (a77Var = (a77) this.e.i.get(i)) != null && (storyItem = a77Var.l) != null) {
            return xd6.e0(storyItem.date, true);
        }
        return null;
    }

    @Override
    public final void G(ra9 ra9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = ra9Var.getChildAt(0).getMeasuredHeight();
        fr0 fr0Var = this.f;
        gr0 gr0Var = this.s;
        if (this == fr0Var) {
            i = gr0Var.e;
        } else {
            i = gr0Var.d;
        }
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = ra9Var.getMeasuredHeight() - ra9Var.getPaddingTop();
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
        vja vjaVar = this.s.a0;
        if (this.e != null && (X1 = ef7.s1(vjaVar.b).X1(Long.valueOf(vjaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
            return true;
        }
        return false;
    }

    public final void M() {
        int max;
        if (this.e != null) {
            gr0 gr0Var = this.s;
            if ((!gr0Var.J || (gr0Var.I && b() > 1)) && b() > 0) {
                boolean z = false;
                if (b() < 5) {
                    max = Math.max(1, b());
                    gr0Var.d = max;
                    if (max == 1) {
                        z = true;
                    }
                    gr0Var.I = z;
                } else if (gr0Var.I || (max = gr0Var.d) == 1) {
                    gr0Var.I = false;
                    max = Math.max(2, qia.q1);
                    gr0Var.d = max;
                }
                gr0Var.h.x1(max);
                gr0Var.J = true;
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
        m9b m9bVar = this.e;
        boolean A = tn8.A(m9bVar);
        gr0 gr0Var = this.s;
        if (A) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = ef7.s1(this.e.c).O1().E(gr0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    y9b y9bVar = (y9b) E.get(i);
                    zbb zbbVar = y9bVar.c;
                    if (zbbVar != null && !zbbVar.g && TextUtils.equals(zbbVar.K0, m9bVar.E)) {
                        arrayList.add(y9bVar);
                    }
                }
            }
        }
        super.f();
        fr0 fr0Var = this.f;
        if (fr0Var != null) {
            fr0Var.f();
        }
        if (this != gr0Var.x) {
            M();
            gr0Var.c();
        }
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        if (this.e != null) {
            View view = ub9Var.a;
            if (!(view instanceof cna)) {
                return;
            }
            cna cnaVar = (cna) view;
            cnaVar.e0 = true;
            gr0 gr0Var = this.s;
            ArrayList arrayList = this.d;
            if (i >= 0 && i < arrayList.size()) {
                y9b y9bVar = (y9b) arrayList.get(i);
                cnaVar.g0 = false;
                a77 a77Var = y9bVar.L;
                if (a77Var == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = y9bVar.a;
                    int i5 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i5;
                    tL_storyItem.id = i5;
                    tL_storyItem.attachPath = y9bVar.f;
                    a77 a77Var2 = new a77(this.e.c, tL_storyItem);
                    y9bVar.L = a77Var2;
                    a77Var2.m = y9bVar;
                    a77Var = a77Var2;
                }
                if (this == this.f) {
                    i4 = gr0Var.e;
                } else {
                    i4 = gr0Var.d;
                }
                cnaVar.k(i4, a77Var, false);
                cnaVar.e0 = true;
                cnaVar.setReorder(false);
                cnaVar.i(false, false);
                return;
            }
            int size = i - arrayList.size();
            if (size >= 0 && size < this.e.i.size()) {
                a77 a77Var3 = (a77) this.e.i.get(size);
                if (a77Var3 != null && this.e.m(a77Var3.e1())) {
                    z = true;
                } else {
                    z = false;
                }
                cnaVar.g0 = z;
                cnaVar.setReorder(true);
                if (this == this.f) {
                    i3 = gr0Var.e;
                } else {
                    i3 = gr0Var.d;
                }
                cnaVar.k(i3, a77Var3, false);
                vja vjaVar = gr0Var.a0;
                if (vjaVar.H.F1 && a77Var3 != null) {
                    cnaVar.i(vjaVar.c(a77Var3), true);
                    return;
                } else {
                    cnaVar.i(false, false);
                    return;
                }
            }
            cnaVar.g0 = false;
            if (this == this.f) {
                i2 = gr0Var.e;
            } else {
                i2 = gr0Var.d;
            }
            cnaVar.k(i2, null, false);
            cnaVar.e0 = true;
        }
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        vja vjaVar = this.s.a0;
        if (this.h == null) {
            this.h = new hr2(viewGroup.getContext(), vjaVar.c);
        }
        cna cnaVar = new cna(this.c, this.h, vjaVar.b);
        cnaVar.x0 = true;
        cnaVar.setGradientView(null);
        cnaVar.e0 = true;
        return new ub9(cnaVar);
    }

    @Override
    public final void I() {
    }
}
