package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class ns0 extends pe9 {
    public final Context c;
    public eeb e;
    public ns0 f;
    public xs2 h;
    public boolean r;
    public final os0 s;
    public final ArrayList d = new ArrayList();
    public final ArrayList n = new ArrayList();

    public ns0(os0 os0Var, Context context) {
        this.s = os0Var;
        this.c = context;
        M();
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        pa7 pa7Var;
        TL_stories.StoryItem storyItem;
        eeb eebVar = this.e;
        if (eebVar != null && i >= 0 && i < eebVar.i.size() && (pa7Var = (pa7) this.e.i.get(i)) != null && (storyItem = pa7Var.l) != null) {
            return kh6.e0(storyItem.date, true);
        }
        return null;
    }

    @Override
    public final void G(hf9 hf9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = hf9Var.getChildAt(0).getMeasuredHeight();
        ns0 ns0Var = this.f;
        os0 os0Var = this.s;
        if (this == ns0Var) {
            i = os0Var.e;
        } else {
            i = os0Var.d;
        }
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = hf9Var.getMeasuredHeight() - hf9Var.getPaddingTop();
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
        foa foaVar = this.s.a0;
        if (this.e != null && (X1 = xi7.s1(foaVar.b).X1(Long.valueOf(foaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
            return true;
        }
        return false;
    }

    public final void M() {
        int max;
        if (this.e != null) {
            os0 os0Var = this.s;
            if ((!os0Var.J || (os0Var.I && b() > 1)) && b() > 0) {
                boolean z = false;
                if (b() < 5) {
                    max = Math.max(1, b());
                    os0Var.d = max;
                    if (max == 1) {
                        z = true;
                    }
                    os0Var.I = z;
                } else if (os0Var.I || (max = os0Var.d) == 1) {
                    os0Var.I = false;
                    max = Math.max(2, bna.p1);
                    os0Var.d = max;
                }
                os0Var.h.x1(max);
                os0Var.J = true;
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
        eeb eebVar = this.e;
        boolean A = js8.A(eebVar);
        os0 os0Var = this.s;
        if (A) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = xi7.s1(this.e.c).O1().E(os0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    qeb qebVar = (qeb) E.get(i);
                    pgb pgbVar = qebVar.c;
                    if (pgbVar != null && !pgbVar.g && TextUtils.equals(pgbVar.K0, eebVar.E)) {
                        arrayList.add(qebVar);
                    }
                }
            }
        }
        super.f();
        ns0 ns0Var = this.f;
        if (ns0Var != null) {
            ns0Var.f();
        }
        if (this != os0Var.x) {
            M();
            os0Var.c();
        }
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        if (this.e != null) {
            View view = ig9Var.a;
            if (!(view instanceof ora)) {
                return;
            }
            ora oraVar = (ora) view;
            oraVar.e0 = true;
            os0 os0Var = this.s;
            ArrayList arrayList = this.d;
            if (i >= 0 && i < arrayList.size()) {
                qeb qebVar = (qeb) arrayList.get(i);
                oraVar.g0 = false;
                pa7 pa7Var = qebVar.L;
                if (pa7Var == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = qebVar.a;
                    int i5 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i5;
                    tL_storyItem.id = i5;
                    tL_storyItem.attachPath = qebVar.f;
                    pa7 pa7Var2 = new pa7(this.e.c, tL_storyItem);
                    qebVar.L = pa7Var2;
                    pa7Var2.m = qebVar;
                    pa7Var = pa7Var2;
                }
                if (this == this.f) {
                    i4 = os0Var.e;
                } else {
                    i4 = os0Var.d;
                }
                oraVar.k(i4, pa7Var, false);
                oraVar.e0 = true;
                oraVar.setReorder(false);
                oraVar.i(false, false);
                return;
            }
            int size = i - arrayList.size();
            if (size >= 0 && size < this.e.i.size()) {
                pa7 pa7Var3 = (pa7) this.e.i.get(size);
                if (pa7Var3 != null && this.e.m(pa7Var3.f1())) {
                    z = true;
                } else {
                    z = false;
                }
                oraVar.g0 = z;
                oraVar.setReorder(true);
                if (this == this.f) {
                    i3 = os0Var.e;
                } else {
                    i3 = os0Var.d;
                }
                oraVar.k(i3, pa7Var3, false);
                foa foaVar = os0Var.a0;
                if (foaVar.H.F1 && pa7Var3 != null) {
                    oraVar.i(foaVar.c(pa7Var3), true);
                    return;
                } else {
                    oraVar.i(false, false);
                    return;
                }
            }
            oraVar.g0 = false;
            if (this == this.f) {
                i2 = os0Var.e;
            } else {
                i2 = os0Var.d;
            }
            oraVar.k(i2, null, false);
            oraVar.e0 = true;
        }
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        foa foaVar = this.s.a0;
        if (this.h == null) {
            this.h = new xs2(viewGroup.getContext(), foaVar.c);
        }
        ora oraVar = new ora(this.c, this.h, foaVar.b);
        oraVar.x0 = true;
        oraVar.setGradientView(null);
        oraVar.e0 = true;
        return new ig9(oraVar);
    }

    @Override
    public final void I() {
    }
}
