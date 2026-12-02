package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
public final class iy7 implements View.OnClickListener {
    public final byte a;
    public final my7 b;

    public iy7(my7 my7Var, byte b) {
        this.a = b;
        this.b = my7Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        my7 my7Var = this.b;
        switch (b) {
            case 0:
                TextView textView = my7Var.q1;
                cy5 I = cy5.I(my7Var.c, my7Var.H0, textView);
                int[] iArr = my7.v1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    if (i2 == my7Var.t1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new ni7(my7Var, i2, (byte) 5), pf6.G(i2 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                my7Var.w0(textView, I, true);
                return;
            case 1:
                my7 my7Var2 = this.b;
                a61 a61Var = my7Var2.r1;
                if (a61Var.e0 && !a61Var.R) {
                    if (zg7.s1(my7Var2.a).w2()) {
                        i5.b(my7Var2.a);
                        return;
                    }
                    ol.u1(my7Var2.n1);
                    long j = my7Var2.s1;
                    int i3 = my7Var2.t1;
                    a61Var.setLoading(true);
                    int i4 = my7Var2.a;
                    String str = my7Var2.h1.slug;
                    ky7 ky7Var = new ky7(my7Var2, j, i3, (byte) 0);
                    HashMap hashMap = tx7.a;
                    dda.B(i4);
                    long D = dda.D();
                    pj7 a0 = pj7.a0(i4);
                    a0.a.c(new xd2(a0, D, str, j, i3, ky7Var));
                    return;
                }
                return;
            default:
                ywc.O0(my7Var.a, my7Var.H0, my7Var.getContext());
                return;
        }
    }
}
