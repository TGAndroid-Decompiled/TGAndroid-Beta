package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class cq1 extends q67 {
    public final ov1 f;

    public cq1(ov1 ov1Var, Context context, int i, a87 a87Var) {
        super(context);
        this.f = ov1Var;
        this.a = null;
        if (!a87Var.g4()) {
            a87Var.O4();
        }
        sm4 sm4Var = new sm4(context, null);
        this.c = sm4Var;
        sm4Var.e(ctb.G8, ctb.i6, -1);
        sm4Var.setViewType(13);
        sm4Var.setIsSingleCell(false);
        addView(sm4Var, uxe.c(-1.0f, -2));
        t96 t96Var = new t96(context, null);
        this.b = t96Var;
        t96Var.setTextSize(1, 14.0f);
        t96Var.setGravity(19);
        aub.X(t96Var, ctb.E8, null);
        aub.G(t96Var, ctb.Xc, null);
        t96Var.setEllipsize(TextUtils.TruncateAt.END);
        t96Var.setSingleLine();
        t96Var.setLines(1);
        t96Var.setMaxLines(1);
        addView(t96Var, uxe.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        TLRPC.TL_channels_getMessageAuthor tL_channels_getMessageAuthor = new TLRPC.TL_channels_getMessageAuthor();
        tL_channels_getMessageAuthor.channel = fg7.s1(i).h1(-a87.B0(a87Var.k));
        tL_channels_getMessageAuthor.id = a87Var.e1();
        t96Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(tL_channels_getMessageAuthor, new w22(this, i, (byte) 3));
        setBackground(ctb.Y(ctb.w0(null, ctb.I5, false), 6, 0));
        setEnabled(false);
    }
}
