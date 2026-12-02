package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class pq1 extends j77 {
    public final bw1 f;

    public pq1(bw1 bw1Var, Context context, int i, t87 t87Var) {
        super(context);
        this.f = bw1Var;
        this.a = null;
        if (!t87Var.g4()) {
            t87Var.O4();
        }
        ln4 ln4Var = new ln4(context, null);
        this.c = ln4Var;
        ln4Var.e(xtb.G8, xtb.i6, -1);
        ln4Var.setViewType(13);
        ln4Var.setIsSingleCell(false);
        addView(ln4Var, tye.c(-1.0f, -2));
        na6 na6Var = new na6(context, null);
        this.b = na6Var;
        na6Var.setTextSize(1, 14.0f);
        na6Var.setGravity(19);
        vub.X(na6Var, xtb.E8, null);
        vub.G(na6Var, xtb.Xc, null);
        na6Var.setEllipsize(TextUtils.TruncateAt.END);
        na6Var.setSingleLine();
        na6Var.setLines(1);
        na6Var.setMaxLines(1);
        addView(na6Var, tye.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        TLRPC.TL_channels_getMessageAuthor tL_channels_getMessageAuthor = new TLRPC.TL_channels_getMessageAuthor();
        tL_channels_getMessageAuthor.channel = zg7.s1(i).h1(-t87.B0(t87Var.k));
        tL_channels_getMessageAuthor.id = t87Var.e1();
        na6Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(tL_channels_getMessageAuthor, new j32(this, i, (byte) 3));
        setBackground(xtb.Y(xtb.w0(null, xtb.I5, false), 6, 0));
        setEnabled(false);
    }
}
