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
                zr6 zr6Var = new zr6((Activity) context);
                ezb.X(zr6Var, cyb.xj, ((p30) callback).H0);
                zr6Var.setTextSize(1, 17.0f);
                zr6Var.setTypeface(bm.o());
                zr6Var.setEllipsize(TextUtils.TruncateAt.END);
                zr6Var.setSingleLine(true);
                return zr6Var;
            case 1:
                zr6 zr6Var2 = new zr6((Activity) context);
                p30 p30Var = (p30) callback;
                ezb.X(zr6Var2, cyb.Bj, p30Var.H0);
                zr6Var2.setTextSize(1, 13.0f);
                zr6Var2.setEllipsize(TextUtils.TruncateAt.END);
                zr6Var2.setSingleLine(true);
                zr6Var2.setPadding(bm.M(6.0f), 0, bm.M(6.0f), bm.M(1.0f));
                int i = cyb.c6;
                wv9 V = cyb.V(cyb.u0(i, p30Var.H0), bm.M(4.0f), bm.M(4.0f));
                azb M = ezb.M(i);
                yxb yxbVar = p30Var.H0;
                zr6Var2.setBackground(V);
                ezb.j(zr6Var2, V, null, M, yxbVar);
                zr6Var2.setOnClickListener(new t(this, zr6Var2, (byte) 21));
                return zr6Var2;
            default:
                zr6 zr6Var3 = new zr6(context);
                ezb.X(zr6Var3, cyb.Bj, ((s7a) callback).O);
                zr6Var3.setTextSize(1, 12.0f);
                zr6Var3.setEllipsize(TextUtils.TruncateAt.END);
                zr6Var3.setSingleLine(true);
                zr6Var3.setPadding(bm.M(0.0f), 0, bm.M(0.0f), bm.M(0.0f));
                return zr6Var3;
        }
    }
}
