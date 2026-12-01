package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class pca extends pb9 {
    public final vsb c;
    public final List d;
    public final fg7 e;
    public final int f;
    public final TLRPC.Peer h;

    public pca(vsb vsbVar, List list, fg7 fg7Var, int i, TLRPC.Peer peer) {
        this.c = vsbVar;
        this.d = list;
        this.e = fg7Var;
        this.f = i;
        this.h = peer;
    }

    @Override
    public final boolean D(vc9 vc9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.size();
    }

    @Override
    public final void t(vc9 vc9Var, int i) {
        long j;
        String str;
        tca tcaVar = (tca) vc9Var.a;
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
        fg7 fg7Var = this.e;
        if (i2 < 0) {
            TLRPC.Chat M0 = fg7Var.M0(Long.valueOf(-j));
            if (M0 != null) {
                if (tL_sendAsPeer.premium_required) {
                    StringBuilder sb = new StringBuilder();
                    String str2 = M0.title;
                    TextView textView = tcaVar.b;
                    sb.append((Object) TextUtils.ellipsize(str2, textView.getPaint(), this.f - gl.M(100.0f), TextUtils.TruncateAt.END));
                    sb.append(" d");
                    SpannableString spannableString = new SpannableString(sb.toString());
                    zn2 zn2Var = new zn2(2131232253, 0);
                    zn2Var.n = 1;
                    zn2Var.c(gl.M(14.0f));
                    zn2Var.a(zsb.C6);
                    spannableString.setSpan(zn2Var, spannableString.length() - 1, spannableString.length(), 33);
                    textView.setEllipsize(null);
                    textView.setText(spannableString);
                } else {
                    tcaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                    tcaVar.b.setText(M0.title);
                }
                TextView textView2 = tcaVar.c;
                if (ae2.T(M0) && !M0.megagroup) {
                    str = "Subscribers";
                } else {
                    str = "Members";
                }
                textView2.setText(ue6.G(M0.participants_count, str, new Object[0]));
                tcaVar.a.setAvatar(M0);
            }
            sqa sqaVar = tcaVar.a;
            if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
                z = false;
            }
            sqaVar.a(z, false);
            return;
        }
        TLRPC.User X1 = fg7Var.X1(Long.valueOf(j));
        if (X1 != null) {
            tcaVar.b.setText(lgc.r(X1));
            tcaVar.c.setText(ue6.M0(2131742993, null));
            tcaVar.a.setAvatar(X1);
        }
        sqa sqaVar2 = tcaVar.a;
        if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
            z = false;
        }
        sqaVar2.a(z, false);
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        return new vc9(new tca(viewGroup.getContext(), this.c));
    }
}
