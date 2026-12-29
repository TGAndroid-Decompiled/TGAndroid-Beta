package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_stories;
public abstract class at0 extends kg9 {
    public final Context c;
    public jfb e;
    public us2 f;
    public boolean n;
    public final bt0 r;
    public final ArrayList d = new ArrayList();
    public final ArrayList h = new ArrayList();

    public at0(bt0 bt0Var, Context context) {
        this.r = bt0Var;
        this.c = context;
        M();
    }

    @Override
    public final boolean D(ci9 ci9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        dc7 dc7Var;
        TL_stories.StoryItem storyItem;
        jfb jfbVar = this.e;
        if (jfbVar != null && i >= 0 && i < jfbVar.i.size() && (dc7Var = (dc7) this.e.i.get(i)) != null && (storyItem = dc7Var.l) != null) {
            return fj6.e0(storyItem.date, true);
        }
        return null;
    }

    @Override
    public final void G(ch9 ch9Var, float f, int[] iArr) {
        int measuredHeight = ch9Var.getChildAt(0).getMeasuredHeight();
        bt0 bt0Var = this.r;
        int i = measuredHeight + bt0Var.f.b;
        int i2 = bt0Var.b;
        int ceil = (int) (Math.ceil(b() / i2) * i);
        int measuredHeight2 = ch9Var.getMeasuredHeight() - ch9Var.getPaddingTop();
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
        k2d b2;
        dqa dqaVar = this.r.J;
        if (this.e != null && (b2 = mk7.w1(dqaVar.b).b2(Long.valueOf(dqaVar.d))) != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit) {
            return true;
        }
        return false;
    }

    public final void M() {
        if (this.e != null) {
            bt0 bt0Var = this.r;
            if ((!bt0Var.H || (bt0Var.y && b() > 1)) && b() > 0) {
                boolean z = false;
                if (b() < 5) {
                    int max = Math.max(1, b());
                    bt0Var.b = max;
                    if (max == 1) {
                        z = true;
                    }
                    bt0Var.y = z;
                } else if (bt0Var.y || bt0Var.b == 1) {
                    bt0Var.y = false;
                    bt0Var.b = Utilities.j(apa.q1, 6, 2);
                }
                vd5 vd5Var = bt0Var.h;
                if (vd5Var != null) {
                    vd5Var.c();
                }
                bt0Var.d.x1(bt0Var.b);
                bt0Var.H = true;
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
        jfb jfbVar = this.e;
        boolean B = nu8.B(jfbVar);
        bt0 bt0Var = this.r;
        if (B) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = mk7.w1(this.e.c).S1().E(bt0Var.J.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    wfb wfbVar = (wfb) E.get(i);
                    fib fibVar = wfbVar.c;
                    if (fibVar != null && !fibVar.g && TextUtils.equals(fibVar.K0, jfbVar.E)) {
                        arrayList.add(wfbVar);
                    }
                }
            }
        }
        super.f();
        M();
        int i2 = bt0.K;
        bt0Var.c();
    }

    @Override
    public final void t(ci9 ci9Var, int i) {
        boolean z;
        if (this.e != null) {
            View view = ci9Var.a;
            if (!(view instanceof qsa)) {
                return;
            }
            qsa qsaVar = (qsa) view;
            qsaVar.h0 = true;
            ArrayList arrayList = this.d;
            bt0 bt0Var = this.r;
            if (i >= 0 && i < arrayList.size()) {
                wfb wfbVar = (wfb) arrayList.get(i);
                qsaVar.j0 = false;
                dc7 dc7Var = wfbVar.O;
                if (dc7Var == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = wfbVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i2;
                    tL_storyItem.id = i2;
                    tL_storyItem.attachPath = wfbVar.f;
                    dc7 dc7Var2 = new dc7(this.e.c, tL_storyItem);
                    wfbVar.O = dc7Var2;
                    dc7Var2.m = wfbVar;
                    dc7Var = dc7Var2;
                }
                qsaVar.k(bt0Var.b, dc7Var, false);
                qsaVar.h0 = true;
                qsaVar.setReorder(false);
                qsaVar.j(false, false);
                return;
            }
            int size = i - arrayList.size();
            if (size >= 0 && size < this.e.i.size()) {
                dc7 dc7Var3 = (dc7) this.e.i.get(size);
                if (dc7Var3 != null && this.e.m(dc7Var3.j1())) {
                    z = true;
                } else {
                    z = false;
                }
                qsaVar.j0 = z;
                qsaVar.setReorder(true);
                qsaVar.k(bt0Var.b, dc7Var3, false);
                dqa dqaVar = bt0Var.J;
                if (dqaVar.L.r1 && dc7Var3 != null) {
                    qsaVar.j(dqaVar.c(dc7Var3), true);
                    return;
                } else {
                    qsaVar.j(false, false);
                    return;
                }
            }
            qsaVar.j0 = false;
            qsaVar.k(bt0Var.b, null, false);
            qsaVar.h0 = true;
        }
    }

    @Override
    public final ci9 x(ViewGroup viewGroup, int i) {
        dqa dqaVar = this.r.J;
        if (this.f == null) {
            this.f = new us2(viewGroup.getContext(), dqaVar.c);
        }
        qsa qsaVar = new qsa(this.c, this.f, dqaVar.b);
        qsaVar.setSpaced(true);
        qsaVar.A0 = true;
        qsaVar.setGradientView(null);
        qsaVar.h0 = true;
        return new ci9(qsaVar);
    }

    @Override
    public final void I() {
    }
}
