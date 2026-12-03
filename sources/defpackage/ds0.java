package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class ds0 extends ub9 {
    public final Context c;
    public kbb e;
    public ds0 f;
    public os2 h;
    public boolean r;
    public final es0 s;
    public final ArrayList d = new ArrayList();
    public final ArrayList n = new ArrayList();

    public ds0(es0 es0Var, Context context) {
        this.s = es0Var;
        this.c = context;
        M();
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        u87 u87Var;
        TL_stories.StoryItem storyItem;
        kbb kbbVar = this.e;
        if (kbbVar != null && i >= 0 && i < kbbVar.i.size() && (u87Var = (u87) this.e.i.get(i)) != null && (storyItem = u87Var.l) != null) {
            return qf6.e0(storyItem.date, true);
        }
        return null;
    }

    @Override
    public final void G(mc9 mc9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = mc9Var.getChildAt(0).getMeasuredHeight();
        ds0 ds0Var = this.f;
        es0 es0Var = this.s;
        if (this == ds0Var) {
            i = es0Var.e;
        } else {
            i = es0Var.d;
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
        rla rlaVar = this.s.a0;
        if (this.e != null && (X1 = ah7.s1(rlaVar.b).X1(Long.valueOf(rlaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
            return true;
        }
        return false;
    }

    public final void M() {
        int max;
        if (this.e != null) {
            es0 es0Var = this.s;
            if ((!es0Var.J || (es0Var.I && b() > 1)) && b() > 0) {
                boolean z = false;
                if (b() < 5) {
                    max = Math.max(1, b());
                    es0Var.d = max;
                    if (max == 1) {
                        z = true;
                    }
                    es0Var.I = z;
                } else if (es0Var.I || (max = es0Var.d) == 1) {
                    es0Var.I = false;
                    max = Math.max(2, mka.p1);
                    es0Var.d = max;
                }
                es0Var.h.x1(max);
                es0Var.J = true;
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
        es0 es0Var = this.s;
        if (A) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = ah7.s1(this.e.c).O1().E(es0Var.a0.d);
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
        ds0 ds0Var = this.f;
        if (ds0Var != null) {
            ds0Var.f();
        }
        if (this != es0Var.x) {
            M();
            es0Var.c();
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
            es0 es0Var = this.s;
            ArrayList arrayList = this.d;
            if (i >= 0 && i < arrayList.size()) {
                wbb wbbVar = (wbb) arrayList.get(i);
                yoaVar.g0 = false;
                u87 u87Var = wbbVar.L;
                if (u87Var == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = wbbVar.a;
                    int i5 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i5;
                    tL_storyItem.id = i5;
                    tL_storyItem.attachPath = wbbVar.f;
                    u87 u87Var2 = new u87(this.e.c, tL_storyItem);
                    wbbVar.L = u87Var2;
                    u87Var2.m = wbbVar;
                    u87Var = u87Var2;
                }
                if (this == this.f) {
                    i4 = es0Var.e;
                } else {
                    i4 = es0Var.d;
                }
                yoaVar.k(i4, u87Var, false);
                yoaVar.e0 = true;
                yoaVar.setReorder(false);
                yoaVar.i(false, false);
                return;
            }
            int size = i - arrayList.size();
            if (size >= 0 && size < this.e.i.size()) {
                u87 u87Var3 = (u87) this.e.i.get(size);
                if (u87Var3 != null && this.e.m(u87Var3.f1())) {
                    z = true;
                } else {
                    z = false;
                }
                yoaVar.g0 = z;
                yoaVar.setReorder(true);
                if (this == this.f) {
                    i3 = es0Var.e;
                } else {
                    i3 = es0Var.d;
                }
                yoaVar.k(i3, u87Var3, false);
                rla rlaVar = es0Var.a0;
                if (rlaVar.H.F1 && u87Var3 != null) {
                    yoaVar.i(rlaVar.c(u87Var3), true);
                    return;
                } else {
                    yoaVar.i(false, false);
                    return;
                }
            }
            yoaVar.g0 = false;
            if (this == this.f) {
                i2 = es0Var.e;
            } else {
                i2 = es0Var.d;
            }
            yoaVar.k(i2, null, false);
            yoaVar.e0 = true;
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        rla rlaVar = this.s.a0;
        if (this.h == null) {
            this.h = new os2(viewGroup.getContext(), rlaVar.c);
        }
        yoa yoaVar = new yoa(this.c, this.h, rlaVar.b);
        yoaVar.x0 = true;
        yoaVar.setGradientView(null);
        yoaVar.e0 = true;
        return new pd9(yoaVar);
    }

    @Override
    public final void I() {
    }
}
