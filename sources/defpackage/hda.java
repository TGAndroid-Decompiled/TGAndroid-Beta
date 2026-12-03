package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class hda extends kc9 {
    public final rtb c;
    public final List d;
    public final yg7 e;
    public final int f;
    public final TLRPC.Peer h;

    public hda(rtb rtbVar, List list, yg7 yg7Var, int i, TLRPC.Peer peer) {
        this.c = rtbVar;
        this.d = list;
        this.e = yg7Var;
        this.f = i;
        this.h = peer;
    }

    @Override
    public final boolean D(od9 od9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.size();
    }

    @Override
    public final void t(od9 od9Var, int i) {
        long j;
        String str;
        lda ldaVar = (lda) od9Var.a;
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
        yg7 yg7Var = this.e;
        if (i2 < 0) {
            TLRPC.Chat M0 = yg7Var.M0(Long.valueOf(-j));
            if (M0 != null) {
                if (tL_sendAsPeer.premium_required) {
                    StringBuilder sb = new StringBuilder();
                    String str2 = M0.title;
                    TextView textView = ldaVar.b;
                    sb.append((Object) TextUtils.ellipsize(str2, textView.getPaint(), this.f - ol.M(100.0f), TextUtils.TruncateAt.END));
                    sb.append(" d");
                    SpannableString spannableString = new SpannableString(sb.toString());
                    mo2 mo2Var = new mo2(2131232253, 0);
                    mo2Var.n = 1;
                    mo2Var.c(ol.M(14.0f));
                    mo2Var.a(wtb.C6);
                    spannableString.setSpan(mo2Var, spannableString.length() - 1, spannableString.length(), 33);
                    textView.setEllipsize(null);
                    textView.setText(spannableString);
                } else {
                    ldaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                    ldaVar.b.setText(M0.title);
                }
                TextView textView2 = ldaVar.c;
                if (ne2.T(M0) && !M0.megagroup) {
                    str = "Subscribers";
                } else {
                    str = "Members";
                }
                textView2.setText(of6.G(M0.participants_count, str, new Object[0]));
                ldaVar.a.setAvatar(M0);
            }
            lra lraVar = ldaVar.a;
            if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
                z = false;
            }
            lraVar.a(z, false);
            return;
        }
        TLRPC.User X1 = yg7Var.X1(Long.valueOf(j));
        if (X1 != null) {
            ldaVar.b.setText(lhc.r(X1));
            ldaVar.c.setText(of6.M0(2131742987, null));
            ldaVar.a.setAvatar(X1);
        }
        lra lraVar2 = ldaVar.a;
        if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
            z = false;
        }
        lraVar2.a(z, false);
    }

    @Override
    public final od9 x(ViewGroup viewGroup, int i) {
        return new od9(new lda(viewGroup.getContext(), this.c));
    }
}
