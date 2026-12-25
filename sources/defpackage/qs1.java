package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_channels_getMessageAuthor;
public final class qs1 extends hg7 {
    public final wx1 f;

    public qs1(wx1 wx1Var, Context context, int i, qh7 qh7Var) {
        super(context);
        this.f = wx1Var;
        this.a = null;
        if (!qh7Var.s4()) {
            qh7Var.b5();
        }
        nt4 nt4Var = new nt4(context, null);
        this.c = nt4Var;
        nt4Var.e(d7c.A8, d7c.c6, -1);
        nt4Var.setViewType(13);
        nt4Var.setIsSingleCell(false);
        addView(nt4Var, eff.c(-1.0f, -2));
        tj6 tj6Var = new tj6(context, null);
        this.b = tj6Var;
        tj6Var.setTextSize(1, 14.0f);
        tj6Var.setGravity(19);
        f8c.X(tj6Var, d7c.y8, null);
        f8c.G(tj6Var, d7c.Rc, null);
        tj6Var.setEllipsize(TextUtils.TruncateAt.END);
        tj6Var.setSingleLine();
        tj6Var.setLines(1);
        tj6Var.setMaxLines(1);
        addView(tj6Var, eff.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        TLMethod_channels_getMessageAuthor tLMethod_channels_getMessageAuthor = new TLMethod_channels_getMessageAuthor();
        tLMethod_channels_getMessageAuthor.channel = cq7.w1(i).j1(-qh7.E0(qh7Var.k));
        tLMethod_channels_getMessageAuthor.id = qh7Var.i1();
        tj6Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_channels_getMessageAuthor, new l52(this, i, (byte) 3));
        setBackground(d7c.W(d7c.v0(null, d7c.C5, false), 6, 0));
        setEnabled(false);
    }
}
