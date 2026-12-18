package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
public final class l88 implements View.OnClickListener {
    public final byte a;
    public final o88 b;

    public l88(o88 o88Var, byte b) {
        this.a = b;
        this.b = o88Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        o88 o88Var = this.b;
        switch (b) {
            case 0:
                TextView textView = o88Var.t1;
                y56 I = y56.I(o88Var.c, o88Var.K0, textView);
                int[] iArr = o88.y1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    if (i2 == o88Var.w1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new do7(o88Var, i2, (byte) 8), on6.G(i2 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                o88Var.v0(textView, I, true);
                return;
            case 1:
                o88 o88Var2 = this.b;
                f71 f71Var = o88Var2.u1;
                if (f71Var.h0 && !f71Var.U) {
                    if (ep7.s1(o88Var2.a).x2()) {
                        i5.b(o88Var2.a);
                        return;
                    }
                    cm.w1(o88Var2.q1);
                    long j = o88Var2.v1;
                    int i3 = o88Var2.w1;
                    f71Var.setLoading(true);
                    int i4 = o88Var2.a;
                    String str = o88Var2.k1.slug;
                    tz7 tz7Var = new tz7(o88Var2, j, i3, (byte) 1);
                    HashMap hashMap = r78.a;
                    noa.B(i4);
                    long D = noa.D();
                    sr7 a0 = sr7.a0(i4);
                    a0.a.b(new of2(a0, D, str, j, i3, tz7Var));
                    return;
                }
                return;
            default:
                vbd.W0(o88Var.a, o88Var.K0, o88Var.getContext());
                return;
        }
    }
}
