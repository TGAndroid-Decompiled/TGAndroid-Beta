package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
public final class pv7 implements View.OnClickListener {
    public final byte a;
    public final tv7 b;

    public pv7(tv7 tv7Var, byte b) {
        this.a = b;
        this.b = tv7Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        tv7 tv7Var = this.b;
        switch (b) {
            case 0:
                TextView textView = tv7Var.u1;
                bw5 G = bw5.G(tv7Var.c, tv7Var.J0, textView);
                int[] iArr = tv7.z1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    if (i2 == tv7Var.x1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    G.h(new rg7(tv7Var, i2, (byte) 4), nd6.G(i2 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                G.W(5);
                tv7Var.C0(textView, G, true);
                return;
            case 1:
                tv7 tv7Var2 = this.b;
                c61 c61Var = tv7Var2.v1;
                if (c61Var.e0 && !c61Var.R) {
                    if (ye7.t1(tv7Var2.a).y2()) {
                        i5.b(tv7Var2.a);
                        return;
                    }
                    hm.t1(tv7Var2.r1);
                    long j = tv7Var2.w1;
                    int i3 = tv7Var2.x1;
                    c61Var.setLoading(true);
                    int i4 = tv7Var2.a;
                    String str = tv7Var2.l1.slug;
                    rv7 rv7Var = new rv7(tv7Var2, j, i3, (byte) 0);
                    HashMap hashMap = av7.a;
                    jaa.B(i4);
                    long D = jaa.D();
                    nh7 a0 = nh7.a0(i4);
                    a0.a.c(new nd2(a0, D, str, j, i3, rv7Var));
                    return;
                }
                return;
            default:
                ytc.L0(tv7Var.a, tv7Var.J0, tv7Var.getContext());
                return;
        }
    }
}
