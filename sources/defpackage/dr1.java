package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class dr1 extends va7 {
    public final yv1 f;

    public dr1(yv1 yv1Var, Context context, int i, dc7 dc7Var) {
        super(context);
        this.f = yv1Var;
        this.a = null;
        if (!dc7Var.u4()) {
            dc7Var.d5();
        }
        lp4 lp4Var = new lp4(context, null);
        this.c = lp4Var;
        lp4Var.e(yle.A8, yle.c6, -1);
        lp4Var.setViewType(13);
        lp4Var.setIsSingleCell(false);
        addView(lp4Var, euh.c(-1.0f, -2));
        od6 od6Var = new od6(context, null);
        this.b = od6Var;
        od6Var.setTextSize(1, 14.0f);
        od6Var.setGravity(19);
        ane.X(od6Var, yle.y8, null);
        ane.G(od6Var, yle.Rc, null);
        od6Var.setEllipsize(TextUtils.TruncateAt.END);
        od6Var.setSingleLine();
        od6Var.setLines(1);
        od6Var.setMaxLines(1);
        addView(od6Var, euh.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        ?? tLMethod = new TLMethod();
        tLMethod.channel = mk7.w1(i).j1(-dc7.E0(dc7Var.k));
        tLMethod.id = dc7Var.j1();
        od6Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new j32(this, i, (byte) 3));
        setBackground(yle.W(yle.v0(null, yle.C5, false), 6, 0));
        setEnabled(false);
    }
}
