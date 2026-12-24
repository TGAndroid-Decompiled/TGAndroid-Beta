package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_channels_getMessageAuthor;
public final class uq1 extends va7 {
    public final zv1 f;

    public uq1(zv1 zv1Var, Context context, int i, fc7 fc7Var) {
        super(context);
        this.f = zv1Var;
        this.a = null;
        if (!fc7Var.q4()) {
            fc7Var.Z4();
        }
        po4 po4Var = new po4(context, null);
        this.c = po4Var;
        po4Var.e(p0c.A8, p0c.c6, -1);
        po4Var.setViewType(13);
        po4Var.setIsSingleCell(false);
        addView(po4Var, n6f.c(-1.0f, -2));
        ud6 ud6Var = new ud6(context, null);
        this.b = ud6Var;
        ud6Var.setTextSize(1, 14.0f);
        ud6Var.setGravity(19);
        r1c.X(ud6Var, p0c.y8, null);
        r1c.G(ud6Var, p0c.Rc, null);
        ud6Var.setEllipsize(TextUtils.TruncateAt.END);
        ud6Var.setSingleLine();
        ud6Var.setLines(1);
        ud6Var.setMaxLines(1);
        addView(ud6Var, n6f.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        TLMethod_channels_getMessageAuthor tLMethod_channels_getMessageAuthor = new TLMethod_channels_getMessageAuthor();
        tLMethod_channels_getMessageAuthor.channel = pk7.u1(i).h1(-fc7.E0(fc7Var.k));
        tLMethod_channels_getMessageAuthor.id = fc7Var.i1();
        ud6Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_channels_getMessageAuthor, new h32(this, i, (byte) 3));
        setBackground(p0c.W(p0c.v0(null, p0c.C5, false), 6, 0));
        setEnabled(false);
    }
}
