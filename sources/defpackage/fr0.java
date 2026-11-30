package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class fr0 extends t89 {
    public final Context c;
    public f8b e;
    public fr0 f;
    public ce4 h;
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
    public final boolean D(na9 na9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        y57 y57Var;
        TL_stories.StoryItem storyItem;
        f8b f8bVar = this.e;
        if (f8bVar != null && i >= 0 && i < f8bVar.i.size() && (y57Var = (y57) this.e.i.get(i)) != null && (storyItem = y57Var.l) != null) {
            return sc6.e0(storyItem.date, true);
        }
        return null;
    }

    @Override
    public final void G(l99 l99Var, float f, int[] iArr) {
        int i;
        int measuredHeight = l99Var.getChildAt(0).getMeasuredHeight();
        fr0 fr0Var = this.f;
        gr0 gr0Var = this.s;
        if (this == fr0Var) {
            i = gr0Var.e;
        } else {
            i = gr0Var.d;
        }
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = l99Var.getMeasuredHeight() - l99Var.getPaddingTop();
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
        oia oiaVar = this.s.a0;
        if (this.e != null && (X1 = ce7.s1(oiaVar.b).X1(Long.valueOf(oiaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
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
                    max = Math.max(2, kha.q1);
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
        f8b f8bVar = this.e;
        boolean A = km8.A(f8bVar);
        gr0 gr0Var = this.s;
        if (A) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = ce7.s1(this.e.c).O1().E(gr0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    r8b r8bVar = (r8b) E.get(i);
                    rab rabVar = r8bVar.c;
                    if (rabVar != null && !rabVar.g && TextUtils.equals(rabVar.K0, f8bVar.E)) {
                        arrayList.add(r8bVar);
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
    public final void t(na9 na9Var, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        if (this.e != null) {
            View view = na9Var.a;
            if (!(view instanceof vla)) {
                return;
            }
            vla vlaVar = (vla) view;
            vlaVar.e0 = true;
            gr0 gr0Var = this.s;
            ArrayList arrayList = this.d;
            if (i >= 0 && i < arrayList.size()) {
                r8b r8bVar = (r8b) arrayList.get(i);
                vlaVar.g0 = false;
                y57 y57Var = r8bVar.L;
                if (y57Var == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = r8bVar.a;
                    int i5 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i5;
                    tL_storyItem.id = i5;
                    tL_storyItem.attachPath = r8bVar.f;
                    y57 y57Var2 = new y57(this.e.c, tL_storyItem);
                    r8bVar.L = y57Var2;
                    y57Var2.m = r8bVar;
                    y57Var = y57Var2;
                }
                if (this == this.f) {
                    i4 = gr0Var.e;
                } else {
                    i4 = gr0Var.d;
                }
                vlaVar.k(i4, y57Var, false);
                vlaVar.e0 = true;
                vlaVar.setReorder(false);
                vlaVar.i(false, false);
                return;
            }
            int size = i - arrayList.size();
            if (size >= 0 && size < this.e.i.size()) {
                y57 y57Var3 = (y57) this.e.i.get(size);
                if (y57Var3 != null && this.e.m(y57Var3.e1())) {
                    z = true;
                } else {
                    z = false;
                }
                vlaVar.g0 = z;
                vlaVar.setReorder(true);
                if (this == this.f) {
                    i3 = gr0Var.e;
                } else {
                    i3 = gr0Var.d;
                }
                vlaVar.k(i3, y57Var3, false);
                oia oiaVar = gr0Var.a0;
                if (oiaVar.H.F1 && y57Var3 != null) {
                    vlaVar.i(oiaVar.c(y57Var3), true);
                    return;
                } else {
                    vlaVar.i(false, false);
                    return;
                }
            }
            vlaVar.g0 = false;
            if (this == this.f) {
                i2 = gr0Var.e;
            } else {
                i2 = gr0Var.d;
            }
            vlaVar.k(i2, null, false);
            vlaVar.e0 = true;
        }
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        oia oiaVar = this.s.a0;
        if (this.h == null) {
            this.h = new ce4(viewGroup.getContext(), oiaVar.c);
        }
        vla vlaVar = new vla(this.c, this.h, oiaVar.b);
        vlaVar.x0 = true;
        vlaVar.setGradientView(null);
        vlaVar.e0 = true;
        return new na9(vlaVar);
    }

    @Override
    public final void I() {
    }
}
