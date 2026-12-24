package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
public final class g30 extends j30 {
    public final byte E;
    public final Context F;
    public final KeyEvent.Callback G;

    public g30(KeyEvent.Callback callback, Context context, Context context2, byte b) {
        super(context);
        this.E = b;
        this.G = callback;
        this.F = context2;
    }

    @Override
    public final TextView a() {
        byte b = this.E;
        KeyEvent.Callback callback = this.G;
        Context context = this.F;
        switch (b) {
            case 0:
                et6 et6Var = new et6((Activity) context);
                r1c.X(et6Var, p0c.xj, ((p30) callback).H0);
                et6Var.setTextSize(1, 17.0f);
                et6Var.setTypeface(bm.o());
                et6Var.setEllipsize(TextUtils.TruncateAt.END);
                et6Var.setSingleLine(true);
                return et6Var;
            case 1:
                et6 et6Var2 = new et6((Activity) context);
                p30 p30Var = (p30) callback;
                r1c.X(et6Var2, p0c.Bj, p30Var.H0);
                et6Var2.setTextSize(1, 13.0f);
                et6Var2.setEllipsize(TextUtils.TruncateAt.END);
                et6Var2.setSingleLine(true);
                et6Var2.setPadding(bm.M(6.0f), 0, bm.M(6.0f), bm.M(1.0f));
                int i = p0c.c6;
                tx9 W = p0c.W(p0c.u0(i, p30Var.H0), bm.M(4.0f), bm.M(4.0f));
                n1c M = r1c.M(i);
                k0c k0cVar = p30Var.H0;
                et6Var2.setBackground(W);
                r1c.j(et6Var2, W, null, M, k0cVar);
                et6Var2.setOnClickListener(new t(this, et6Var2, (byte) 21));
                return et6Var2;
            default:
                et6 et6Var3 = new et6(context);
                r1c.X(et6Var3, p0c.Bj, ((q9a) callback).O);
                et6Var3.setTextSize(1, 12.0f);
                et6Var3.setEllipsize(TextUtils.TruncateAt.END);
                et6Var3.setSingleLine(true);
                et6Var3.setPadding(bm.M(0.0f), 0, bm.M(0.0f), bm.M(0.0f));
                return et6Var3;
        }
    }
}
