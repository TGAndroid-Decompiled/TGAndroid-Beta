package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class br1 extends p97 {
    public final yv1 f;

    public br1(yv1 yv1Var, Context context, int i, xa7 xa7Var) {
        super(context);
        this.f = yv1Var;
        this.a = null;
        if (!xa7Var.t4()) {
            xa7Var.c5();
        }
        kp4 kp4Var = new kp4(context, null);
        this.c = kp4Var;
        kp4Var.e(aje.A8, aje.c6, -1);
        kp4Var.setViewType(13);
        kp4Var.setIsSingleCell(false);
        addView(kp4Var, nqh.c(-1.0f, -2));
        kd6 kd6Var = new kd6(context, null);
        this.b = kd6Var;
        kd6Var.setTextSize(1, 14.0f);
        kd6Var.setGravity(19);
        cke.X(kd6Var, aje.y8, null);
        cke.G(kd6Var, aje.Rc, null);
        kd6Var.setEllipsize(TextUtils.TruncateAt.END);
        kd6Var.setSingleLine();
        kd6Var.setLines(1);
        kd6Var.setMaxLines(1);
        addView(kd6Var, nqh.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        ?? tLMethod = new TLMethod();
        tLMethod.channel = gj7.w1(i).j1(-xa7.E0(xa7Var.k));
        tLMethod.id = xa7Var.j1();
        kd6Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new i32(this, i, (byte) 3));
        setBackground(aje.W(aje.v0(null, aje.C5, false), 6, 0));
        setEnabled(false);
    }
}
