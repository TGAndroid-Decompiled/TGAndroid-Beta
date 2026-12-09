package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
public final class h30 extends k30 {
    public final byte E;
    public final Context F;
    public final KeyEvent.Callback G;

    public h30(KeyEvent.Callback callback, Context context, Context context2, byte b) {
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
                er6 er6Var = new er6((Activity) context);
                lxb.X(er6Var, nwb.Dj, ((q30) callback).H0);
                er6Var.setTextSize(1, 17.0f);
                er6Var.setTypeface(bm.o());
                er6Var.setEllipsize(TextUtils.TruncateAt.END);
                er6Var.setSingleLine(true);
                return er6Var;
            case 1:
                er6 er6Var2 = new er6((Activity) context);
                q30 q30Var = (q30) callback;
                lxb.X(er6Var2, nwb.Hj, q30Var.H0);
                er6Var2.setTextSize(1, 13.0f);
                er6Var2.setEllipsize(TextUtils.TruncateAt.END);
                er6Var2.setSingleLine(true);
                er6Var2.setPadding(bm.M(6.0f), 0, bm.M(6.0f), bm.M(1.0f));
                int i = nwb.i6;
                pg0 Y = nwb.Y(nwb.w0(i, q30Var.H0), bm.M(4.0f), bm.M(4.0f));
                hxb M = lxb.M(i);
                iwb iwbVar = q30Var.H0;
                er6Var2.setBackground(Y);
                lxb.j(er6Var2, Y, null, M, iwbVar);
                er6Var2.setOnClickListener(new t(this, er6Var2, (byte) 21));
                return er6Var2;
            default:
                er6 er6Var3 = new er6(context);
                lxb.X(er6Var3, nwb.Hj, ((r6a) callback).O);
                er6Var3.setTextSize(1, 12.0f);
                er6Var3.setEllipsize(TextUtils.TruncateAt.END);
                er6Var3.setSingleLine(true);
                er6Var3.setPadding(bm.M(0.0f), 0, bm.M(0.0f), bm.M(0.0f));
                return er6Var3;
        }
    }
}
