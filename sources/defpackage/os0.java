package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class os0 extends lf9 {
    public final Context c;
    public ofb e;
    public os0 f;
    public it2 h;
    public boolean r;
    public final ps0 s;
    public final ArrayList d = new ArrayList();
    public final ArrayList n = new ArrayList();

    public os0(ps0 ps0Var, Context context) {
        this.s = ps0Var;
        this.c = context;
        M();
    }

    @Override
    public final boolean D(eh9 eh9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        ab7 ab7Var;
        TL_stories.StoryItem storyItem;
        ofb ofbVar = this.e;
        if (ofbVar != null && i >= 0 && i < ofbVar.i.size() && (ab7Var = (ab7) this.e.i.get(i)) != null && (storyItem = ab7Var.l) != null) {
            return hi6.e0(storyItem.date, true);
        }
        return null;
    }

    @Override
    public final void G(dg9 dg9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = dg9Var.getChildAt(0).getMeasuredHeight();
        os0 os0Var = this.f;
        ps0 ps0Var = this.s;
        if (this == os0Var) {
            i = ps0Var.e;
        } else {
            i = ps0Var.d;
        }
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = dg9Var.getMeasuredHeight() - dg9Var.getPaddingTop();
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
        kpa kpaVar = this.s.a0;
        if (this.e != null && (X1 = lj7.s1(kpaVar.b).X1(Long.valueOf(kpaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
            return true;
        }
        return false;
    }

    public final void M() {
        int max;
        if (this.e != null) {
            ps0 ps0Var = this.s;
            if ((!ps0Var.J || (ps0Var.I && b() > 1)) && b() > 0) {
                boolean z = false;
                if (b() < 5) {
                    max = Math.max(1, b());
                    ps0Var.d = max;
                    if (max == 1) {
                        z = true;
                    }
                    ps0Var.I = z;
                } else if (ps0Var.I || (max = ps0Var.d) == 1) {
                    ps0Var.I = false;
                    max = Math.max(2, goa.q1);
                    ps0Var.d = max;
                }
                ps0Var.h.x1(max);
                ps0Var.J = true;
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
        ofb ofbVar = this.e;
        boolean B = ct8.B(ofbVar);
        ps0 ps0Var = this.s;
        if (B) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = lj7.s1(this.e.c).O1().E(ps0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    agb agbVar = (agb) E.get(i);
                    dib dibVar = agbVar.c;
                    if (dibVar != null && !dibVar.g && TextUtils.equals(dibVar.K0, ofbVar.E)) {
                        arrayList.add(agbVar);
                    }
                }
            }
        }
        super.f();
        os0 os0Var = this.f;
        if (os0Var != null) {
            os0Var.f();
        }
        if (this != ps0Var.x) {
            M();
            ps0Var.c();
        }
    }

    @Override
    public final void t(eh9 eh9Var, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        if (this.e != null) {
            View view = eh9Var.a;
            if (!(view instanceof tsa)) {
                return;
            }
            tsa tsaVar = (tsa) view;
            tsaVar.e0 = true;
            ps0 ps0Var = this.s;
            ArrayList arrayList = this.d;
            if (i >= 0 && i < arrayList.size()) {
                agb agbVar = (agb) arrayList.get(i);
                tsaVar.g0 = false;
                ab7 ab7Var = agbVar.L;
                if (ab7Var == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = agbVar.a;
                    int i5 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i5;
                    tL_storyItem.id = i5;
                    tL_storyItem.attachPath = agbVar.f;
                    ab7 ab7Var2 = new ab7(this.e.c, tL_storyItem);
                    agbVar.L = ab7Var2;
                    ab7Var2.m = agbVar;
                    ab7Var = ab7Var2;
                }
                if (this == this.f) {
                    i4 = ps0Var.e;
                } else {
                    i4 = ps0Var.d;
                }
                tsaVar.k(i4, ab7Var, false);
                tsaVar.e0 = true;
                tsaVar.setReorder(false);
                tsaVar.i(false, false);
                return;
            }
            int size = i - arrayList.size();
            if (size >= 0 && size < this.e.i.size()) {
                ab7 ab7Var3 = (ab7) this.e.i.get(size);
                if (ab7Var3 != null && this.e.m(ab7Var3.f1())) {
                    z = true;
                } else {
                    z = false;
                }
                tsaVar.g0 = z;
                tsaVar.setReorder(true);
                if (this == this.f) {
                    i3 = ps0Var.e;
                } else {
                    i3 = ps0Var.d;
                }
                tsaVar.k(i3, ab7Var3, false);
                kpa kpaVar = ps0Var.a0;
                if (kpaVar.H.F1 && ab7Var3 != null) {
                    tsaVar.i(kpaVar.c(ab7Var3), true);
                    return;
                } else {
                    tsaVar.i(false, false);
                    return;
                }
            }
            tsaVar.g0 = false;
            if (this == this.f) {
                i2 = ps0Var.e;
            } else {
                i2 = ps0Var.d;
            }
            tsaVar.k(i2, null, false);
            tsaVar.e0 = true;
        }
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        kpa kpaVar = this.s.a0;
        if (this.h == null) {
            this.h = new it2(viewGroup.getContext(), kpaVar.c);
        }
        tsa tsaVar = new tsa(this.c, this.h, kpaVar.b);
        tsaVar.x0 = true;
        tsaVar.setGradientView(null);
        tsaVar.e0 = true;
        return new eh9(tsaVar);
    }

    @Override
    public final void I() {
    }
}
