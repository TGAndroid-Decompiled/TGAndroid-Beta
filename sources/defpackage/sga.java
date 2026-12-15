package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class sga extends zf9 {
    public final rxb c;
    public final List d;
    public final ij7 e;
    public final int f;
    public final TLRPC.Peer h;

    public sga(rxb rxbVar, List list, ij7 ij7Var, int i, TLRPC.Peer peer) {
        this.c = rxbVar;
        this.d = list;
        this.e = ij7Var;
        this.f = i;
        this.h = peer;
    }

    @Override
    public final boolean D(bh9 bh9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.size();
    }

    @Override
    public final void t(bh9 bh9Var, int i) {
        long j;
        String str;
        wga wgaVar = (wga) bh9Var.a;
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
        ij7 ij7Var = this.e;
        if (i2 < 0) {
            TLRPC.Chat M0 = ij7Var.M0(Long.valueOf(-j));
            if (M0 != null) {
                if (tL_sendAsPeer.premium_required) {
                    StringBuilder sb = new StringBuilder();
                    String str2 = M0.title;
                    TextView textView = wgaVar.b;
                    sb.append((Object) TextUtils.ellipsize(str2, textView.getPaint(), this.f - bm.M(100.0f), TextUtils.TruncateAt.END));
                    sb.append(" d");
                    SpannableString spannableString = new SpannableString(sb.toString());
                    ip2 ip2Var = new ip2(2131232255, 0);
                    ip2Var.n = 1;
                    ip2Var.c(bm.M(14.0f));
                    ip2Var.a(vxb.w6);
                    spannableString.setSpan(ip2Var, spannableString.length() - 1, spannableString.length(), 33);
                    textView.setEllipsize(null);
                    textView.setText(spannableString);
                } else {
                    wgaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                    wgaVar.b.setText(M0.title);
                }
                TextView textView2 = wgaVar.c;
                if (bf2.T(M0) && !M0.megagroup) {
                    str = "Subscribers";
                } else {
                    str = "Members";
                }
                textView2.setText(fi6.G(M0.participants_count, str, new Object[0]));
                wgaVar.a.setAvatar(M0);
            }
            jva jvaVar = wgaVar.a;
            if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
                z = false;
            }
            jvaVar.a(z, false);
            return;
        }
        TLRPC.User X1 = ij7Var.X1(Long.valueOf(j));
        if (X1 != null) {
            wgaVar.b.setText(klc.r(X1));
            wgaVar.c.setText(fi6.M0(2131742903, null));
            wgaVar.a.setAvatar(X1);
        }
        jva jvaVar2 = wgaVar.a;
        if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
            z = false;
        }
        jvaVar2.a(z, false);
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        return new bh9(new wga(viewGroup.getContext(), this.c));
    }
}
