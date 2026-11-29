package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class oq1 extends j57 {
    public final zv1 f;

    public oq1(zv1 zv1Var, Context context, int i, s67 s67Var) {
        super(context);
        this.f = zv1Var;
        this.a = null;
        if (!s67Var.g4()) {
            s67Var.O4();
        }
        xl4 xl4Var = new xl4(context, null);
        this.c = xl4Var;
        xl4Var.e(brb.G8, brb.i6, -1);
        xl4Var.setViewType(13);
        xl4Var.setIsSingleCell(false);
        addView(xl4Var, dve.c(-1.0f, -2));
        n86 n86Var = new n86(context, null);
        this.b = n86Var;
        n86Var.setTextSize(1, 14.0f);
        n86Var.setGravity(19);
        asb.X(n86Var, brb.E8, null);
        asb.G(n86Var, brb.Xc, null);
        n86Var.setEllipsize(TextUtils.TruncateAt.END);
        n86Var.setSingleLine();
        n86Var.setLines(1);
        n86Var.setMaxLines(1);
        addView(n86Var, dve.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        TLRPC.TL_channels_getMessageAuthor tL_channels_getMessageAuthor = new TLRPC.TL_channels_getMessageAuthor();
        tL_channels_getMessageAuthor.channel = ye7.t1(i).i1(-s67.B0(s67Var.k));
        tL_channels_getMessageAuthor.id = s67Var.e1();
        n86Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(tL_channels_getMessageAuthor, new c32(this, i, (byte) 3));
        setBackground(brb.Y(brb.w0(null, brb.I5, false), 6, 0));
        setEnabled(false);
    }
}
