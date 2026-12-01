package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
public final class ox7 implements View.OnClickListener {
    public final byte a;
    public final sx7 b;

    public ox7(sx7 sx7Var, byte b) {
        this.a = b;
        this.b = sx7Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        sx7 sx7Var = this.b;
        switch (b) {
            case 0:
                TextView textView = sx7Var.q1;
                hx5 I = hx5.I(sx7Var.c, sx7Var.H0, textView);
                int[] iArr = sx7.v1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    if (i2 == sx7Var.t1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new yh7(sx7Var, i2, (byte) 4), ue6.G(i2 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                sx7Var.w0(textView, I, true);
                return;
            case 1:
                sx7 sx7Var2 = this.b;
                o51 o51Var = sx7Var2.r1;
                if (o51Var.e0 && !o51Var.R) {
                    if (fg7.s1(sx7Var2.a).x2()) {
                        i5.b(sx7Var2.a);
                        return;
                    }
                    gl.u1(sx7Var2.n1);
                    long j = sx7Var2.s1;
                    int i3 = sx7Var2.t1;
                    o51Var.setLoading(true);
                    int i4 = sx7Var2.a;
                    String str = sx7Var2.h1.slug;
                    qx7 qx7Var = new qx7(sx7Var2, j, i3, (byte) 0);
                    HashMap hashMap = zw7.a;
                    kca.B(i4);
                    long D = kca.D();
                    ui7 a0 = ui7.a0(i4);
                    a0.a.c(new kd2(a0, D, str, j, i3, qx7Var));
                    return;
                }
                return;
            default:
                zvc.N0(sx7Var.a, sx7Var.H0, sx7Var.getContext());
                return;
        }
    }
}
