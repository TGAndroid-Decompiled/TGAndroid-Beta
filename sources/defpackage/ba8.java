package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
public final class ba8 implements View.OnClickListener {
    public final byte a;
    public final ea8 b;

    public ba8(ea8 ea8Var, byte b) {
        this.a = b;
        this.b = ea8Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        ea8 ea8Var = this.b;
        switch (b) {
            case 0:
                TextView textView = ea8Var.t1;
                g76 I = g76.I(ea8Var.c, ea8Var.K0, textView);
                int[] iArr = ea8.y1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    if (i2 == ea8Var.w1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new ds7(ea8Var, i2, (byte) 7), xo6.G(i2 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                ea8Var.x0(textView, I, true);
                return;
            case 1:
                ea8 ea8Var2 = this.b;
                f81 f81Var = ea8Var2.u1;
                if (f81Var.h0 && !f81Var.U) {
                    if (pq7.v1(ea8Var2.a).A2()) {
                        i5.b(ea8Var2.a);
                        return;
                    }
                    cn.x1(ea8Var2.q1);
                    long j = ea8Var2.v1;
                    int i3 = ea8Var2.w1;
                    f81Var.setLoading(true);
                    int i4 = ea8Var2.a;
                    String str = ea8Var2.k1.slug;
                    g18 g18Var = new g18(ea8Var2, j, i3, (byte) 1);
                    HashMap hashMap = g98.a;
                    eqa.B(i4);
                    long D = eqa.D();
                    et7 a0 = et7.a0(i4);
                    a0.a.b(new sg2(a0, D, str, j, i3, g18Var));
                    return;
                }
                return;
            default:
                ied.W0(ea8Var.a, ea8Var.K0, ea8Var.getContext());
                return;
        }
    }
}
