package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class ls0 extends za9 {
    public final Context c;
    public f8b e;
    public er2 f;
    public boolean n;
    public final qs0 r;
    public final qs0 s;
    public final ArrayList d = new ArrayList();
    public final ArrayList h = new ArrayList();

    public ls0(qs0 qs0Var, Context context) {
        this.s = qs0Var;
        this.r = qs0Var;
        this.c = context;
        M();
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return false;
    }

    @Override
    public final String F(int i) {
        z77 z77Var;
        e0d e0dVar;
        f8b f8bVar = this.e;
        if (f8bVar != null && i >= 0 && i < f8bVar.i.size() && (z77Var = (z77) this.e.i.get(i)) != null && (e0dVar = z77Var.l) != null) {
            return rf6.e0(e0dVar.date, true);
        }
        return null;
    }

    @Override
    public final void G(rb9 rb9Var, float f, int[] iArr) {
        int measuredHeight = rb9Var.getChildAt(0).getMeasuredHeight();
        qs0 qs0Var = this.r;
        int i = measuredHeight + qs0Var.f.b;
        int i2 = qs0Var.b;
        int ceil = (int) (Math.ceil(b() / i2) * i);
        int measuredHeight2 = rb9Var.getMeasuredHeight() - rb9Var.getPaddingTop();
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
        s8d b2;
        rja rjaVar = this.r.J;
        if (this.e != null && (b2 = gg7.w1(rjaVar.b).b2(Long.valueOf(rjaVar.d))) != null && b2.bot && b2.bot_has_main_app && b2.bot_can_edit) {
            return true;
        }
        return false;
    }

    public final void M() {
        if (this.e != null) {
            qs0 qs0Var = this.r;
            if ((!qs0Var.H || (qs0Var.y && b() > 1)) && b() > 0) {
                boolean z = false;
                if (b() < 5) {
                    int max = Math.max(1, b());
                    qs0Var.b = max;
                    if (max == 1) {
                        z = true;
                    }
                    qs0Var.y = z;
                } else if (qs0Var.y || qs0Var.b == 1) {
                    qs0Var.y = false;
                    qs0Var.b = Utilities.j(oia.q1, 6, 2);
                }
                bb5 bb5Var = qs0Var.h;
                if (bb5Var != null) {
                    bb5Var.c();
                }
                qs0Var.d.x1(qs0Var.b);
                qs0Var.H = true;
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
    public final void f() {
        f8b f8bVar = this.e;
        boolean B = qp8.B(f8bVar);
        boolean z = false;
        qs0 qs0Var = this.r;
        if (B) {
            ArrayList arrayList = this.d;
            arrayList.clear();
            ArrayList E = gg7.w1(this.e.c).S1().E(qs0Var.J.d);
            if (E != null) {
                for (int i = 0; i < E.size(); i++) {
                    s8b s8bVar = (s8b) E.get(i);
                    bbb bbbVar = s8bVar.c;
                    if (bbbVar != null && !bbbVar.g && TextUtils.equals(bbbVar.K0, f8bVar.E)) {
                        arrayList.add(s8bVar);
                    }
                }
            }
        }
        super.f();
        M();
        int i2 = qs0.K;
        qs0Var.c();
        r5b r5bVar = this.s.s;
        if (r5bVar != null) {
            f8b f8bVar2 = this.e;
            if (f8bVar2 != null && f8bVar2.C) {
                z = true;
            }
            r5bVar.e(z, true);
        }
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        boolean z;
        if (this.e != null) {
            View view = rc9Var.a;
            if (!(view instanceof wla)) {
                return;
            }
            wla wlaVar = (wla) view;
            wlaVar.h0 = true;
            ArrayList arrayList = this.d;
            qs0 qs0Var = this.r;
            if (i >= 0 && i < arrayList.size()) {
                s8b s8bVar = (s8b) arrayList.get(i);
                wlaVar.j0 = false;
                z77 z77Var = s8bVar.O;
                if (z77Var == null) {
                    e0d e0dVar = new e0d();
                    long j = s8bVar.a;
                    int i2 = (int) (j ^ (j >>> 32));
                    e0dVar.messageId = i2;
                    e0dVar.id = i2;
                    e0dVar.attachPath = s8bVar.f;
                    ps0 ps0Var = new ps0(this.e.c, e0dVar, (byte) 0);
                    s8bVar.O = ps0Var;
                    ps0Var.m = s8bVar;
                    z77Var = ps0Var;
                }
                wlaVar.k(qs0Var.b, z77Var, false);
                wlaVar.h0 = true;
                wlaVar.setReorder(false);
                wlaVar.j(false, false);
                return;
            }
            int size = i - arrayList.size();
            if (size >= 0 && size < this.e.i.size()) {
                z77 z77Var2 = (z77) this.e.i.get(size);
                if (z77Var2 != null && this.e.m(z77Var2.j1())) {
                    z = true;
                } else {
                    z = false;
                }
                wlaVar.j0 = z;
                wlaVar.setReorder(true);
                wlaVar.k(qs0Var.b, z77Var2, false);
                rja rjaVar = qs0Var.J;
                if (rjaVar.L.r1 && z77Var2 != null) {
                    wlaVar.j(rjaVar.c(z77Var2), true);
                    return;
                } else {
                    wlaVar.j(false, false);
                    return;
                }
            }
            wlaVar.j0 = false;
            wlaVar.k(qs0Var.b, null, false);
            wlaVar.h0 = true;
        }
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        rja rjaVar = this.r.J;
        if (this.f == null) {
            this.f = new er2(viewGroup.getContext(), rjaVar.c);
        }
        wla wlaVar = new wla(this.c, this.f, rjaVar.b);
        wlaVar.setSpaced(true);
        wlaVar.A0 = true;
        wlaVar.setGradientView(null);
        wlaVar.h0 = true;
        return new rc9(wlaVar);
    }

    @Override
    public final void I() {
    }
}
