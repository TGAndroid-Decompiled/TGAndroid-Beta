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
                ry6 ry6Var = new ry6((Activity) context);
                f8c.X(ry6Var, d7c.xj, ((a50) callback).K0);
                ry6Var.setTextSize(1, 17.0f);
                ry6Var.setTypeface(cn.o());
                ry6Var.setEllipsize(TextUtils.TruncateAt.END);
                ry6Var.setSingleLine(true);
                return ry6Var;
            case 1:
                ry6 ry6Var2 = new ry6((Activity) context);
                a50 a50Var = (a50) callback;
                f8c.X(ry6Var2, d7c.Bj, a50Var.K0);
                ry6Var2.setTextSize(1, 13.0f);
                ry6Var2.setEllipsize(TextUtils.TruncateAt.END);
                ry6Var2.setSingleLine(true);
                ry6Var2.setPadding(cn.M(6.0f), 0, cn.M(6.0f), cn.M(1.0f));
                int i = d7c.c6;
                k3a W = d7c.W(d7c.u0(i, a50Var.K0), cn.M(4.0f), cn.M(4.0f));
                b8c M = f8c.M(i);
                z6c z6cVar = a50Var.K0;
                ry6Var2.setBackground(W);
                f8c.j(ry6Var2, W, null, M, z6cVar);
                ry6Var2.setOnClickListener(new s(this, ry6Var2, (byte) 21));
                return ry6Var2;
            default:
                ry6 ry6Var3 = new ry6(context);
                f8c.X(ry6Var3, d7c.Bj, ((dga) callback).R);
                ry6Var3.setTextSize(1, 12.0f);
                ry6Var3.setEllipsize(TextUtils.TruncateAt.END);
                ry6Var3.setSingleLine(true);
                ry6Var3.setPadding(cn.M(0.0f), 0, cn.M(0.0f), cn.M(0.0f));
                return ry6Var3;
        }
    }
}
