package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class nfa extends xe9 {
    public final ewb c;
    public final List d;
    public final li7 e;
    public final int f;
    public final TLRPC.Peer h;

    public nfa(ewb ewbVar, List list, li7 li7Var, int i, TLRPC.Peer peer) {
        this.c = ewbVar;
        this.d = list;
        this.e = li7Var;
        this.f = i;
        this.h = peer;
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.size();
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        long j;
        String str;
        rfa rfaVar = (rfa) zf9Var.a;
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
        li7 li7Var = this.e;
        if (i2 < 0) {
            TLRPC.Chat M0 = li7Var.M0(Long.valueOf(-j));
            if (M0 != null) {
                if (tL_sendAsPeer.premium_required) {
                    StringBuilder sb = new StringBuilder();
                    String str2 = M0.title;
                    TextView textView = rfaVar.b;
                    sb.append((Object) TextUtils.ellipsize(str2, textView.getPaint(), this.f - am.M(100.0f), TextUtils.TruncateAt.END));
                    sb.append(" d");
                    SpannableString spannableString = new SpannableString(sb.toString());
                    wo2 wo2Var = new wo2(2131232255, 0);
                    wo2Var.n = 1;
                    wo2Var.c(am.M(14.0f));
                    wo2Var.a(jwb.C6);
                    spannableString.setSpan(wo2Var, spannableString.length() - 1, spannableString.length(), 33);
                    textView.setEllipsize(null);
                    textView.setText(spannableString);
                } else {
                    rfaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                    rfaVar.b.setText(M0.title);
                }
                TextView textView2 = rfaVar.c;
                if (ve2.T(M0) && !M0.megagroup) {
                    str = "Subscribers";
                } else {
                    str = "Members";
                }
                textView2.setText(jh6.G(M0.participants_count, str, new Object[0]));
                rfaVar.a.setAvatar(M0);
            }
            bua buaVar = rfaVar.a;
            if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
                z = false;
            }
            buaVar.a(z, false);
            return;
        }
        TLRPC.User X1 = li7Var.X1(Long.valueOf(j));
        if (X1 != null) {
            rfaVar.b.setText(rjc.r(X1));
            rfaVar.c.setText(jh6.M0(2131742920, null));
            rfaVar.a.setAvatar(X1);
        }
        bua buaVar2 = rfaVar.a;
        if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
            z = false;
        }
        buaVar2.a(z, false);
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        return new zf9(new rfa(viewGroup.getContext(), this.c));
    }
}
