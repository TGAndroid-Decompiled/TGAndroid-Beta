package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public abstract class ct0 extends jm9 {
    public final Context c;
    public inb e;
    public nu2 f;
    public boolean n;
    public final dt0 r;
    public final ArrayList d = new ArrayList();
    public final ArrayList h = new ArrayList();

    public ct0(dt0 dt0Var, Context context) {
        this.r = dt0Var;
        this.c = context;
        M();
    }

    @Override
    public final boolean D(co9 co9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        ug7 ug7Var;
        TL_stories.StoryItem storyItem;
        inb inbVar = this.e;
        if (inbVar != null && i >= 0 && i < inbVar.i.size() && (ug7Var = (ug7) this.e.i.get(i)) != null && (storyItem = ug7Var.l) != null) {
            return on6.e0(storyItem.date, true);
        }
        return null;
    }

    @Override
    public final void G(bn9 bn9Var, float f, int[] iArr) {
        int measuredHeight = bn9Var.getChildAt(0).getMeasuredHeight();
        dt0 dt0Var = this.r;
        int i = measuredHeight + dt0Var.f.b;
        int i2 = dt0Var.b;
        int ceil = (int) (Math.ceil(b() / i2) * i);
        int measuredHeight2 = bn9Var.getMeasuredHeight() - bn9Var.getPaddingTop();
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
        TLRPC.User X1;
        lxa lxaVar = this.r.J;
        if (this.e != null && (X1 = ep7.s1(lxaVar.b).X1(Long.valueOf(lxaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
            return true;
        }
        return false;
    }

    public final void M() {
        if (this.e != null) {
            dt0 dt0Var = this.r;
            if ((!dt0Var.H || (dt0Var.y && b() > 1)) && b() > 0) {
                boolean z = false;
                if (b() < 5) {
                    int max = Math.max(1, b());
                    dt0Var.b = max;
                    if (max == 1) {
                        z = true;
                    }
                    dt0Var.y = z;
                } else if (dt0Var.y || dt0Var.b == 1) {
                    dt0Var.y = false;
                    dt0Var.b = Utilities.j(hwa.q1, 6, 2);
                }
                zg5 zg5Var = dt0Var.h;
                if (zg5Var != null) {
                    zg5Var.c();
                }
                dt0Var.d.x1(dt0Var.b);
                dt0Var.H = true;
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
        inb inbVar = this.e;
        boolean B = wz8.B(inbVar);
        dt0 dt0Var = this.r;
        if (B) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = ep7.s1(this.e.c).O1().E(dt0Var.J.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    unb unbVar = (unb) E.get(i);
                    aqb aqbVar = unbVar.c;
                    if (aqbVar != null && !aqbVar.g && TextUtils.equals(aqbVar.K0, inbVar.E)) {
                        arrayList.add(unbVar);
                    }
                }
            }
        }
        super.f();
        M();
        int i2 = dt0.K;
        dt0Var.c();
    }

    @Override
    public final void t(co9 co9Var, int i) {
        boolean z;
        if (this.e != null) {
            View view = co9Var.a;
            if (!(view instanceof p0b)) {
                return;
            }
            p0b p0bVar = (p0b) view;
            p0bVar.h0 = true;
            ArrayList arrayList = this.d;
            dt0 dt0Var = this.r;
            if (i >= 0 && i < arrayList.size()) {
                unb unbVar = (unb) arrayList.get(i);
                p0bVar.j0 = false;
                ug7 ug7Var = unbVar.O;
                if (ug7Var == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = unbVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i2;
                    tL_storyItem.id = i2;
                    tL_storyItem.attachPath = unbVar.f;
                    ug7 ug7Var2 = new ug7(this.e.c, tL_storyItem);
                    unbVar.O = ug7Var2;
                    ug7Var2.m = unbVar;
                    ug7Var = ug7Var2;
                }
                p0bVar.k(dt0Var.b, ug7Var, false);
                p0bVar.h0 = true;
                p0bVar.setReorder(false);
                p0bVar.j(false, false);
                return;
            }
            int size = i - arrayList.size();
            if (size >= 0 && size < this.e.i.size()) {
                ug7 ug7Var3 = (ug7) this.e.i.get(size);
                if (ug7Var3 != null && this.e.m(ug7Var3.f1())) {
                    z = true;
                } else {
                    z = false;
                }
                p0bVar.j0 = z;
                p0bVar.setReorder(true);
                p0bVar.k(dt0Var.b, ug7Var3, false);
                lxa lxaVar = dt0Var.J;
                if (lxaVar.L.p1 && ug7Var3 != null) {
                    p0bVar.j(lxaVar.c(ug7Var3), true);
                    return;
                } else {
                    p0bVar.j(false, false);
                    return;
                }
            }
            p0bVar.j0 = false;
            p0bVar.k(dt0Var.b, null, false);
            p0bVar.h0 = true;
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        lxa lxaVar = this.r.J;
        if (this.f == null) {
            this.f = new nu2(viewGroup.getContext(), lxaVar.c);
        }
        p0b p0bVar = new p0b(this.c, this.f, lxaVar.b);
        p0bVar.setSpaced(true);
        p0bVar.A0 = true;
        p0bVar.setGradientView(null);
        p0bVar.h0 = true;
        return new co9(p0bVar);
    }

    @Override
    public final void I() {
    }
}
