package defpackage;

import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class tp8 extends lp8 {
    public final xa7 b;
    public final RadialProgress2 c;

    public tp8(xa7 xa7Var) {
        this.b = xa7Var;
        RadialProgress2 radialProgress2 = new RadialProgress2(null, null);
        this.c = radialProgress2;
        TLRPC.Document I0 = xa7Var.I0();
        if (xa7.j3(I0)) {
            TLRPC.PhotoSize y = og4.y(I0.thumbs, nm.M(22.0f), true, null, false);
            radialProgress2.i(og4.y(I0.thumbs, nm.M(44.0f), true, y, true), y, I0, xa7Var);
        } else {
            String u0 = xa7.u0(I0, true);
            if (!TextUtils.isEmpty(u0)) {
                radialProgress2.g(u0);
            } else {
                radialProgress2.h(null, null, null);
            }
        }
        radialProgress2.f(aje.Te, aje.Ue, aje.fd, aje.gd);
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
