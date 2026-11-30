package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
public final class nw7 implements View.OnClickListener {
    public final byte a;
    public final rw7 b;

    public nw7(rw7 rw7Var, byte b) {
        this.a = b;
        this.b = rw7Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        rw7 rw7Var = this.b;
        switch (b) {
            case 0:
                TextView textView = rw7Var.u1;
                jw5 I = jw5.I(rw7Var.c, rw7Var.J0, textView);
                int[] iArr = rw7.z1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    if (i2 == rw7Var.x1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new yg7(rw7Var, i2, (byte) 4), xd6.G(i2 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                rw7Var.C0(textView, I, true);
                return;
            case 1:
                rw7 rw7Var2 = this.b;
                d51 d51Var = rw7Var2.v1;
                if (d51Var.e0 && !d51Var.R) {
                    if (ef7.s1(rw7Var2.a).x2()) {
                        i5.b(rw7Var2.a);
                        return;
                    }
                    hl.u1(rw7Var2.r1);
                    long j = rw7Var2.w1;
                    int i3 = rw7Var2.x1;
                    d51Var.setLoading(true);
                    int i4 = rw7Var2.a;
                    String str = rw7Var2.l1.slug;
                    pw7 pw7Var = new pw7(rw7Var2, j, i3, (byte) 0);
                    HashMap hashMap = yv7.a;
                    kba.B(i4);
                    long D = kba.D();
                    uh7 a0 = uh7.a0(i4);
                    a0.a.c(new rc2(a0, D, str, j, i3, pw7Var));
                    return;
                }
                return;
            default:
                zuc.N0(rw7Var.a, rw7Var.J0, rw7Var.getContext());
                return;
        }
    }
}
