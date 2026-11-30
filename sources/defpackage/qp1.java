package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class qp1 extends p47 {
    public final cv1 f;

    public qp1(cv1 cv1Var, Context context, int i, y57 y57Var) {
        super(context);
        this.f = cv1Var;
        this.a = null;
        if (!y57Var.g4()) {
            y57Var.O4();
        }
        pl4 pl4Var = new pl4(context, null);
        this.c = pl4Var;
        pl4Var.e(pqb.G8, pqb.i6, -1);
        pl4Var.setViewType(13);
        pl4Var.setIsSingleCell(false);
        addView(pl4Var, que.c(-1.0f, -2));
        s76 s76Var = new s76(context, null);
        this.b = s76Var;
        s76Var.setTextSize(1, 14.0f);
        s76Var.setGravity(19);
        nrb.X(s76Var, pqb.E8, null);
        nrb.G(s76Var, pqb.Xc, null);
        s76Var.setEllipsize(TextUtils.TruncateAt.END);
        s76Var.setSingleLine();
        s76Var.setLines(1);
        s76Var.setMaxLines(1);
        addView(s76Var, que.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        TLRPC.TL_channels_getMessageAuthor tL_channels_getMessageAuthor = new TLRPC.TL_channels_getMessageAuthor();
        tL_channels_getMessageAuthor.channel = ce7.s1(i).h1(-y57.B0(y57Var.k));
        tL_channels_getMessageAuthor.id = y57Var.e1();
        s76Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(tL_channels_getMessageAuthor, new g22(this, i, (byte) 3));
        setBackground(pqb.Y(pqb.w0(null, pqb.I5, false), 6, 0));
        setEnabled(false);
    }
}
