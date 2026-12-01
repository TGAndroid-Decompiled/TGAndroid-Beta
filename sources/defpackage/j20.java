package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
public final class j20 extends m20 {
    public final byte E;
    public final Context F;
    public final KeyEvent.Callback G;

    public j20(KeyEvent.Callback callback, Context context, Context context2, byte b) {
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
                mo6 mo6Var = new mo6((Activity) context);
                xtb.X(mo6Var, zsb.Fj, ((s20) callback).H0);
                mo6Var.setTextSize(1, 17.0f);
                mo6Var.setTypeface(gl.o());
                mo6Var.setEllipsize(TextUtils.TruncateAt.END);
                mo6Var.setSingleLine(true);
                return mo6Var;
            case 1:
                mo6 mo6Var2 = new mo6((Activity) context);
                s20 s20Var = (s20) callback;
                xtb.X(mo6Var2, zsb.Jj, s20Var.H0);
                mo6Var2.setTextSize(1, 13.0f);
                mo6Var2.setEllipsize(TextUtils.TruncateAt.END);
                mo6Var2.setSingleLine(true);
                mo6Var2.setPadding(gl.M(6.0f), 0, gl.M(6.0f), gl.M(1.0f));
                int i = zsb.i6;
                rf0 Y = zsb.Y(zsb.v0(i, s20Var.H0), gl.M(4.0f), gl.M(4.0f));
                ttb M = xtb.M(i);
                vsb vsbVar = s20Var.H0;
                mo6Var2.setBackground(Y);
                xtb.j(mo6Var2, Y, null, M, vsbVar);
                mo6Var2.setOnClickListener(new t(this, mo6Var2, (byte) 21));
                return mo6Var2;
            default:
                mo6 mo6Var3 = new mo6(context);
                xtb.X(mo6Var3, zsb.Jj, ((l3a) callback).O);
                mo6Var3.setTextSize(1, 12.0f);
                mo6Var3.setEllipsize(TextUtils.TruncateAt.END);
                mo6Var3.setSingleLine(true);
                mo6Var3.setPadding(gl.M(0.0f), 0, gl.M(0.0f), gl.M(0.0f));
                return mo6Var3;
        }
    }
}
