package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class tm2 extends sc9 {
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
                return ((ta7) this.f).N.size();
        }
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        byte b = this.c;
        boolean z = true;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                um2 um2Var = (um2) pd9Var.a;
                rm2 rm2Var = (rm2) rm2.a().get(i);
                if (i != um2Var.s) {
                    z = false;
                }
                um2Var.setDrawable(new sm2(rm2Var, false));
                um2Var.b(rm2Var.equals(((vm2) callback).b), z);
                um2Var.s = i;
                return;
            default:
                ta7 ta7Var = (ta7) callback;
                ArrayList arrayList = ta7Var.N;
                t87 t87Var = (t87) arrayList.get((b() - 1) - i);
                ld2 ld2Var = (ld2) pd9Var.a;
                o87 j = ta7Var.j(t87Var);
                if (j == null) {
                    z = false;
                }
                ld2Var.setInvalidatesParent(z);
                ld2Var.z3(t87Var, j, false, false, false, false);
                if (!ta7Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !t87Var.n5()) {
                    ta7Var.Q = ld2Var;
                    Point point = ol.q;
                    ld2Var.B3(point.x, point.y);
                    ta7Var.R = t87Var.e1();
                    return;
                }
                return;
        }
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                mzb mzbVar = new mzb((Activity) context);
                mzbVar.setLayoutParams(new bd9(ol.M(46.0f), ol.M(56.0f)));
                mzbVar.setBackground(xtb.f0(553648127, 1, -1));
                return new pd9(mzbVar);
            default:
                ta7 ta7Var = (ta7) this.f;
                sa7 sa7Var = new sa7(ta7Var, context, ta7Var.c, (stb) this.e);
                sa7Var.setDelegate(new kj5((byte) 22));
                return new pd9(sa7Var);
        }
    }

    @Override
    public final void y(pd9 pd9Var) {
        switch (this.c) {
            case 0:
                um2 um2Var = (um2) pd9Var.a;
                ((jn4) this.e).a(um2Var);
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
    public final void z(pd9 pd9Var) {
        switch (this.c) {
            case 0:
                ((jn4) this.e).d.remove((um2) pd9Var.a);
                return;
            default:
                return;
        }
    }
}
