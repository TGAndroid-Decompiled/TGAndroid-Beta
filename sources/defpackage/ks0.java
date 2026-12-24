package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public abstract class ks0 extends jh9 {
    public final Context c;
    public lhb e;
    public gt2 f;
    public boolean n;
    public final ls0 r;
    public final ArrayList d = new ArrayList();
    public final ArrayList h = new ArrayList();

    public ks0(ls0 ls0Var, Context context) {
        this.r = ls0Var;
        this.c = context;
        M();
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        fc7 fc7Var;
        TL_stories.StoryItem storyItem;
        lhb lhbVar = this.e;
        if (lhbVar != null && i >= 0 && i < lhbVar.i.size() && (fc7Var = (fc7) this.e.i.get(i)) != null && (storyItem = fc7Var.l) != null) {
            return wi6.e0(storyItem.date, true);
        }
        return null;
    }

    @Override
    public final void G(bi9 bi9Var, float f, int[] iArr) {
        int measuredHeight = bi9Var.getChildAt(0).getMeasuredHeight();
        ls0 ls0Var = this.r;
        int i = measuredHeight + ls0Var.f.b;
        int i2 = ls0Var.b;
        int ceil = (int) (Math.ceil(b() / i2) * i);
        int measuredHeight2 = bi9Var.getMeasuredHeight() - bi9Var.getPaddingTop();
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
        TLRPC.User Z1;
        lra lraVar = this.r.G;
        if (this.e != null && (Z1 = pk7.u1(lraVar.b).Z1(Long.valueOf(lraVar.d))) != null && Z1.bot && Z1.bot_has_main_app && Z1.bot_can_edit) {
            return true;
        }
        return false;
    }

    public final void M() {
        if (this.e != null) {
            ls0 ls0Var = this.r;
            if ((!ls0Var.E || (ls0Var.y && b() > 1)) && b() > 0) {
                boolean z = false;
                if (b() < 5) {
                    int max = Math.max(1, b());
                    ls0Var.b = max;
                    if (max == 1) {
                        z = true;
                    }
                    ls0Var.y = z;
                } else if (ls0Var.y || ls0Var.b == 1) {
                    ls0Var.y = false;
                    ls0Var.b = Utilities.j(hqa.r1, 6, 2);
                }
                pc5 pc5Var = ls0Var.h;
                if (pc5Var != null) {
                    pc5Var.c();
                }
                ls0Var.d.x1(ls0Var.b);
                ls0Var.E = true;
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
        lhb lhbVar = this.e;
        boolean B = vu8.B(lhbVar);
        ls0 ls0Var = this.r;
        if (B) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = pk7.u1(this.e.c).Q1().E(ls0Var.G.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    xhb xhbVar = (xhb) E.get(i);
                    hkb hkbVar = xhbVar.c;
                    if (hkbVar != null && !hkbVar.g && TextUtils.equals(hkbVar.K0, lhbVar.E)) {
                        arrayList.add(xhbVar);
                    }
                }
            }
        }
        super.f();
        M();
        int i2 = ls0.H;
        ls0Var.c();
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        boolean z;
        if (this.e != null) {
            View view = cj9Var.a;
            if (!(view instanceof nua)) {
                return;
            }
            nua nuaVar = (nua) view;
            nuaVar.e0 = true;
            ArrayList arrayList = this.d;
            ls0 ls0Var = this.r;
            if (i >= 0 && i < arrayList.size()) {
                xhb xhbVar = (xhb) arrayList.get(i);
                nuaVar.g0 = false;
                fc7 fc7Var = xhbVar.L;
                if (fc7Var == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = xhbVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i2;
                    tL_storyItem.id = i2;
                    tL_storyItem.attachPath = xhbVar.f;
                    fc7 fc7Var2 = new fc7(this.e.c, tL_storyItem);
                    xhbVar.L = fc7Var2;
                    fc7Var2.m = xhbVar;
                    fc7Var = fc7Var2;
                }
                nuaVar.k(ls0Var.b, fc7Var, false);
                nuaVar.e0 = true;
                nuaVar.setReorder(false);
                nuaVar.j(false, false);
                return;
            }
            int size = i - arrayList.size();
            if (size >= 0 && size < this.e.i.size()) {
                fc7 fc7Var3 = (fc7) this.e.i.get(size);
                if (fc7Var3 != null && this.e.m(fc7Var3.i1())) {
                    z = true;
                } else {
                    z = false;
                }
                nuaVar.g0 = z;
                nuaVar.setReorder(true);
                nuaVar.k(ls0Var.b, fc7Var3, false);
                lra lraVar = ls0Var.G;
                if (lraVar.I.o1 && fc7Var3 != null) {
                    nuaVar.j(lraVar.c(fc7Var3), true);
                    return;
                } else {
                    nuaVar.j(false, false);
                    return;
                }
            }
            nuaVar.g0 = false;
            nuaVar.k(ls0Var.b, null, false);
            nuaVar.e0 = true;
        }
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        lra lraVar = this.r.G;
        if (this.f == null) {
            this.f = new gt2(viewGroup.getContext(), lraVar.c);
        }
        nua nuaVar = new nua(this.c, this.f, lraVar.b);
        nuaVar.setSpaced(true);
        nuaVar.x0 = true;
        nuaVar.setGradientView(null);
        nuaVar.e0 = true;
        return new cj9(nuaVar);
    }

    @Override
    public final void I() {
    }
}
