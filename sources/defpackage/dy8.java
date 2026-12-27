package defpackage;

import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class dy8 extends vx8 {
    public final vh7 b;
    public final RadialProgress2 c;

    public dy8(vh7 vh7Var) {
        this.b = vh7Var;
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.c = radialProgress2;
        TLRPC.Document I0 = vh7Var.I0();
        if (vh7.i3(I0)) {
            TLRPC.PhotoSize y = hk4.y(I0.thumbs, an.M(22.0f), true, null, false);
            radialProgress2.i(hk4.y(I0.thumbs, an.M(44.0f), true, y, true), y, I0, vh7Var);
        } else {
            String u0 = vh7.u0(I0, true);
            if (!TextUtils.isEmpty(u0)) {
                radialProgress2.g(u0);
            } else {
                radialProgress2.h(null, null, null);
            }
        }
        radialProgress2.f(ord.Te, ord.Ue, ord.fd, ord.gd);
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
