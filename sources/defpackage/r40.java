package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
public final class r40 extends u40 {
    public final byte H;
    public final Context I;
    public final KeyEvent.Callback J;

    public r40(KeyEvent.Callback callback, Context context, Context context2, byte b) {
        super(context);
        this.H = b;
        this.J = callback;
        this.I = context2;
    }

    @Override
    public final TextView a() {
        byte b = this.H;
        KeyEvent.Callback callback = this.J;
        Context context = this.I;
        switch (b) {
            case 0:
                gz6 gz6Var = new gz6((Activity) context);
                n9c.X(gz6Var, l8c.xj, ((a50) callback).K0);
                gz6Var.setTextSize(1, 17.0f);
                gz6Var.setTypeface(cn.o());
                gz6Var.setEllipsize(TextUtils.TruncateAt.END);
                gz6Var.setSingleLine(true);
                return gz6Var;
            case 1:
                gz6 gz6Var2 = new gz6((Activity) context);
                a50 a50Var = (a50) callback;
                n9c.X(gz6Var2, l8c.Bj, a50Var.K0);
                gz6Var2.setTextSize(1, 13.0f);
                gz6Var2.setEllipsize(TextUtils.TruncateAt.END);
                gz6Var2.setSingleLine(true);
                gz6Var2.setPadding(cn.M(6.0f), 0, cn.M(6.0f), cn.M(1.0f));
                int i = l8c.c6;
                l4a W = l8c.W(l8c.u0(i, a50Var.K0), cn.M(4.0f), cn.M(4.0f));
                j9c M = n9c.M(i);
                h8c h8cVar = a50Var.K0;
                gz6Var2.setBackground(W);
                n9c.j(gz6Var2, W, null, M, h8cVar);
                gz6Var2.setOnClickListener(new s(this, gz6Var2, (byte) 21));
                return gz6Var2;
            default:
                gz6 gz6Var3 = new gz6(context);
                n9c.X(gz6Var3, l8c.Bj, ((dha) callback).R);
                gz6Var3.setTextSize(1, 12.0f);
                gz6Var3.setEllipsize(TextUtils.TruncateAt.END);
                gz6Var3.setSingleLine(true);
                gz6Var3.setPadding(cn.M(0.0f), 0, cn.M(0.0f), cn.M(0.0f));
                return gz6Var3;
        }
    }
}
