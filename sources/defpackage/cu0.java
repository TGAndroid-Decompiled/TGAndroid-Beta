package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public abstract class cu0 extends co9 {
    public final Context c;
    public gpb e;
    public qv2 f;
    public boolean n;
    public final du0 r;
    public final ArrayList d = new ArrayList();
    public final ArrayList h = new ArrayList();

    public cu0(du0 du0Var, Context context) {
        this.r = du0Var;
        this.c = context;
        M();
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        fi7 fi7Var;
        TL_stories.StoryItem storyItem;
        gpb gpbVar = this.e;
        if (gpbVar != null && i >= 0 && i < gpbVar.i.size() && (fi7Var = (fi7) this.e.i.get(i)) != null && (storyItem = fi7Var.l) != null) {
            return xo6.e0(storyItem.date, true);
        }
        return null;
    }

    @Override
    public final void G(uo9 uo9Var, float f, int[] iArr) {
        int measuredHeight = uo9Var.getChildAt(0).getMeasuredHeight();
        du0 du0Var = this.r;
        int i = measuredHeight + du0Var.f.b;
        int i2 = du0Var.b;
        int ceil = (int) (Math.ceil(b() / i2) * i);
        int measuredHeight2 = uo9Var.getMeasuredHeight() - uo9Var.getPaddingTop();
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
        TLRPC.User a2;
        cza czaVar = this.r.J;
        if (this.e != null && (a2 = pq7.v1(czaVar.b).a2(Long.valueOf(czaVar.d))) != null && a2.bot && a2.bot_has_main_app && a2.bot_can_edit) {
            return true;
        }
        return false;
    }

    public final void M() {
        if (this.e != null) {
            du0 du0Var = this.r;
            if ((!du0Var.H || (du0Var.y && b() > 1)) && b() > 0) {
                boolean z = false;
                if (b() < 5) {
                    int max = Math.max(1, b());
                    du0Var.b = max;
                    if (max == 1) {
                        z = true;
                    }
                    du0Var.y = z;
                } else if (du0Var.y || du0Var.b == 1) {
                    du0Var.y = false;
                    du0Var.b = Utilities.j(yxa.q1, 6, 2);
                }
                gi5 gi5Var = du0Var.h;
                if (gi5Var != null) {
                    gi5Var.c();
                }
                du0Var.d.x1(du0Var.b);
                du0Var.H = true;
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
        gpb gpbVar = this.e;
        boolean B = j19.B(gpbVar);
        du0 du0Var = this.r;
        if (B) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = pq7.v1(this.e.c).R1().E(du0Var.J.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    tpb tpbVar = (tpb) E.get(i);
                    bsb bsbVar = tpbVar.c;
                    if (bsbVar != null && !bsbVar.g && TextUtils.equals(bsbVar.K0, gpbVar.E)) {
                        arrayList.add(tpbVar);
                    }
                }
            }
        }
        super.f();
        M();
        int i2 = du0.K;
        du0Var.c();
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        if (this.e != null) {
            View view = vp9Var.a;
            if (!(view instanceof d2b)) {
                return;
            }
            d2b d2bVar = (d2b) view;
            d2bVar.h0 = true;
            ArrayList arrayList = this.d;
            du0 du0Var = this.r;
            if (i >= 0 && i < arrayList.size()) {
                tpb tpbVar = (tpb) arrayList.get(i);
                d2bVar.j0 = false;
                fi7 fi7Var = tpbVar.O;
                if (fi7Var == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = tpbVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i2;
                    tL_storyItem.id = i2;
                    tL_storyItem.attachPath = tpbVar.f;
                    fi7 fi7Var2 = new fi7(this.e.c, tL_storyItem);
                    tpbVar.O = fi7Var2;
                    fi7Var2.m = tpbVar;
                    fi7Var = fi7Var2;
                }
                d2bVar.k(du0Var.b, fi7Var, false);
                d2bVar.h0 = true;
                d2bVar.setReorder(false);
                d2bVar.j(false, false);
                return;
            }
            int size = i - arrayList.size();
            if (size >= 0 && size < this.e.i.size()) {
                fi7 fi7Var3 = (fi7) this.e.i.get(size);
                if (fi7Var3 != null && this.e.m(fi7Var3.i1())) {
                    z = true;
                } else {
                    z = false;
                }
                d2bVar.j0 = z;
                d2bVar.setReorder(true);
                d2bVar.k(du0Var.b, fi7Var3, false);
                cza czaVar = du0Var.J;
                if (czaVar.L.r1 && fi7Var3 != null) {
                    d2bVar.j(czaVar.c(fi7Var3), true);
                    return;
                } else {
                    d2bVar.j(false, false);
                    return;
                }
            }
            d2bVar.j0 = false;
            d2bVar.k(du0Var.b, null, false);
            d2bVar.h0 = true;
        }
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        cza czaVar = this.r.J;
        if (this.f == null) {
            this.f = new qv2(viewGroup.getContext(), czaVar.c);
        }
        d2b d2bVar = new d2b(this.c, this.f, czaVar.b);
        d2bVar.setSpaced(true);
        d2bVar.A0 = true;
        d2bVar.setGradientView(null);
        d2bVar.h0 = true;
        return new vp9(d2bVar);
    }

    @Override
    public final void I() {
    }
}
