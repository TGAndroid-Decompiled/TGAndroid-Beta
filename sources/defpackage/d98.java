package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
public final class d98 implements View.OnClickListener {
    public final byte a;
    public final g98 b;

    public d98(g98 g98Var, byte b) {
        this.a = b;
        this.b = g98Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        g98 g98Var = this.b;
        switch (b) {
            case 0:
                TextView textView = g98Var.t1;
                d76 I = d76.I(g98Var.c, g98Var.K0, textView);
                int[] iArr = g98.y1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    if (i2 == g98Var.w1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new pr7(g98Var, i2, (byte) 7), uo6.G(i2 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                g98Var.x0(textView, I, true);
                return;
            case 1:
                g98 g98Var2 = this.b;
                d81 d81Var = g98Var2.u1;
                if (d81Var.h0 && !d81Var.U) {
                    if (cq7.w1(g98Var2.a).B2()) {
                        i5.b(g98Var2.a);
                        return;
                    }
                    cn.x1(g98Var2.q1);
                    long j = g98Var2.v1;
                    int i3 = g98Var2.w1;
                    d81Var.setLoading(true);
                    int i4 = g98Var2.a;
                    String str = g98Var2.k1.slug;
                    s08 s08Var = new s08(g98Var2, j, i3, (byte) 1);
                    HashMap hashMap = j88.a;
                    epa.B(i4);
                    long D = epa.D();
                    qs7 a0 = qs7.a0(i4);
                    a0.a.b(new qg2(a0, D, str, j, i3, s08Var));
                    return;
                }
                return;
            default:
                ycd.Y0(g98Var.a, g98Var.K0, g98Var.getContext());
                return;
        }
    }
}
