package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class cq1 extends p67 {
    public final ov1 f;

    public cq1(ov1 ov1Var, Context context, int i, z77 z77Var) {
        super(context);
        this.f = ov1Var;
        this.a = null;
        if (!z77Var.g4()) {
            z77Var.O4();
        }
        rm4 rm4Var = new rm4(context, null);
        this.c = rm4Var;
        rm4Var.e(etb.G8, etb.i6, -1);
        rm4Var.setViewType(13);
        rm4Var.setIsSingleCell(false);
        addView(rm4Var, vxe.c(-1.0f, -2));
        t96 t96Var = new t96(context, null);
        this.b = t96Var;
        t96Var.setTextSize(1, 14.0f);
        t96Var.setGravity(19);
        cub.X(t96Var, etb.E8, null);
        cub.G(t96Var, etb.Xc, null);
        t96Var.setEllipsize(TextUtils.TruncateAt.END);
        t96Var.setSingleLine();
        t96Var.setLines(1);
        t96Var.setMaxLines(1);
        addView(t96Var, vxe.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        TLRPC.TL_channels_getMessageAuthor tL_channels_getMessageAuthor = new TLRPC.TL_channels_getMessageAuthor();
        tL_channels_getMessageAuthor.channel = fg7.s1(i).h1(-z77.B0(z77Var.k));
        tL_channels_getMessageAuthor.id = z77Var.e1();
        t96Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(tL_channels_getMessageAuthor, new w22(this, i, (byte) 3));
        setBackground(etb.Y(etb.w0(null, etb.I5, false), 6, 0));
        setEnabled(false);
    }
}
