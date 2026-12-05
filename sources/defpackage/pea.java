package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class pea extends sd9 {
    public final hvb c;
    public final List d;
    public final kh7 e;
    public final int f;
    public final TLRPC.Peer h;

    public pea(hvb hvbVar, List list, kh7 kh7Var, int i, TLRPC.Peer peer) {
        this.c = hvbVar;
        this.d = list;
        this.e = kh7Var;
        this.f = i;
        this.h = peer;
    }

    @Override
    public final boolean D(ue9 ue9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.size();
    }

    @Override
    public final void t(ue9 ue9Var, int i) {
        long j;
        String str;
        tea teaVar = (tea) ue9Var.a;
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
        kh7 kh7Var = this.e;
        if (i2 < 0) {
            TLRPC.Chat M0 = kh7Var.M0(Long.valueOf(-j));
            if (M0 != null) {
                if (tL_sendAsPeer.premium_required) {
                    StringBuilder sb = new StringBuilder();
                    String str2 = M0.title;
                    TextView textView = teaVar.b;
                    sb.append((Object) TextUtils.ellipsize(str2, textView.getPaint(), this.f - pl.M(100.0f), TextUtils.TruncateAt.END));
                    sb.append(" d");
                    SpannableString spannableString = new SpannableString(sb.toString());
                    no2 no2Var = new no2(2131232253, 0);
                    no2Var.n = 1;
                    no2Var.c(pl.M(14.0f));
                    no2Var.a(lvb.C6);
                    spannableString.setSpan(no2Var, spannableString.length() - 1, spannableString.length(), 33);
                    textView.setEllipsize(null);
                    textView.setText(spannableString);
                } else {
                    teaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                    teaVar.b.setText(M0.title);
                }
                TextView textView2 = teaVar.c;
                if (ne2.T(M0) && !M0.megagroup) {
                    str = "Subscribers";
                } else {
                    str = "Members";
                }
                textView2.setText(ag6.G(M0.participants_count, str, new Object[0]));
                teaVar.a.setAvatar(M0);
            }
            ysa ysaVar = teaVar.a;
            if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
                z = false;
            }
            ysaVar.a(z, false);
            return;
        }
        TLRPC.User X1 = kh7Var.X1(Long.valueOf(j));
        if (X1 != null) {
            teaVar.b.setText(bjc.r(X1));
            teaVar.c.setText(ag6.M0(2131742942, null));
            teaVar.a.setAvatar(X1);
        }
        ysa ysaVar2 = teaVar.a;
        if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
            z = false;
        }
        ysaVar2.a(z, false);
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        return new ue9(new tea(viewGroup.getContext(), this.c));
    }
}
