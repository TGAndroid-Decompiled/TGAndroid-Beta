package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class qq1 extends k77 {
    public final cw1 f;

    public qq1(cw1 cw1Var, Context context, int i, u87 u87Var) {
        super(context);
        this.f = cw1Var;
        this.a = null;
        if (!u87Var.h4()) {
            u87Var.P4();
        }
        mn4 mn4Var = new mn4(context, null);
        this.c = mn4Var;
        mn4Var.e(wtb.G8, wtb.i6, -1);
        mn4Var.setViewType(13);
        mn4Var.setIsSingleCell(false);
        addView(mn4Var, sye.c(-1.0f, -2));
        oa6 oa6Var = new oa6(context, null);
        this.b = oa6Var;
        oa6Var.setTextSize(1, 14.0f);
        oa6Var.setGravity(19);
        uub.X(oa6Var, wtb.E8, null);
        uub.G(oa6Var, wtb.Xc, null);
        oa6Var.setEllipsize(TextUtils.TruncateAt.END);
        oa6Var.setSingleLine();
        oa6Var.setLines(1);
        oa6Var.setMaxLines(1);
        addView(oa6Var, sye.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        TLRPC.TL_channels_getMessageAuthor tL_channels_getMessageAuthor = new TLRPC.TL_channels_getMessageAuthor();
        tL_channels_getMessageAuthor.channel = ah7.s1(i).h1(-u87.B0(u87Var.k));
        tL_channels_getMessageAuthor.id = u87Var.f1();
        oa6Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(tL_channels_getMessageAuthor, new k32(this, i, (byte) 3));
        setBackground(wtb.Y(wtb.w0(null, wtb.I5, false), 6, 0));
        setEnabled(false);
    }
}
