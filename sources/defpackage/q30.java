package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.TextView;
public final class q30 extends t30 {
    public final byte H;
    public final Context I;
    public final KeyEvent.Callback J;

    public q30(KeyEvent.Callback callback, Context context, Context context2, byte b) {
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
                wx6 wx6Var = new wx6((Activity) context);
                m7c.X(wx6Var, j6c.xj, ((z30) callback).K0);
                wx6Var.setTextSize(1, 17.0f);
                wx6Var.setTypeface(cm.o());
                wx6Var.setEllipsize(TextUtils.TruncateAt.END);
                wx6Var.setSingleLine(true);
                return wx6Var;
            case 1:
                wx6 wx6Var2 = new wx6((Activity) context);
                z30 z30Var = (z30) callback;
                m7c.X(wx6Var2, j6c.Bj, z30Var.K0);
                wx6Var2.setTextSize(1, 13.0f);
                wx6Var2.setEllipsize(TextUtils.TruncateAt.END);
                wx6Var2.setSingleLine(true);
                wx6Var2.setPadding(cm.M(6.0f), 0, cm.M(6.0f), cm.M(1.0f));
                int i = j6c.c6;
                w2a V = j6c.V(j6c.u0(i, z30Var.K0), cm.M(4.0f), cm.M(4.0f));
                i7c M = m7c.M(i);
                f6c f6cVar = z30Var.K0;
                wx6Var2.setBackground(V);
                m7c.j(wx6Var2, V, null, M, f6cVar);
                wx6Var2.setOnClickListener(new s(this, wx6Var2, (byte) 21));
                return wx6Var2;
            default:
                wx6 wx6Var3 = new wx6(context);
                m7c.X(wx6Var3, j6c.Bj, ((nfa) callback).R);
                wx6Var3.setTextSize(1, 12.0f);
                wx6Var3.setEllipsize(TextUtils.TruncateAt.END);
                wx6Var3.setSingleLine(true);
                wx6Var3.setPadding(cm.M(0.0f), 0, cm.M(0.0f), cm.M(0.0f));
                return wx6Var3;
        }
    }
}
