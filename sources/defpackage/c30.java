package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
public final class c30 extends f30 {
    public final byte E;
    public final Context F;
    public final KeyEvent.Callback G;

    public c30(KeyEvent.Callback callback, Context context, Context context2, byte b) {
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
                xp6 xp6Var = new xp6((Activity) context);
                qwb.X(xp6Var, svb.Dj, ((l30) callback).H0);
                xp6Var.setTextSize(1, 17.0f);
                xp6Var.setTypeface(ul.o());
                xp6Var.setEllipsize(TextUtils.TruncateAt.END);
                xp6Var.setSingleLine(true);
                return xp6Var;
            case 1:
                xp6 xp6Var2 = new xp6((Activity) context);
                l30 l30Var = (l30) callback;
                qwb.X(xp6Var2, svb.Hj, l30Var.H0);
                xp6Var2.setTextSize(1, 13.0f);
                xp6Var2.setEllipsize(TextUtils.TruncateAt.END);
                xp6Var2.setSingleLine(true);
                xp6Var2.setPadding(ul.M(6.0f), 0, ul.M(6.0f), ul.M(1.0f));
                int i = svb.i6;
                kg0 Y = svb.Y(svb.w0(i, l30Var.H0), ul.M(4.0f), ul.M(4.0f));
                mwb M = qwb.M(i);
                nvb nvbVar = l30Var.H0;
                xp6Var2.setBackground(Y);
                qwb.j(xp6Var2, Y, null, M, nvbVar);
                xp6Var2.setOnClickListener(new t(this, xp6Var2, (byte) 21));
                return xp6Var2;
            default:
                xp6 xp6Var3 = new xp6(context);
                qwb.X(xp6Var3, svb.Hj, ((x5a) callback).O);
                xp6Var3.setTextSize(1, 12.0f);
                xp6Var3.setEllipsize(TextUtils.TruncateAt.END);
                xp6Var3.setSingleLine(true);
                xp6Var3.setPadding(ul.M(0.0f), 0, ul.M(0.0f), ul.M(0.0f));
                return xp6Var3;
        }
    }
}
