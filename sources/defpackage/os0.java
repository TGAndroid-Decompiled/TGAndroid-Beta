package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public class os0 extends ge9 {
    public final Context c;
    public zdb e;
    public os0 f;
    public ws2 h;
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
    public final boolean D(zf9 zf9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        ca7 ca7Var;
        TL_stories.StoryItem storyItem;
        zdb zdbVar = this.e;
        if (zdbVar != null && i >= 0 && i < zdbVar.i.size() && (ca7Var = (ca7) this.e.i.get(i)) != null && (storyItem = ca7Var.l) != null) {
            return jh6.e0(storyItem.date, true);
        }
        return null;
    }

    @Override
    public final void G(ye9 ye9Var, float f, int[] iArr) {
        int i;
        int measuredHeight = ye9Var.getChildAt(0).getMeasuredHeight();
        os0 os0Var = this.f;
        ps0 ps0Var = this.s;
        if (this == os0Var) {
            i = ps0Var.e;
        } else {
            i = ps0Var.d;
        }
        int ceil = (int) (Math.ceil(b() / i) * measuredHeight);
        int measuredHeight2 = ye9Var.getMeasuredHeight() - ye9Var.getPaddingTop();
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
        zna znaVar = this.s.a0;
        if (this.e != null && (X1 = li7.s1(znaVar.b).X1(Long.valueOf(znaVar.d))) != null && X1.bot && X1.bot_has_main_app && X1.bot_can_edit) {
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
                    max = Math.max(2, uma.p1);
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
        zdb zdbVar = this.e;
        boolean A = zr8.A(zdbVar);
        ps0 ps0Var = this.s;
        if (A) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = li7.s1(this.e.c).O1().E(ps0Var.a0.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    leb lebVar = (leb) E.get(i);
                    kgb kgbVar = lebVar.c;
                    if (kgbVar != null && !kgbVar.g && TextUtils.equals(kgbVar.K0, zdbVar.E)) {
                        arrayList.add(lebVar);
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
    public final void t(zf9 zf9Var, int i) {
        int i2;
        boolean z;
        int i3;
        int i4;
        if (this.e != null) {
            View view = zf9Var.a;
            if (!(view instanceof hra)) {
                return;
            }
            hra hraVar = (hra) view;
            hraVar.e0 = true;
            ps0 ps0Var = this.s;
            ArrayList arrayList = this.d;
            if (i >= 0 && i < arrayList.size()) {
                leb lebVar = (leb) arrayList.get(i);
                hraVar.g0 = false;
                ca7 ca7Var = lebVar.L;
                if (ca7Var == null) {
                    TL_stories.TL_storyItem tL_storyItem = new TL_stories.TL_storyItem();
                    long j = lebVar.a;
                    int i5 = (int) (j ^ (j >>> 32));
                    tL_storyItem.messageId = i5;
                    tL_storyItem.id = i5;
                    tL_storyItem.attachPath = lebVar.f;
                    ca7 ca7Var2 = new ca7(this.e.c, tL_storyItem);
                    lebVar.L = ca7Var2;
                    ca7Var2.m = lebVar;
                    ca7Var = ca7Var2;
                }
                if (this == this.f) {
                    i4 = ps0Var.e;
                } else {
                    i4 = ps0Var.d;
                }
                hraVar.k(i4, ca7Var, false);
                hraVar.e0 = true;
                hraVar.setReorder(false);
                hraVar.i(false, false);
                return;
            }
            int size = i - arrayList.size();
            if (size >= 0 && size < this.e.i.size()) {
                ca7 ca7Var3 = (ca7) this.e.i.get(size);
                if (ca7Var3 != null && this.e.m(ca7Var3.f1())) {
                    z = true;
                } else {
                    z = false;
                }
                hraVar.g0 = z;
                hraVar.setReorder(true);
                if (this == this.f) {
                    i3 = ps0Var.e;
                } else {
                    i3 = ps0Var.d;
                }
                hraVar.k(i3, ca7Var3, false);
                zna znaVar = ps0Var.a0;
                if (znaVar.H.F1 && ca7Var3 != null) {
                    hraVar.i(znaVar.c(ca7Var3), true);
                    return;
                } else {
                    hraVar.i(false, false);
                    return;
                }
            }
            hraVar.g0 = false;
            if (this == this.f) {
                i2 = ps0Var.e;
            } else {
                i2 = ps0Var.d;
            }
            hraVar.k(i2, null, false);
            hraVar.e0 = true;
        }
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        zna znaVar = this.s.a0;
        if (this.h == null) {
            this.h = new ws2(viewGroup.getContext(), znaVar.c);
        }
        hra hraVar = new hra(this.c, this.h, znaVar.b);
        hraVar.x0 = true;
        hraVar.setGradientView(null);
        hraVar.e0 = true;
        return new zf9(hraVar);
    }

    @Override
    public final void I() {
    }
}
