package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class qp1 extends r57 {
    public final cv1 f;

    public qp1(cv1 cv1Var, Context context, int i, a77 a77Var) {
        super(context);
        this.f = cv1Var;
        this.a = null;
        if (!a77Var.g4()) {
            a77Var.O4();
        }
        ul4 ul4Var = new ul4(context, null);
        this.c = ul4Var;
        ul4Var.e(xrb.G8, xrb.i6, -1);
        ul4Var.setViewType(13);
        ul4Var.setIsSingleCell(false);
        addView(ul4Var, rwe.c(-1.0f, -2));
        v86 v86Var = new v86(context, null);
        this.b = v86Var;
        v86Var.setTextSize(1, 14.0f);
        v86Var.setGravity(19);
        vsb.X(v86Var, xrb.E8, null);
        vsb.G(v86Var, xrb.Xc, null);
        v86Var.setEllipsize(TextUtils.TruncateAt.END);
        v86Var.setSingleLine();
        v86Var.setLines(1);
        v86Var.setMaxLines(1);
        addView(v86Var, rwe.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        TLRPC.TL_channels_getMessageAuthor tL_channels_getMessageAuthor = new TLRPC.TL_channels_getMessageAuthor();
        tL_channels_getMessageAuthor.channel = ef7.s1(i).h1(-a77.B0(a77Var.k));
        tL_channels_getMessageAuthor.id = a77Var.e1();
        v86Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(tL_channels_getMessageAuthor, new g22(this, i, (byte) 3));
        setBackground(xrb.Y(xrb.w0(null, xrb.I5, false), 6, 0));
        setEnabled(false);
    }
}
