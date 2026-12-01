package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
public final class rx7 implements View.OnClickListener {
    public final byte a;
    public final vx7 b;

    public rx7(vx7 vx7Var, byte b) {
        this.a = b;
        this.b = vx7Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        vx7 vx7Var = this.b;
        switch (b) {
            case 0:
                TextView textView = vx7Var.q1;
                ix5 I = ix5.I(vx7Var.c, vx7Var.H0, textView);
                int[] iArr = vx7.v1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    if (i2 == vx7Var.t1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new zh7(vx7Var, i2, (byte) 4), ve6.G(i2 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                vx7Var.w0(textView, I, true);
                return;
            case 1:
                vx7 vx7Var2 = this.b;
                o51 o51Var = vx7Var2.r1;
                if (o51Var.e0 && !o51Var.R) {
                    if (fg7.s1(vx7Var2.a).x2()) {
                        i5.b(vx7Var2.a);
                        return;
                    }
                    gl.u1(vx7Var2.n1);
                    long j = vx7Var2.s1;
                    int i3 = vx7Var2.t1;
                    o51Var.setLoading(true);
                    int i4 = vx7Var2.a;
                    String str = vx7Var2.h1.slug;
                    tx7 tx7Var = new tx7(vx7Var2, j, i3, (byte) 0);
                    HashMap hashMap = cx7.a;
                    nca.B(i4);
                    long D = nca.D();
                    vi7 a0 = vi7.a0(i4);
                    a0.a.c(new kd2(a0, D, str, j, i3, tx7Var));
                    return;
                }
                return;
            default:
                cwc.N0(vx7Var.a, vx7Var.H0, vx7Var.getContext());
                return;
        }
    }
}
