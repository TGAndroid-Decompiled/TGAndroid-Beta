package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class ro2 extends gn9 {
    public final byte c;
    public final Context d;
    public final Object e;
    public final KeyEvent.Callback f;

    public ro2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override
    public final int b() {
        switch (this.c) {
            case 0:
                return po2.a().size();
            default:
                return ((ui7) this.f).Q.size();
        }
    }

    @Override
    public final void t(co9 co9Var, int i) {
        byte b = this.c;
        boolean z = true;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                so2 so2Var = (so2) co9Var.a;
                po2 po2Var = (po2) po2.a().get(i);
                if (i != so2Var.s) {
                    z = false;
                }
                so2Var.setDrawable(new qo2(po2Var, false));
                so2Var.b(po2Var.equals(((to2) callback).b), z);
                so2Var.s = i;
                return;
            default:
                ui7 ui7Var = (ui7) callback;
                ArrayList arrayList = ui7Var.Q;
                ug7 ug7Var = (ug7) arrayList.get((b() - 1) - i);
                bf2 bf2Var = (bf2) co9Var.a;
                pg7 j = ui7Var.j(ug7Var);
                if (j == null) {
                    z = false;
                }
                bf2Var.setInvalidatesParent(z);
                bf2Var.D3(ug7Var, j, false, false, false, false);
                if (!ui7Var.S.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !ug7Var.u5()) {
                    ui7Var.T = bf2Var;
                    Point point = cm.q;
                    bf2Var.F3(point.x, point.y);
                    ui7Var.U = ug7Var.f1();
                    return;
                }
                return;
        }
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                hcc hccVar = new hcc((Activity) context);
                hccVar.setLayoutParams(new on9(cm.M(46.0f), cm.M(56.0f)));
                hccVar.setBackground(j6c.c0(553648127, 1, -1));
                return new co9(hccVar);
            default:
                ui7 ui7Var = (ui7) this.f;
                ti7 ti7Var = new ti7(ui7Var, context, ui7Var.c, (f6c) this.e);
                ti7Var.setDelegate(new en2((byte) 23));
                return new co9(ti7Var);
        }
    }

    @Override
    public final void y(co9 co9Var) {
        switch (this.c) {
            case 0:
                so2 so2Var = (so2) co9Var.a;
                ((hs4) this.e).a(so2Var);
                int i = so2Var.s;
                if (i >= 0 && i < po2.a().size()) {
                    po2 po2Var = (po2) po2.a().get(so2Var.s);
                    so2Var.setDrawable(new qo2(po2Var, false));
                    so2Var.b(po2Var.equals(((to2) this.f).b), false);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void z(co9 co9Var) {
        switch (this.c) {
            case 0:
                ((hs4) this.e).d.remove((so2) co9Var.a);
                return;
            default:
                return;
        }
    }
}
