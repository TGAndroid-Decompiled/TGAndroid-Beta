package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
public final class rz7 implements View.OnClickListener {
    public final byte a;
    public final uz7 b;

    public rz7(uz7 uz7Var, byte b) {
        this.a = b;
        this.b = uz7Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        uz7 uz7Var = this.b;
        switch (b) {
            case 0:
                TextView textView = uz7Var.q1;
                ny5 I = ny5.I(uz7Var.c, uz7Var.H0, textView);
                int[] iArr = uz7.v1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    if (i2 == uz7Var.t1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new yi7(uz7Var, i2, (byte) 7), ag6.G(i2 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                uz7Var.w0(textView, I, true);
                return;
            case 1:
                uz7 uz7Var2 = this.b;
                b61 b61Var = uz7Var2.r1;
                if (b61Var.e0 && !b61Var.R) {
                    if (kh7.s1(uz7Var2.a).x2()) {
                        i5.b(uz7Var2.a);
                        return;
                    }
                    pl.v1(uz7Var2.n1);
                    long j = uz7Var2.s1;
                    int i3 = uz7Var2.t1;
                    b61Var.setLoading(true);
                    int i4 = uz7Var2.a;
                    String str = uz7Var2.h1.slug;
                    pr7 pr7Var = new pr7(uz7Var2, j, i3, (byte) 1);
                    HashMap hashMap = cz7.a;
                    kea.B(i4);
                    long D = kea.D();
                    ak7 a0 = ak7.a0(i4);
                    a0.a.b(new xd2(a0, D, str, j, i3, pr7Var));
                    return;
                }
                return;
            default:
                pyc.O0(uz7Var.a, uz7Var.H0, uz7Var.getContext());
                return;
        }
    }
}
