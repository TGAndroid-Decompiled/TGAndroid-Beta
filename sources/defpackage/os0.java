package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class os0 extends if9 {
    public final Context c;
    public lfb e;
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
    public final boolean D(bh9 bh9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        xa7 xa7Var;
        TL_stories.StoryItem storyItem;
        lfb lfbVar = this.e;
        if (lfbVar != null && i >= 0 && i < lfbVar.i.size() && (xa7Var = (xa7) this.e.i.get(i)) != null && (storyItem = xa7Var.l) != null) {
            return fi6.e0(storyItem.date, true);
        }
        return null;
    }

    @Override
    public final void G(ag9 ag9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = ag9Var.getChildAt(0).getMeasuredHeight();
        os0 os0Var = this.f;
        ps0 ps0Var = this.s;
        if (this == os0Var) {
            i = ps0Var.e;
        } else {
            i = ps0Var.d;
        }
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = ag9Var.getMeasuredHeight() - ag9Var.getPaddingTop();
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
        hpa hpaVar = this.s.a0;
        if (this.e != null && (X1 = ij7.s1(hpaVar.b).X1(Long.valueOf(hpaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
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
                    max = Math.max(2, doa.q1);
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
        lfb lfbVar = this.e;
        boolean B = zs8.B(lfbVar);
        ps0 ps0Var = this.s;
        if (B) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = ij7.s1(this.e.c).O1().E(ps0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    xfb xfbVar = (xfb) E.get(i);
                    whb whbVar = xfbVar.c;
                    if (whbVar != null && !whbVar.g && TextUtils.equals(whbVar.K0, lfbVar.E)) {
                        arrayList.add(xfbVar);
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
    public final void t(bh9 bh9Var, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        if (this.e != null) {
            View view = bh9Var.a;
            if (!(view instanceof qsa)) {
                return;
            }
            qsa qsaVar = (qsa) view;
            qsaVar.e0 = true;
            ps0 ps0Var = this.s;
            ArrayList arrayList = this.d;
            if (i >= 0 && i < arrayList.size()) {
                xfb xfbVar = (xfb) arrayList.get(i);
                qsaVar.g0 = false;
                xa7 xa7Var = xfbVar.L;
                if (xa7Var == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = xfbVar.a;
                    int i5 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i5;
                    tL_storyItem.id = i5;
                    tL_storyItem.attachPath = xfbVar.f;
                    xa7 xa7Var2 = new xa7(this.e.c, tL_storyItem);
                    xfbVar.L = xa7Var2;
                    xa7Var2.m = xfbVar;
                    xa7Var = xa7Var2;
                }
                if (this == this.f) {
                    i4 = ps0Var.e;
                } else {
                    i4 = ps0Var.d;
                }
                qsaVar.k(i4, xa7Var, false);
                qsaVar.e0 = true;
                qsaVar.setReorder(false);
                qsaVar.i(false, false);
                return;
            }
            int size = i - arrayList.size();
            if (size >= 0 && size < this.e.i.size()) {
                xa7 xa7Var3 = (xa7) this.e.i.get(size);
                if (xa7Var3 != null && this.e.m(xa7Var3.f1())) {
                    z = true;
                } else {
                    z = false;
                }
                qsaVar.g0 = z;
                qsaVar.setReorder(true);
                if (this == this.f) {
                    i3 = ps0Var.e;
                } else {
                    i3 = ps0Var.d;
                }
                qsaVar.k(i3, xa7Var3, false);
                hpa hpaVar = ps0Var.a0;
                if (hpaVar.H.F1 && xa7Var3 != null) {
                    qsaVar.i(hpaVar.c(xa7Var3), true);
                    return;
                } else {
                    qsaVar.i(false, false);
                    return;
                }
            }
            qsaVar.g0 = false;
            if (this == this.f) {
                i2 = ps0Var.e;
            } else {
                i2 = ps0Var.d;
            }
            qsaVar.k(i2, null, false);
            qsaVar.e0 = true;
        }
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        hpa hpaVar = this.s.a0;
        if (this.h == null) {
            this.h = new it2(viewGroup.getContext(), hpaVar.c);
        }
        qsa qsaVar = new qsa(this.c, this.h, hpaVar.b);
        qsaVar.x0 = true;
        qsaVar.setGradientView(null);
        qsaVar.e0 = true;
        return new bh9(qsaVar);
    }

    @Override
    public final void I() {
    }
}
