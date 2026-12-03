package defpackage;

import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class nm8 extends fm8 {
    public final u87 b;
    public final RadialProgress2 c;

    public nm8(u87 u87Var) {
        this.b = u87Var;
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.c = radialProgress2;
        TLRPC.Document F0 = u87Var.F0();
        if (u87.X2(F0)) {
            TLRPC.PhotoSize x = qe4.x(F0.thumbs, pl.M(22.0f), true, null, false);
            radialProgress2.j(qe4.x(F0.thumbs, pl.M(44.0f), true, x, true), x, F0, u87Var);
        } else {
            String t0 = u87.t0(F0, true);
            if (!TextUtils.isEmpty(t0)) {
                radialProgress2.h(t0);
            } else {
                radialProgress2.i(null, null, null);
            }
        }
        radialProgress2.g(wtb.Ze, wtb.af, wtb.ld, wtb.md);
    }

    @Override
    public final void a(View view) {
        super.a(view);
        RadialProgress2 radialProgress2 = this.c;
        radialProgress2.m(view);
        radialProgress2.e();
        radialProgress2.setIcon(0, false, false);
    }

    @Override
    public final void b() {
        super.b();
        this.c.f();
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        RadialProgress2 radialProgress2 = this.c;
        radialProgress2.setCircleRadius(i / 2);
        radialProgress2.p(0, 0, i, i2);
        radialProgress2.draw(canvas);
    }
}
