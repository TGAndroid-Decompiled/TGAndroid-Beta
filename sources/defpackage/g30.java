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
                dr6 dr6Var = new dr6((Activity) context);
                hxb.X(dr6Var, jwb.Dj, ((p30) callback).H0);
                dr6Var.setTextSize(1, 17.0f);
                dr6Var.setTypeface(am.o());
                dr6Var.setEllipsize(TextUtils.TruncateAt.END);
                dr6Var.setSingleLine(true);
                return dr6Var;
            case 1:
                dr6 dr6Var2 = new dr6((Activity) context);
                p30 p30Var = (p30) callback;
                hxb.X(dr6Var2, jwb.Hj, p30Var.H0);
                dr6Var2.setTextSize(1, 13.0f);
                dr6Var2.setEllipsize(TextUtils.TruncateAt.END);
                dr6Var2.setSingleLine(true);
                dr6Var2.setPadding(am.M(6.0f), 0, am.M(6.0f), am.M(1.0f));
                int i = jwb.i6;
                pg0 Y = jwb.Y(jwb.w0(i, p30Var.H0), am.M(4.0f), am.M(4.0f));
                dxb M = hxb.M(i);
                ewb ewbVar = p30Var.H0;
                dr6Var2.setBackground(Y);
                hxb.j(dr6Var2, Y, null, M, ewbVar);
                dr6Var2.setOnClickListener(new t(this, dr6Var2, (byte) 21));
                return dr6Var2;
            default:
                dr6 dr6Var3 = new dr6(context);
                hxb.X(dr6Var3, jwb.Hj, ((l6a) callback).O);
                dr6Var3.setTextSize(1, 12.0f);
                dr6Var3.setEllipsize(TextUtils.TruncateAt.END);
                dr6Var3.setSingleLine(true);
                dr6Var3.setPadding(am.M(0.0f), 0, am.M(0.0f), am.M(0.0f));
                return dr6Var3;
        }
    }
}
