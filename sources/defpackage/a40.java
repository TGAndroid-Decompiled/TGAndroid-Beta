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
                it6 it6Var = new it6(activity);
                ane.X(it6Var, yle.xj, j40Var.K0);
                it6Var.setTextSize(1, 17.0f);
                it6Var.setTypeface(nm.o());
                it6Var.setEllipsize(TextUtils.TruncateAt.END);
                it6Var.setSingleLine(true);
                return it6Var;
            default:
                it6 it6Var2 = new it6(activity);
                ane.X(it6Var2, yle.Bj, j40Var.K0);
                it6Var2.setTextSize(1, 13.0f);
                it6Var2.setEllipsize(TextUtils.TruncateAt.END);
                it6Var2.setSingleLine(true);
                it6Var2.setPadding(nm.M(6.0f), 0, nm.M(6.0f), nm.M(1.0f));
                int i = yle.c6;
                qw9 W = yle.W(yle.u0(i, j40Var.K0), nm.M(4.0f), nm.M(4.0f));
                wme M = ane.M(i);
                ule uleVar = j40Var.K0;
                it6Var2.setBackground(W);
                ane.j(it6Var2, W, null, M, uleVar);
                it6Var2.setOnClickListener(new s(this, it6Var2, (byte) 21));
                return it6Var2;
        }
    }
}
