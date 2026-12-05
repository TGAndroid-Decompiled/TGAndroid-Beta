package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class pq1 extends u77 {
    public final bw1 f;

    public pq1(bw1 bw1Var, Context context, int i, e97 e97Var) {
        super(context);
        this.f = bw1Var;
        this.a = null;
        if (!e97Var.h4()) {
            e97Var.P4();
        }
        vn4 vn4Var = new vn4(context, null);
        this.c = vn4Var;
        vn4Var.e(lvb.G8, lvb.i6, -1);
        vn4Var.setViewType(13);
        vn4Var.setIsSingleCell(false);
        addView(vn4Var, j0f.c(-1.0f, -2));
        ya6 ya6Var = new ya6(context, null);
        this.b = ya6Var;
        ya6Var.setTextSize(1, 14.0f);
        ya6Var.setGravity(19);
        jwb.X(ya6Var, lvb.E8, null);
        jwb.G(ya6Var, lvb.Xc, null);
        ya6Var.setEllipsize(TextUtils.TruncateAt.END);
        ya6Var.setSingleLine();
        ya6Var.setLines(1);
        ya6Var.setMaxLines(1);
        addView(ya6Var, j0f.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        TLRPC.TL_channels_getMessageAuthor tL_channels_getMessageAuthor = new TLRPC.TL_channels_getMessageAuthor();
        tL_channels_getMessageAuthor.channel = kh7.s1(i).h1(-e97.B0(e97Var.k));
        tL_channels_getMessageAuthor.id = e97Var.f1();
        ya6Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(tL_channels_getMessageAuthor, new j32(this, i, (byte) 3));
        setBackground(lvb.Y(lvb.w0(null, lvb.I5, false), 6, 0));
        setEnabled(false);
    }
}
