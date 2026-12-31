package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
public final class oz7 implements View.OnClickListener {
    public final byte a;
    public final qz7 b;

    public oz7(qz7 qz7Var, byte b) {
        this.a = b;
        this.b = qz7Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        qz7 qz7Var = this.b;
        switch (b) {
            case 0:
                TextView textView = qz7Var.t1;
                wx5 I = wx5.I(qz7Var.c, qz7Var.K0, textView);
                int[] iArr = qz7.y1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    if (i2 == qz7Var.w1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new uh7(qz7Var, i2, (byte) 7), rf6.G(i2 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                qz7Var.w0(textView, I, true);
                return;
            case 1:
                qz7 qz7Var2 = this.b;
                k61 k61Var = qz7Var2.u1;
                if (k61Var.h0 && !k61Var.U) {
                    if (gg7.w1(qz7Var2.a).B2()) {
                        rzg.b(qz7Var2.a);
                        return;
                    }
                    pm.x1(qz7Var2.q1);
                    long j = qz7Var2.v1;
                    int i3 = qz7Var2.w1;
                    k61Var.setLoading(true);
                    int i4 = qz7Var2.a;
                    String str = qz7Var2.k1.slug;
                    uq7 uq7Var = new uq7(qz7Var2, j, i3, (byte) 1);
                    HashMap hashMap = uy7.a;
                    hba.B(i4);
                    long D = hba.D();
                    wi7 c0 = wi7.c0(i4);
                    c0.a.b(new sc2(c0, D, str, j, i3, uq7Var));
                    return;
                }
                return;
            default:
                wzf.Y0(qz7Var.a, qz7Var.K0, qz7Var.getContext());
                return;
        }
    }
}
