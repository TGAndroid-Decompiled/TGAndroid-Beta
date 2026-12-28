package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
public final class a40 extends d40 {
    public final byte H;
    public final Activity I;
    public final j40 J;

    public a40(j40 j40Var, Activity activity, Activity activity2, byte b) {
        super(activity);
        this.H = b;
        this.J = j40Var;
        this.I = activity2;
    }

    @Override
    public final TextView a() {
        byte b = this.H;
        j40 j40Var = this.J;
        Activity activity = this.I;
        switch (b) {
            case 0:
                bs6 bs6Var = new bs6(activity);
                cke.X(bs6Var, aje.xj, j40Var.K0);
                bs6Var.setTextSize(1, 17.0f);
                bs6Var.setTypeface(nm.o());
                bs6Var.setEllipsize(TextUtils.TruncateAt.END);
                bs6Var.setSingleLine(true);
                return bs6Var;
            default:
                bs6 bs6Var2 = new bs6(activity);
                cke.X(bs6Var2, aje.Bj, j40Var.K0);
                bs6Var2.setTextSize(1, 13.0f);
                bs6Var2.setEllipsize(TextUtils.TruncateAt.END);
                bs6Var2.setSingleLine(true);
                bs6Var2.setPadding(nm.M(6.0f), 0, nm.M(6.0f), nm.M(1.0f));
                int i = aje.c6;
                wu9 W = aje.W(aje.u0(i, j40Var.K0), nm.M(4.0f), nm.M(4.0f));
                yje M = cke.M(i);
                wie wieVar = j40Var.K0;
                bs6Var2.setBackground(W);
                cke.j(bs6Var2, W, null, M, wieVar);
                bs6Var2.setOnClickListener(new s(this, bs6Var2, (byte) 21));
                return bs6Var2;
        }
    }
}
