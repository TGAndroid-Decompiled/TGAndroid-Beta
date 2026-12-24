package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class jqa extends to9 {
    public final h8c c;
    public final List d;
    public final pq7 e;
    public final int f;
    public final TLRPC.Peer h;

    public jqa(h8c h8cVar, List list, pq7 pq7Var, int i, TLRPC.Peer peer) {
        this.c = h8cVar;
        this.d = list;
        this.e = pq7Var;
        this.f = i;
        this.h = peer;
    }

    @Override
    public final boolean D(vp9 vp9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.size();
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        long j;
        String str;
        nqa nqaVar = (nqa) vp9Var.a;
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
        pq7 pq7Var = this.e;
        if (i2 < 0) {
            TLRPC.Chat N0 = pq7Var.N0(Long.valueOf(-j));
            if (N0 != null) {
                if (tL_sendAsPeer.premium_required) {
                    StringBuilder sb = new StringBuilder();
                    String str2 = N0.title;
                    TextView textView = nqaVar.b;
                    sb.append((Object) TextUtils.ellipsize(str2, textView.getPaint(), this.f - cn.M(100.0f), TextUtils.TruncateAt.END));
                    sb.append(" d");
                    SpannableString spannableString = new SpannableString(sb.toString());
                    pr2 pr2Var = new pr2(2131232260, 0);
                    pr2Var.n = 1;
                    pr2Var.c(cn.M(14.0f));
                    pr2Var.a(l8c.w6);
                    spannableString.setSpan(pr2Var, spannableString.length() - 1, spannableString.length(), 33);
                    textView.setEllipsize(null);
                    textView.setText(spannableString);
                } else {
                    nqaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                    nqaVar.b.setText(N0.title);
                }
                TextView textView2 = nqaVar.c;
                if (hh2.T(N0) && !N0.megagroup) {
                    str = "Subscribers";
                } else {
                    str = "Members";
                }
                textView2.setText(xo6.G(N0.participants_count, str, new Object[0]));
                nqaVar.a.setAvatar(N0);
            }
            g5b g5bVar = nqaVar.a;
            if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
                z = false;
            }
            g5bVar.a(z, false);
            return;
        }
        TLRPC.User a2 = pq7Var.a2(Long.valueOf(j));
        if (a2 != null) {
            nqaVar.b.setText(uwc.r(a2));
            nqaVar.c.setText(xo6.M0(2131742791, null));
            nqaVar.a.setAvatar(a2);
        }
        g5b g5bVar2 = nqaVar.a;
        if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
            z = false;
        }
        g5bVar2.a(z, false);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        return new vp9(new nqa(viewGroup.getContext(), this.c));
    }
}
