package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class vq1 extends a87 {
    public final gw1 f;

    public vq1(gw1 gw1Var, Context context, int i, k97 k97Var) {
        super(context);
        this.f = gw1Var;
        this.a = null;
        if (!k97Var.h4()) {
            k97Var.P4();
        }
        wn4 wn4Var = new wn4(context, null);
        this.c = wn4Var;
        wn4Var.e(svb.G8, svb.i6, -1);
        wn4Var.setViewType(13);
        wn4Var.setIsSingleCell(false);
        addView(wn4Var, n0f.c(-1.0f, -2));
        db6 db6Var = new db6(context, null);
        this.b = db6Var;
        db6Var.setTextSize(1, 14.0f);
        db6Var.setGravity(19);
        qwb.X(db6Var, svb.E8, null);
        qwb.G(db6Var, svb.Xc, null);
        db6Var.setEllipsize(TextUtils.TruncateAt.END);
        db6Var.setSingleLine();
        db6Var.setLines(1);
        db6Var.setMaxLines(1);
        addView(db6Var, n0f.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        TLRPC.TL_channels_getMessageAuthor tL_channels_getMessageAuthor = new TLRPC.TL_channels_getMessageAuthor();
        tL_channels_getMessageAuthor.channel = qh7.s1(i).h1(-k97.B0(k97Var.k));
        tL_channels_getMessageAuthor.id = k97Var.f1();
        db6Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(tL_channels_getMessageAuthor, new o32(this, i, (byte) 3));
        setBackground(svb.Y(svb.x0(null, svb.I5, false), 6, 0));
        setEnabled(false);
    }
}
