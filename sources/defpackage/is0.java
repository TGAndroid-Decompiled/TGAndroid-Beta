package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class is0 extends kd9 {
    public final Context c;
    public idb e;
    public is0 f;
    public ss2 h;
    public boolean r;
    public final js0 s;
    public final ArrayList d = new ArrayList();
    public final ArrayList n = new ArrayList();

    public is0(js0 js0Var, Context context) {
        this.s = js0Var;
        this.c = context;
        M();
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        k97 k97Var;
        TL_stories.StoryItem storyItem;
        idb idbVar = this.e;
        if (idbVar != null && i >= 0 && i < idbVar.i.size() && (k97Var = (k97) this.e.i.get(i)) != null && (storyItem = k97Var.l) != null) {
            return fg6.e0(storyItem.date, true);
        }
        return null;
    }

    @Override
    public final void G(ce9 ce9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = ce9Var.getChildAt(0).getMeasuredHeight();
        is0 is0Var = this.f;
        js0 js0Var = this.s;
        if (this == is0Var) {
            i = js0Var.e;
        } else {
            i = js0Var.d;
        }
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = ce9Var.getMeasuredHeight() - ce9Var.getPaddingTop();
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
        lna lnaVar = this.s.a0;
        if (this.e != null && (X1 = qh7.s1(lnaVar.b).X1(Long.valueOf(lnaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
            return true;
        }
        return false;
    }

    public final void M() {
        int max;
        if (this.e != null) {
            js0 js0Var = this.s;
            if ((!js0Var.J || (js0Var.I && b() > 1)) && b() > 0) {
                boolean z = false;
                if (b() < 5) {
                    max = Math.max(1, b());
                    js0Var.d = max;
                    if (max == 1) {
                        z = true;
                    }
                    js0Var.I = z;
                } else if (js0Var.I || (max = js0Var.d) == 1) {
                    js0Var.I = false;
                    max = Math.max(2, fma.p1);
                    js0Var.d = max;
                }
                js0Var.h.x1(max);
                js0Var.J = true;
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
        idb idbVar = this.e;
        boolean A = er8.A(idbVar);
        js0 js0Var = this.s;
        if (A) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = qh7.s1(this.e.c).O1().E(js0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    udb udbVar = (udb) E.get(i);
                    ufb ufbVar = udbVar.c;
                    if (ufbVar != null && !ufbVar.g && TextUtils.equals(ufbVar.K0, idbVar.E)) {
                        arrayList.add(udbVar);
                    }
                }
            }
        }
        super.f();
        is0 is0Var = this.f;
        if (is0Var != null) {
            is0Var.f();
        }
        if (this != js0Var.x) {
            M();
            js0Var.c();
        }
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        if (this.e != null) {
            View view = ef9Var.a;
            if (!(view instanceof sqa)) {
                return;
            }
            sqa sqaVar = (sqa) view;
            sqaVar.e0 = true;
            js0 js0Var = this.s;
            ArrayList arrayList = this.d;
            if (i >= 0 && i < arrayList.size()) {
                udb udbVar = (udb) arrayList.get(i);
                sqaVar.g0 = false;
                k97 k97Var = udbVar.L;
                if (k97Var == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = udbVar.a;
                    int i5 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i5;
                    tL_storyItem.id = i5;
                    tL_storyItem.attachPath = udbVar.f;
                    k97 k97Var2 = new k97(this.e.c, tL_storyItem);
                    udbVar.L = k97Var2;
                    k97Var2.m = udbVar;
                    k97Var = k97Var2;
                }
                if (this == this.f) {
                    i4 = js0Var.e;
                } else {
                    i4 = js0Var.d;
                }
                sqaVar.k(i4, k97Var, false);
                sqaVar.e0 = true;
                sqaVar.setReorder(false);
                sqaVar.i(false, false);
                return;
            }
            int size = i - arrayList.size();
            if (size >= 0 && size < this.e.i.size()) {
                k97 k97Var3 = (k97) this.e.i.get(size);
                if (k97Var3 != null && this.e.m(k97Var3.f1())) {
                    z = true;
                } else {
                    z = false;
                }
                sqaVar.g0 = z;
                sqaVar.setReorder(true);
                if (this == this.f) {
                    i3 = js0Var.e;
                } else {
                    i3 = js0Var.d;
                }
                sqaVar.k(i3, k97Var3, false);
                lna lnaVar = js0Var.a0;
                if (lnaVar.H.F1 && k97Var3 != null) {
                    sqaVar.i(lnaVar.c(k97Var3), true);
                    return;
                } else {
                    sqaVar.i(false, false);
                    return;
                }
            }
            sqaVar.g0 = false;
            if (this == this.f) {
                i2 = js0Var.e;
            } else {
                i2 = js0Var.d;
            }
            sqaVar.k(i2, null, false);
            sqaVar.e0 = true;
        }
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        lna lnaVar = this.s.a0;
        if (this.h == null) {
            this.h = new ss2(viewGroup.getContext(), lnaVar.c);
        }
        sqa sqaVar = new sqa(this.c, this.h, lnaVar.b);
        sqaVar.x0 = true;
        sqaVar.setGradientView(null);
        sqaVar.e0 = true;
        return new ef9(sqaVar);
    }

    @Override
    public final void I() {
    }
}
