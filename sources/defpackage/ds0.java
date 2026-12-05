package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class ds0 extends bd9 {
    public final Context c;
    public zcb e;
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
    public final boolean D(ue9 ue9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        e97 e97Var;
        TL_stories.StoryItem storyItem;
        zcb zcbVar = this.e;
        if (zcbVar != null && i >= 0 && i < zcbVar.i.size() && (e97Var = (e97) this.e.i.get(i)) != null && (storyItem = e97Var.l) != null) {
            return ag6.e0(storyItem.date, true);
        }
        return null;
    }

    @Override
    public final void G(td9 td9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = td9Var.getChildAt(0).getMeasuredHeight();
        ds0 ds0Var = this.f;
        es0 es0Var = this.s;
        if (this == ds0Var) {
            i = es0Var.e;
        } else {
            i = es0Var.d;
        }
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = td9Var.getMeasuredHeight() - td9Var.getPaddingTop();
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
        zma zmaVar = this.s.a0;
        if (this.e != null && (X1 = kh7.s1(zmaVar.b).X1(Long.valueOf(zmaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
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
                    max = Math.max(2, tla.p1);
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
        zcb zcbVar = this.e;
        boolean A = xq8.A(zcbVar);
        es0 es0Var = this.s;
        if (A) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = kh7.s1(this.e.c).O1().E(es0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    ldb ldbVar = (ldb) E.get(i);
                    lfb lfbVar = ldbVar.c;
                    if (lfbVar != null && !lfbVar.g && TextUtils.equals(lfbVar.K0, zcbVar.E)) {
                        arrayList.add(ldbVar);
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
    public final void t(ue9 ue9Var, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        if (this.e != null) {
            View view = ue9Var.a;
            if (!(view instanceof fqa)) {
                return;
            }
            fqa fqaVar = (fqa) view;
            fqaVar.e0 = true;
            es0 es0Var = this.s;
            ArrayList arrayList = this.d;
            if (i >= 0 && i < arrayList.size()) {
                ldb ldbVar = (ldb) arrayList.get(i);
                fqaVar.g0 = false;
                e97 e97Var = ldbVar.L;
                if (e97Var == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = ldbVar.a;
                    int i5 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i5;
                    tL_storyItem.id = i5;
                    tL_storyItem.attachPath = ldbVar.f;
                    e97 e97Var2 = new e97(this.e.c, tL_storyItem);
                    ldbVar.L = e97Var2;
                    e97Var2.m = ldbVar;
                    e97Var = e97Var2;
                }
                if (this == this.f) {
                    i4 = es0Var.e;
                } else {
                    i4 = es0Var.d;
                }
                fqaVar.k(i4, e97Var, false);
                fqaVar.e0 = true;
                fqaVar.setReorder(false);
                fqaVar.i(false, false);
                return;
            }
            int size = i - arrayList.size();
            if (size >= 0 && size < this.e.i.size()) {
                e97 e97Var3 = (e97) this.e.i.get(size);
                if (e97Var3 != null && this.e.m(e97Var3.f1())) {
                    z = true;
                } else {
                    z = false;
                }
                fqaVar.g0 = z;
                fqaVar.setReorder(true);
                if (this == this.f) {
                    i3 = es0Var.e;
                } else {
                    i3 = es0Var.d;
                }
                fqaVar.k(i3, e97Var3, false);
                zma zmaVar = es0Var.a0;
                if (zmaVar.H.F1 && e97Var3 != null) {
                    fqaVar.i(zmaVar.c(e97Var3), true);
                    return;
                } else {
                    fqaVar.i(false, false);
                    return;
                }
            }
            fqaVar.g0 = false;
            if (this == this.f) {
                i2 = es0Var.e;
            } else {
                i2 = es0Var.d;
            }
            fqaVar.k(i2, null, false);
            fqaVar.e0 = true;
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        zma zmaVar = this.s.a0;
        if (this.h == null) {
            this.h = new os2(viewGroup.getContext(), zmaVar.c);
        }
        fqa fqaVar = new fqa(this.c, this.h, zmaVar.b);
        fqaVar.x0 = true;
        fqaVar.setGradientView(null);
        fqaVar.e0 = true;
        return new ue9(fqaVar);
    }

    @Override
    public final void I() {
    }
}
