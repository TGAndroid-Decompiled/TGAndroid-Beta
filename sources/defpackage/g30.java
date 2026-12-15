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
                as6 as6Var = new as6((Activity) context);
                gzb.X(as6Var, eyb.xj, ((p30) callback).H0);
                as6Var.setTextSize(1, 17.0f);
                as6Var.setTypeface(bm.o());
                as6Var.setEllipsize(TextUtils.TruncateAt.END);
                as6Var.setSingleLine(true);
                return as6Var;
            case 1:
                as6 as6Var2 = new as6((Activity) context);
                p30 p30Var = (p30) callback;
                gzb.X(as6Var2, eyb.Bj, p30Var.H0);
                as6Var2.setTextSize(1, 13.0f);
                as6Var2.setEllipsize(TextUtils.TruncateAt.END);
                as6Var2.setSingleLine(true);
                as6Var2.setPadding(bm.M(6.0f), 0, bm.M(6.0f), bm.M(1.0f));
                int i = eyb.c6;
                xv9 V = eyb.V(eyb.u0(i, p30Var.H0), bm.M(4.0f), bm.M(4.0f));
                czb M = gzb.M(i);
                ayb aybVar = p30Var.H0;
                as6Var2.setBackground(V);
                gzb.j(as6Var2, V, null, M, aybVar);
                as6Var2.setOnClickListener(new t(this, as6Var2, (byte) 21));
                return as6Var2;
            default:
                as6 as6Var3 = new as6(context);
                gzb.X(as6Var3, eyb.Bj, ((t7a) callback).O);
                as6Var3.setTextSize(1, 12.0f);
                as6Var3.setEllipsize(TextUtils.TruncateAt.END);
                as6Var3.setSingleLine(true);
                as6Var3.setPadding(bm.M(0.0f), 0, bm.M(0.0f), bm.M(0.0f));
                return as6Var3;
        }
    }
}
