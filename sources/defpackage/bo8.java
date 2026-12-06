package defpackage;

import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class bo8 extends tn8 {
    public final k97 b;
    public final RadialProgress2 c;

    public bo8(k97 k97Var) {
        this.b = k97Var;
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.c = radialProgress2;
        TLRPC.Document F0 = k97Var.F0();
        if (k97.X2(F0)) {
            TLRPC.PhotoSize x = df4.x(F0.thumbs, ul.M(22.0f), true, null, false);
            radialProgress2.j(df4.x(F0.thumbs, ul.M(44.0f), true, x, true), x, F0, k97Var);
        } else {
            String t0 = k97.t0(F0, true);
            if (!TextUtils.isEmpty(t0)) {
                radialProgress2.h(t0);
            } else {
                radialProgress2.i(null, null, null);
            }
        }
        radialProgress2.g(svb.Ze, svb.af, svb.ld, svb.md);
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
