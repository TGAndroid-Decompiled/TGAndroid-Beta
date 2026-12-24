package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
public final class n38 implements View.OnClickListener {
    public final byte a;
    public final q38 b;

    public n38(q38 q38Var, byte b) {
        this.a = b;
        this.b = q38Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        q38 q38Var = this.b;
        switch (b) {
            case 0:
                TextView textView = q38Var.q1;
                g16 I = g16.I(q38Var.c, q38Var.H0, textView);
                int[] iArr = q38.v1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    if (i2 == q38Var.t1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new cm7(q38Var, i2, (byte) 7), wi6.G(i2 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                q38Var.x0(textView, I, true);
                return;
            case 1:
                q38 q38Var2 = this.b;
                l61 l61Var = q38Var2.r1;
                if (l61Var.e0 && !l61Var.R) {
                    if (pk7.u1(q38Var2.a).y2()) {
                        i5.b(q38Var2.a);
                        return;
                    }
                    bm.x1(q38Var2.n1);
                    long j = q38Var2.s1;
                    int i3 = q38Var2.t1;
                    l61Var.setLoading(true);
                    int i4 = q38Var2.a;
                    String str = q38Var2.h1.slug;
                    wu7 wu7Var = new wu7(q38Var2, j, i3, (byte) 1);
                    HashMap hashMap = t28.a;
                    pia.B(i4);
                    long D = pia.D();
                    en7 a0 = en7.a0(i4);
                    a0.a.b(new le2(a0, D, str, j, i3, wu7Var));
                    return;
                }
                return;
            default:
                s4d.P0(q38Var.a, q38Var.H0, q38Var.getContext());
                return;
        }
    }
}
