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
                cs6 cs6Var = new cs6((Activity) context);
                izb.X(cs6Var, gyb.xj, ((p30) callback).H0);
                cs6Var.setTextSize(1, 17.0f);
                cs6Var.setTypeface(bm.o());
                cs6Var.setEllipsize(TextUtils.TruncateAt.END);
                cs6Var.setSingleLine(true);
                return cs6Var;
            case 1:
                cs6 cs6Var2 = new cs6((Activity) context);
                p30 p30Var = (p30) callback;
                izb.X(cs6Var2, gyb.Bj, p30Var.H0);
                cs6Var2.setTextSize(1, 13.0f);
                cs6Var2.setEllipsize(TextUtils.TruncateAt.END);
                cs6Var2.setSingleLine(true);
                cs6Var2.setPadding(bm.M(6.0f), 0, bm.M(6.0f), bm.M(1.0f));
                int i = gyb.c6;
                zv9 V = gyb.V(gyb.u0(i, p30Var.H0), bm.M(4.0f), bm.M(4.0f));
                ezb M = izb.M(i);
                cyb cybVar = p30Var.H0;
                cs6Var2.setBackground(V);
                izb.j(cs6Var2, V, null, M, cybVar);
                cs6Var2.setOnClickListener(new t(this, cs6Var2, (byte) 21));
                return cs6Var2;
            default:
                cs6 cs6Var3 = new cs6(context);
                izb.X(cs6Var3, gyb.Bj, ((v7a) callback).O);
                cs6Var3.setTextSize(1, 12.0f);
                cs6Var3.setEllipsize(TextUtils.TruncateAt.END);
                cs6Var3.setSingleLine(true);
                cs6Var3.setPadding(bm.M(0.0f), 0, bm.M(0.0f), bm.M(0.0f));
                return cs6Var3;
        }
    }
}
