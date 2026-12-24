package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_channels_getMessageAuthor;
public final class ss1 extends wg7 {
    public final yx1 f;

    public ss1(yx1 yx1Var, Context context, int i, fi7 fi7Var) {
        super(context);
        this.f = yx1Var;
        this.a = null;
        if (!fi7Var.s4()) {
            fi7Var.b5();
        }
        pt4 pt4Var = new pt4(context, null);
        this.c = pt4Var;
        pt4Var.e(l8c.A8, l8c.c6, -1);
        pt4Var.setViewType(13);
        pt4Var.setIsSingleCell(false);
        addView(pt4Var, mgf.c(-1.0f, -2));
        vj6 vj6Var = new vj6(context, null);
        this.b = vj6Var;
        vj6Var.setTextSize(1, 14.0f);
        vj6Var.setGravity(19);
        n9c.X(vj6Var, l8c.y8, null);
        n9c.G(vj6Var, l8c.Rc, null);
        vj6Var.setEllipsize(TextUtils.TruncateAt.END);
        vj6Var.setSingleLine();
        vj6Var.setLines(1);
        vj6Var.setMaxLines(1);
        addView(vj6Var, mgf.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        TLMethod_channels_getMessageAuthor tLMethod_channels_getMessageAuthor = new TLMethod_channels_getMessageAuthor();
        tLMethod_channels_getMessageAuthor.channel = pq7.v1(i).i1(-fi7.E0(fi7Var.k));
        tLMethod_channels_getMessageAuthor.id = fi7Var.i1();
        vj6Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_channels_getMessageAuthor, new n52(this, i, (byte) 3));
        setBackground(l8c.W(l8c.v0(null, l8c.C5, false), 6, 0));
        setEnabled(false);
    }
}
