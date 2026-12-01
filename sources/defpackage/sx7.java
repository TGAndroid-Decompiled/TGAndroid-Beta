package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.HashMap;
public final class sx7 implements View.OnClickListener {
    public final byte a;
    public final wx7 b;

    public sx7(wx7 wx7Var, byte b) {
        this.a = b;
        this.b = wx7Var;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        wx7 wx7Var = this.b;
        switch (b) {
            case 0:
                TextView textView = wx7Var.q1;
                hx5 I = hx5.I(wx7Var.c, wx7Var.H0, textView);
                int[] iArr = wx7.v1;
                for (int i = 0; i < 6; i++) {
                    int i2 = iArr[i];
                    if (i2 == wx7Var.t1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    I.h(new xh7(wx7Var, i2, (byte) 4), ue6.G(i2 / 3600, "GiftOfferHours", new Object[0]), z);
                }
                I.Y(5);
                wx7Var.w0(textView, I, true);
                return;
            case 1:
                wx7 wx7Var2 = this.b;
                o51 o51Var = wx7Var2.r1;
                if (o51Var.e0 && !o51Var.R) {
                    if (fg7.s1(wx7Var2.a).x2()) {
                        i5.b(wx7Var2.a);
                        return;
                    }
                    gl.u1(wx7Var2.n1);
                    long j = wx7Var2.s1;
                    int i3 = wx7Var2.t1;
                    o51Var.setLoading(true);
                    int i4 = wx7Var2.a;
                    String str = wx7Var2.h1.slug;
                    ux7 ux7Var = new ux7(wx7Var2, j, i3, (byte) 0);
                    HashMap hashMap = dx7.a;
                    oca.B(i4);
                    long D = oca.D();
                    vi7 a0 = vi7.a0(i4);
                    a0.a.c(new kd2(a0, D, str, j, i3, ux7Var));
                    return;
                }
                return;
            default:
                dwc.O0(wx7Var.a, wx7Var.H0, wx7Var.getContext());
                return;
        }
    }
}
