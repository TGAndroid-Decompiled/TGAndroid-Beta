package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
public final class a28 implements View.OnClickListener {
    public final byte a;
    public final d28 b;

    public a28(d28 d28Var, byte b) {
        this.a = b;
        this.b = d28Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        d28 d28Var = this.b;
        switch (b) {
            case 0:
                TextView textView = d28Var.q1;
                v06 I = v06.I(d28Var.c, d28Var.H0, textView);
                int[] iArr = d28.v1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    if (i2 == d28Var.t1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new mi7(d28Var, i2, (byte) 8), ki6.G(i2 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                d28Var.w0(textView, I, true);
                return;
            case 1:
                d28 d28Var2 = this.b;
                o61 o61Var = d28Var2.r1;
                if (o61Var.e0 && !o61Var.R) {
                    if (oj7.s1(d28Var2.a).x2()) {
                        i5.b(d28Var2.a);
                        return;
                    }
                    bm.w1(d28Var2.n1);
                    long j = d28Var2.s1;
                    int i3 = d28Var2.t1;
                    o61Var.setLoading(true);
                    int i4 = d28Var2.a;
                    String str = d28Var2.h1.slug;
                    tt7 tt7Var = new tt7(d28Var2, j, i3, (byte) 1);
                    HashMap hashMap = g18.a;
                    tga.B(i4);
                    long D = tga.D();
                    cm7 a0 = cm7.a0(i4);
                    a0.a.b(new le2(a0, D, str, j, i3, tt7Var));
                    return;
                }
                return;
            default:
                m1d.P0(d28Var.a, d28Var.H0, d28Var.getContext());
                return;
        }
    }
}
