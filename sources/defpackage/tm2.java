package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class tm2 extends rc9 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public tm2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                return rm2.a().size();
            default:
                return ((sa7) this.f).N.size();
        }
    }

    @Override
    public final void t(od9 od9Var, int i) {
        byte b = this.c;
        boolean z = true;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                um2 um2Var = (um2) od9Var.a;
                rm2 rm2Var = (rm2) rm2.a().get(i);
                if (i != um2Var.s) {
                    z = false;
                }
                um2Var.setDrawable(new sm2(rm2Var, false));
                um2Var.b(rm2Var.equals(((vm2) callback).b), z);
                um2Var.s = i;
                return;
            default:
                sa7 sa7Var = (sa7) callback;
                ArrayList arrayList = sa7Var.N;
                s87 s87Var = (s87) arrayList.get((b() - 1) - i);
                ld2 ld2Var = (ld2) od9Var.a;
                n87 j = sa7Var.j(s87Var);
                if (j == null) {
                    z = false;
                }
                ld2Var.setInvalidatesParent(z);
                ld2Var.z3(s87Var, j, false, false, false, false);
                if (!sa7Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !s87Var.n5()) {
                    sa7Var.Q = ld2Var;
                    Point point = ol.q;
                    ld2Var.B3(point.x, point.y);
                    sa7Var.R = s87Var.e1();
                    return;
                }
                return;
        }
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                lzb lzbVar = new lzb((Activity) context);
                lzbVar.setLayoutParams(new ad9(ol.M(46.0f), ol.M(56.0f)));
                lzbVar.setBackground(wtb.f0(553648127, 1, -1));
                return new od9(lzbVar);
            default:
                sa7 sa7Var = (sa7) this.f;
                ra7 ra7Var = new ra7(sa7Var, context, sa7Var.c, (rtb) this.e);
                ra7Var.setDelegate(new jj5((byte) 22));
                return new od9(ra7Var);
        }
    }

    @Override
    public final void y(od9 od9Var) {
        switch (this.c) {
            case 0:
                um2 um2Var = (um2) od9Var.a;
                ((in4) this.e).a(um2Var);
                int i = um2Var.s;
                if (i >= 0 && i < rm2.a().size()) {
                    rm2 rm2Var = (rm2) rm2.a().get(um2Var.s);
                    um2Var.setDrawable(new sm2(rm2Var, false));
                    um2Var.b(rm2Var.equals(((vm2) this.f).b), false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void z(od9 od9Var) {
        switch (this.c) {
            case 0:
                ((in4) this.e).d.remove((um2) od9Var.a);
                return;
            default:
                return;
        }
    }
}
