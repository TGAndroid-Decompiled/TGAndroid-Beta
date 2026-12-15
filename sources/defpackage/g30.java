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
                xr6 xr6Var = new xr6((Activity) context);
                xyb.X(xr6Var, vxb.xj, ((p30) callback).H0);
                xr6Var.setTextSize(1, 17.0f);
                xr6Var.setTypeface(bm.o());
                xr6Var.setEllipsize(TextUtils.TruncateAt.END);
                xr6Var.setSingleLine(true);
                return xr6Var;
            case 1:
                xr6 xr6Var2 = new xr6((Activity) context);
                p30 p30Var = (p30) callback;
                xyb.X(xr6Var2, vxb.Bj, p30Var.H0);
                xr6Var2.setTextSize(1, 13.0f);
                xr6Var2.setEllipsize(TextUtils.TruncateAt.END);
                xr6Var2.setSingleLine(true);
                xr6Var2.setPadding(bm.M(6.0f), 0, bm.M(6.0f), bm.M(1.0f));
                int i = vxb.c6;
                tv9 V = vxb.V(vxb.u0(i, p30Var.H0), bm.M(4.0f), bm.M(4.0f));
                tyb M = xyb.M(i);
                rxb rxbVar = p30Var.H0;
                xr6Var2.setBackground(V);
                xyb.j(xr6Var2, V, null, M, rxbVar);
                xr6Var2.setOnClickListener(new t(this, xr6Var2, (byte) 21));
                return xr6Var2;
            default:
                xr6 xr6Var3 = new xr6(context);
                xyb.X(xr6Var3, vxb.Bj, ((p7a) callback).O);
                xr6Var3.setTextSize(1, 12.0f);
                xr6Var3.setEllipsize(TextUtils.TruncateAt.END);
                xr6Var3.setSingleLine(true);
                xr6Var3.setPadding(bm.M(0.0f), 0, bm.M(0.0f), bm.M(0.0f));
                return xr6Var3;
        }
    }
}
