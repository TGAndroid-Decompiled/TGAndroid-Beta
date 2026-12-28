package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
public final class f28 implements View.OnClickListener {
    public final byte a;
    public final i28 b;

    public f28(i28 i28Var, byte b) {
        this.a = b;
        this.b = i28Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        i28 i28Var = this.b;
        switch (b) {
            case 0:
                TextView textView = i28Var.t1;
                g16 I = g16.I(i28Var.c, i28Var.K0, textView);
                int[] iArr = i28.y1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    if (i2 == i28Var.w1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new sk7(i28Var, i2, (byte) 7), ki6.G(i2 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                i28Var.x0(textView, I, true);
                return;
            case 1:
                i28 i28Var2 = this.b;
                v61 v61Var = i28Var2.u1;
                if (v61Var.h0 && !v61Var.U) {
                    if (gj7.w1(i28Var2.a).B2()) {
                        jog.b(i28Var2.a);
                        return;
                    }
                    nm.x1(i28Var2.q1);
                    long j = i28Var2.v1;
                    int i3 = i28Var2.w1;
                    v61Var.setLoading(true);
                    int i4 = i28Var2.a;
                    String str = i28Var2.k1.slug;
                    wt7 wt7Var = new wt7(i28Var2, j, i3, (byte) 1);
                    HashMap hashMap = l18.a;
                    vfa.B(i4);
                    long D = vfa.D();
                    xl7 b0 = xl7.b0(i4);
                    b0.a.b(new be2(b0, D, str, j, i3, wt7Var));
                    return;
                }
                return;
            default:
                cof.Y0(i28Var.a, i28Var.K0, i28Var.getContext());
                return;
        }
    }
}
