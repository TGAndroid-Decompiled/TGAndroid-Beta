package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class qr0 extends bb9 {
    public final Context c;
    public qab e;
    public qr0 f;
    public as2 h;
    public boolean r;
    public final rr0 s;
    public final ArrayList d = new ArrayList();
    public final ArrayList n = new ArrayList();

    public qr0(rr0 rr0Var, Context context) {
        this.s = rr0Var;
        this.c = context;
        M();
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        a87 a87Var;
        TL_stories.StoryItem storyItem;
        qab qabVar = this.e;
        if (qabVar != null && i >= 0 && i < qabVar.i.size() && (a87Var = (a87) this.e.i.get(i)) != null && (storyItem = a87Var.l) != null) {
            return ve6.e0(storyItem.date, true);
        }
        return null;
    }

    @Override
    public final void G(tb9 tb9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = tb9Var.getChildAt(0).getMeasuredHeight();
        qr0 qr0Var = this.f;
        rr0 rr0Var = this.s;
        if (this == qr0Var) {
            i = rr0Var.e;
        } else {
            i = rr0Var.d;
        }
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = tb9Var.getMeasuredHeight() - tb9Var.getPaddingTop();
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
        ala alaVar = this.s.a0;
        if (this.e != null && (X1 = fg7.s1(alaVar.b).X1(Long.valueOf(alaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
            return true;
        }
        return false;
    }

    public final void M() {
        int max;
        if (this.e != null) {
            rr0 rr0Var = this.s;
            if ((!rr0Var.J || (rr0Var.I && b() > 1)) && b() > 0) {
                boolean z = false;
                if (b() < 5) {
                    max = Math.max(1, b());
                    rr0Var.d = max;
                    if (max == 1) {
                        z = true;
                    }
                    rr0Var.I = z;
                } else if (rr0Var.I || (max = rr0Var.d) == 1) {
                    rr0Var.I = false;
                    max = Math.max(2, vja.q1);
                    rr0Var.d = max;
                }
                rr0Var.h.x1(max);
                rr0Var.J = true;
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
        qab qabVar = this.e;
        boolean A = yo8.A(qabVar);
        rr0 rr0Var = this.s;
        if (A) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = fg7.s1(this.e.c).O1().E(rr0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    cbb cbbVar = (cbb) E.get(i);
                    cdb cdbVar = cbbVar.c;
                    if (cdbVar != null && !cdbVar.g && TextUtils.equals(cdbVar.K0, qabVar.E)) {
                        arrayList.add(cbbVar);
                    }
                }
            }
        }
        super.f();
        qr0 qr0Var = this.f;
        if (qr0Var != null) {
            qr0Var.f();
        }
        if (this != rr0Var.x) {
            M();
            rr0Var.c();
        }
    }

    @Override
    public final void t(yc9 yc9Var, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        if (this.e != null) {
            View view = yc9Var.a;
            if (!(view instanceof ioa)) {
                return;
            }
            ioa ioaVar = (ioa) view;
            ioaVar.e0 = true;
            rr0 rr0Var = this.s;
            ArrayList arrayList = this.d;
            if (i >= 0 && i < arrayList.size()) {
                cbb cbbVar = (cbb) arrayList.get(i);
                ioaVar.g0 = false;
                a87 a87Var = cbbVar.L;
                if (a87Var == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = cbbVar.a;
                    int i5 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i5;
                    tL_storyItem.id = i5;
                    tL_storyItem.attachPath = cbbVar.f;
                    a87 a87Var2 = new a87(this.e.c, tL_storyItem);
                    cbbVar.L = a87Var2;
                    a87Var2.m = cbbVar;
                    a87Var = a87Var2;
                }
                if (this == this.f) {
                    i4 = rr0Var.e;
                } else {
                    i4 = rr0Var.d;
                }
                ioaVar.k(i4, a87Var, false);
                ioaVar.e0 = true;
                ioaVar.setReorder(false);
                ioaVar.i(false, false);
                return;
            }
            int size = i - arrayList.size();
            if (size >= 0 && size < this.e.i.size()) {
                a87 a87Var3 = (a87) this.e.i.get(size);
                if (a87Var3 != null && this.e.m(a87Var3.e1())) {
                    z = true;
                } else {
                    z = false;
                }
                ioaVar.g0 = z;
                ioaVar.setReorder(true);
                if (this == this.f) {
                    i3 = rr0Var.e;
                } else {
                    i3 = rr0Var.d;
                }
                ioaVar.k(i3, a87Var3, false);
                ala alaVar = rr0Var.a0;
                if (alaVar.H.F1 && a87Var3 != null) {
                    ioaVar.i(alaVar.c(a87Var3), true);
                    return;
                } else {
                    ioaVar.i(false, false);
                    return;
                }
            }
            ioaVar.g0 = false;
            if (this == this.f) {
                i2 = rr0Var.e;
            } else {
                i2 = rr0Var.d;
            }
            ioaVar.k(i2, null, false);
            ioaVar.e0 = true;
        }
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        ala alaVar = this.s.a0;
        if (this.h == null) {
            this.h = new as2(viewGroup.getContext(), alaVar.c);
        }
        ioa ioaVar = new ioa(this.c, this.h, alaVar.b);
        ioaVar.x0 = true;
        ioaVar.setGradientView(null);
        ioaVar.e0 = true;
        return new yc9(ioaVar);
    }

    @Override
    public final void I() {
    }
}
