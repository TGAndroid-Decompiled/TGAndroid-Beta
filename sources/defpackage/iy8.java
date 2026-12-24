package defpackage;

import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class iy8 extends ay8 {
    public final fi7 b;
    public final RadialProgress2 c;

    public iy8(fi7 fi7Var) {
        this.b = fi7Var;
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.c = radialProgress2;
        TLRPC.Document I0 = fi7Var.I0();
        if (fi7.i3(I0)) {
            TLRPC.PhotoSize y = ok4.y(I0.thumbs, cn.M(22.0f), true, null, false);
            radialProgress2.i(ok4.y(I0.thumbs, cn.M(44.0f), true, y, true), y, I0, fi7Var);
        } else {
            String u0 = fi7.u0(I0, true);
            if (!TextUtils.isEmpty(u0)) {
                radialProgress2.g(u0);
            } else {
                radialProgress2.h(null, null, null);
            }
        }
        radialProgress2.f(l8c.Te, l8c.Ue, l8c.fd, l8c.gd);
    }

    @Override
    public final void a(View view) {
        super.a(view);
        RadialProgress2 radialProgress2 = this.c;
        radialProgress2.l(view);
        radialProgress2.d();
        radialProgress2.setIcon(0, false, false);
    }

    @Override
    public final void b() {
        super.b();
        this.c.e();
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        RadialProgress2 radialProgress2 = this.c;
        radialProgress2.setCircleRadius(i / 2);
        radialProgress2.o(0, 0, i, i2);
        radialProgress2.draw(canvas);
    }
}
