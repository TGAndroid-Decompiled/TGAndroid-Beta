package defpackage;

import android.content.Context;
import android.text.TextUtils;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class ar1 extends e97 {
    public final kw1 f;

    public ar1(kw1 kw1Var, Context context, int i, pa7 pa7Var) {
        super(context);
        this.f = kw1Var;
        this.a = null;
        if (!pa7Var.h4()) {
            pa7Var.P4();
        }
        bo4 bo4Var = new bo4(context, null);
        this.c = bo4Var;
        bo4Var.e(nwb.G8, nwb.i6, -1);
        bo4Var.setViewType(13);
        bo4Var.setIsSingleCell(false);
        addView(bo4Var, k1f.c(-1.0f, -2));
        ic6 ic6Var = new ic6(context, null);
        this.b = ic6Var;
        ic6Var.setTextSize(1, 14.0f);
        ic6Var.setGravity(19);
        lxb.X(ic6Var, nwb.E8, null);
        lxb.G(ic6Var, nwb.Xc, null);
        ic6Var.setEllipsize(TextUtils.TruncateAt.END);
        ic6Var.setSingleLine();
        ic6Var.setLines(1);
        ic6Var.setMaxLines(1);
        addView(ic6Var, k1f.d(-1, -2.0f, 19, 12.0f, 0.0f, 12.0f, 0.0f));
        TLRPC.TL_channels_getMessageAuthor tL_channels_getMessageAuthor = new TLRPC.TL_channels_getMessageAuthor();
        tL_channels_getMessageAuthor.channel = xi7.s1(i).h1(-pa7.B0(pa7Var.k));
        tL_channels_getMessageAuthor.id = pa7Var.f1();
        ic6Var.setAlpha(0.0f);
        ConnectionsManager.getInstance(i).sendRequest(tL_channels_getMessageAuthor, new s32(this, i, (byte) 3));
        setBackground(nwb.Y(nwb.x0(null, nwb.I5, false), 6, 0));
        setEnabled(false);
    }
}
