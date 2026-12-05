package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class tm2 extends yd9 {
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
                return ((eb7) this.f).N.size();
        }
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        byte b = this.c;
        boolean z = true;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                um2 um2Var = (um2) ue9Var.a;
                rm2 rm2Var = (rm2) rm2.a().get(i);
                if (i != um2Var.s) {
                    z = false;
                }
                um2Var.setDrawable(new sm2(rm2Var, false));
                um2Var.b(rm2Var.equals(((vm2) callback).b), z);
                um2Var.s = i;
                return;
            default:
                eb7 eb7Var = (eb7) callback;
                ArrayList arrayList = eb7Var.N;
                e97 e97Var = (e97) arrayList.get((b() - 1) - i);
                ld2 ld2Var = (ld2) ue9Var.a;
                z87 j = eb7Var.j(e97Var);
                if (j == null) {
                    z = false;
                }
                ld2Var.setInvalidatesParent(z);
                ld2Var.z3(e97Var, j, false, false, false, false);
                if (!eb7Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !e97Var.o5()) {
                    eb7Var.Q = ld2Var;
                    Point point = pl.q;
                    ld2Var.B3(point.x, point.y);
                    eb7Var.R = e97Var.f1();
                    return;
                }
                return;
        }
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                b1c b1cVar = new b1c((Activity) context);
                b1cVar.setLayoutParams(new ge9(pl.M(46.0f), pl.M(56.0f)));
                b1cVar.setBackground(lvb.f0(553648127, 1, -1));
                return new ue9(b1cVar);
            default:
                eb7 eb7Var = (eb7) this.f;
                db7 db7Var = new db7(eb7Var, context, eb7Var.c, (hvb) this.e);
                db7Var.setDelegate(new tj5((byte) 22));
                return new ue9(db7Var);
        }
    }

    @Override
    public final void y(ue9 ue9Var) {
        switch (this.c) {
            case 0:
                um2 um2Var = (um2) ue9Var.a;
                ((tn4) this.e).a(um2Var);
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
    public final void z(ue9 ue9Var) {
        switch (this.c) {
            case 0:
                ((tn4) this.e).d.remove((um2) ue9Var.a);
                return;
            default:
                return;
        }
    }
}
