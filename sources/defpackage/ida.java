package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class ida extends lc9 {
    public final stb c;
    public final List d;
    public final ah7 e;
    public final int f;
    public final TLRPC.Peer h;

    public ida(stb stbVar, List list, ah7 ah7Var, int i, TLRPC.Peer peer) {
        this.c = stbVar;
        this.d = list;
        this.e = ah7Var;
        this.f = i;
        this.h = peer;
    }

    @Override
    public final boolean D(pd9 pd9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.size();
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        long j;
        String str;
        mda mdaVar = (mda) pd9Var.a;
        TLRPC.TL_sendAsPeer tL_sendAsPeer = (TLRPC.TL_sendAsPeer) this.d.get(i);
        TLRPC.Peer peer = tL_sendAsPeer.peer;
        long j2 = peer.channel_id;
        if (j2 != 0) {
            j = -j2;
        } else {
            j = 0;
        }
        if (j == 0) {
            long j3 = peer.user_id;
            if (j3 != 0) {
                j = j3;
            }
        }
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        TLRPC.Peer peer2 = this.h;
        boolean z = true;
        ah7 ah7Var = this.e;
        if (i2 < 0) {
            TLRPC.Chat M0 = ah7Var.M0(Long.valueOf(-j));
            if (M0 != null) {
                if (tL_sendAsPeer.premium_required) {
                    StringBuilder sb = new StringBuilder();
                    String str2 = M0.title;
                    TextView textView = mdaVar.b;
                    sb.append((Object) TextUtils.ellipsize(str2, textView.getPaint(), this.f - pl.M(100.0f), TextUtils.TruncateAt.END));
                    sb.append(" d");
                    SpannableString spannableString = new SpannableString(sb.toString());
                    no2 no2Var = new no2(2131232253, 0);
                    no2Var.n = 1;
                    no2Var.c(pl.M(14.0f));
                    no2Var.a(wtb.C6);
                    spannableString.setSpan(no2Var, spannableString.length() - 1, spannableString.length(), 33);
                    textView.setEllipsize(null);
                    textView.setText(spannableString);
                } else {
                    mdaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                    mdaVar.b.setText(M0.title);
                }
                TextView textView2 = mdaVar.c;
                if (oe2.T(M0) && !M0.megagroup) {
                    str = "Subscribers";
                } else {
                    str = "Members";
                }
                textView2.setText(qf6.G(M0.participants_count, str, new Object[0]));
                mdaVar.a.setAvatar(M0);
            }
            mra mraVar = mdaVar.a;
            if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
                z = false;
            }
            mraVar.a(z, false);
            return;
        }
        TLRPC.User X1 = ah7Var.X1(Long.valueOf(j));
        if (X1 != null) {
            mdaVar.b.setText(mhc.r(X1));
            mdaVar.c.setText(qf6.M0(2131742984, null));
            mdaVar.a.setAvatar(X1);
        }
        mra mraVar2 = mdaVar.a;
        if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
            z = false;
        }
        mraVar2.a(z, false);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        return new pd9(new mda(viewGroup.getContext(), this.c));
    }
}
