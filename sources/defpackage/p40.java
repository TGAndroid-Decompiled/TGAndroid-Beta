package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
public final class p40 extends s40 {
    public final byte H;
    public final Context I;
    public final KeyEvent.Callback J;

    public p40(KeyEvent.Callback callback, Context context, Context context2, byte b) {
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
                zy6 zy6Var = new zy6((Activity) context);
                qsd.X(zy6Var, ord.xj, ((y40) callback).K0);
                zy6Var.setTextSize(1, 17.0f);
                zy6Var.setTypeface(an.o());
                zy6Var.setEllipsize(TextUtils.TruncateAt.END);
                zy6Var.setSingleLine(true);
                return zy6Var;
            case 1:
                zy6 zy6Var2 = new zy6((Activity) context);
                y40 y40Var = (y40) callback;
                qsd.X(zy6Var2, ord.Bj, y40Var.K0);
                zy6Var2.setTextSize(1, 13.0f);
                zy6Var2.setEllipsize(TextUtils.TruncateAt.END);
                zy6Var2.setSingleLine(true);
                zy6Var2.setPadding(an.M(6.0f), 0, an.M(6.0f), an.M(1.0f));
                int i = ord.c6;
                e4a W = ord.W(ord.u0(i, y40Var.K0), an.M(4.0f), an.M(4.0f));
                msd M = qsd.M(i);
                krd krdVar = y40Var.K0;
                zy6Var2.setBackground(W);
                qsd.j(zy6Var2, W, null, M, krdVar);
                zy6Var2.setOnClickListener(new s(this, zy6Var2, (byte) 21));
                return zy6Var2;
            default:
                zy6 zy6Var3 = new zy6(context);
                qsd.X(zy6Var3, ord.Bj, ((vga) callback).R);
                zy6Var3.setTextSize(1, 12.0f);
                zy6Var3.setEllipsize(TextUtils.TruncateAt.END);
                zy6Var3.setSingleLine(true);
                zy6Var3.setPadding(an.M(0.0f), 0, an.M(0.0f), an.M(0.0f));
                return zy6Var3;
        }
    }
}
