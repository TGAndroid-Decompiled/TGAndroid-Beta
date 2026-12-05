package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class uh5 extends sd9 {
    public final Context c;
    public final j2a d;
    public sh5 e;
    public int f;
    public boolean h;
    public int n;
    public int r;
    public int s;
    public int w;
    public final vh5 x;

    public uh5(vh5 vh5Var, Context context) {
        this.x = vh5Var;
        this.c = context;
        j2a j2aVar = new j2a(true);
        this.d = j2aVar;
        j2aVar.a = new th5(this);
    }

    @Override
    public final void A(ue9 ue9Var) {
        View view = ue9Var.a;
        if (view instanceof wn6) {
            ((wn6) view).a();
        }
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        View view = ue9Var.a;
        if ((!(view instanceof wn6) || !this.x.V1.contains(Long.valueOf(((wn6) view).getUserId()))) && ue9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.f;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 2;
        }
        if (i == this.r) {
            return 3;
        }
        if (i != this.w && i != this.s) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void f() {
        this.f = 1;
        j2a j2aVar = this.d;
        int size = j2aVar.g.size();
        if (size != 0) {
            int i = this.f;
            this.s = i;
            this.f = size + 1 + i;
        } else {
            this.s = -1;
        }
        int size2 = j2aVar.e.size();
        if (size2 != 0) {
            int i2 = this.f;
            this.w = i2;
            this.f = size2 + 1 + i2;
        } else {
            this.w = -1;
        }
        int i3 = this.f;
        this.f = i3 + 1;
        this.r = i3;
        super.f();
    }

    @Override
    public final void t(defpackage.ue9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh5.t(ue9, int):void");
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        wn6 wn6Var;
        if (i != 0) {
            Context context = this.c;
            if (i != 1) {
                if (i != 2) {
                    wn6Var = new View(context);
                } else {
                    ?? view = new View(context);
                    view.setLayoutParams(new ge9(-1, pl.M(56.0f)));
                    wn6Var = view;
                }
            } else {
                ?? q95Var = new q95(context, null);
                jwb.h(lvb.ah, null, q95Var);
                q95Var.setTextColor(lvb.Hh);
                wn6Var = q95Var;
            }
        } else {
            wn6 wn6Var2 = new wn6(this.c, 2, 2, false, null);
            wn6Var2.setCustomRightImage(2131232200);
            wn6Var2.setNameColor(lvb.w0(null, lvb.eh, false));
            int w0 = lvb.w0(null, lvb.ch, false);
            int w02 = lvb.w0(null, lvb.gh, false);
            wn6Var2.P = true;
            wn6Var2.I = w0;
            wn6Var2.J = w02;
            wn6Var2.setDividerColor(lvb.kh);
            wn6Var = wn6Var2;
        }
        return new ue9(wn6Var);
    }
}
