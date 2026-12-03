package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class pq1 extends i77 {
    public final bw1 f;

    public pq1(bw1 bw1Var, Context context, int i, s87 s87Var) {
        super(context);
        this.f = bw1Var;
        this.a = null;
        if (!s87Var.g4()) {
            s87Var.O4();
        }
        kn4 kn4Var = new kn4(context, null);
        this.c = kn4Var;
        kn4Var.e(wtb.G8, wtb.i6, -1);
        kn4Var.setViewType(13);
        kn4Var.setIsSingleCell(false);
        addView(kn4Var, sye.c(-1.0f, -2));
        ma6 ma6Var = new ma6(context, null);
        this.b = ma6Var;
        ma6Var.setTextSize(1, 14.0f);
        ma6Var.setGravity(19);
        uub.X(ma6Var, wtb.E8, null);
        uub.G(ma6Var, wtb.Xc, null);
        ma6Var.setEllipsize(TextUtils.TruncateAt.END);
        ma6Var.setSingleLine();
        ma6Var.setLines(1);
        ma6Var.setMaxLines(1);
        addView(ma6Var, sye.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        TLRPC.TL_channels_getMessageAuthor tL_channels_getMessageAuthor = new TLRPC.TL_channels_getMessageAuthor();
        tL_channels_getMessageAuthor.channel = yg7.s1(i).h1(-s87.B0(s87Var.k));
        tL_channels_getMessageAuthor.id = s87Var.e1();
        ma6Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(tL_channels_getMessageAuthor, new j32(this, i, (byte) 3));
        setBackground(wtb.Y(wtb.w0(null, wtb.I5, false), 6, 0));
        setEnabled(false);
    }
}
