package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class afa extends be9 {
    public final nvb c;
    public final List d;
    public final qh7 e;
    public final int f;
    public final TLRPC.Peer h;

    public afa(nvb nvbVar, List list, qh7 qh7Var, int i, TLRPC.Peer peer) {
        this.c = nvbVar;
        this.d = list;
        this.e = qh7Var;
        this.f = i;
        this.h = peer;
    }

    @Override
    public final boolean D(ef9 ef9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.size();
    }

    @Override
    public final void t(ef9 ef9Var, int i) {
        long j;
        String str;
        efa efaVar = (efa) ef9Var.a;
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
        qh7 qh7Var = this.e;
        if (i2 < 0) {
            TLRPC.Chat M0 = qh7Var.M0(Long.valueOf(-j));
            if (M0 != null) {
                if (tL_sendAsPeer.premium_required) {
                    StringBuilder sb = new StringBuilder();
                    String str2 = M0.title;
                    TextView textView = efaVar.b;
                    sb.append((Object) TextUtils.ellipsize(str2, textView.getPaint(), this.f - ul.M(100.0f), TextUtils.TruncateAt.END));
                    sb.append(" d");
                    SpannableString spannableString = new SpannableString(sb.toString());
                    ro2 ro2Var = new ro2(2131232253, 0);
                    ro2Var.n = 1;
                    ro2Var.c(ul.M(14.0f));
                    ro2Var.a(svb.C6);
                    spannableString.setSpan(ro2Var, spannableString.length() - 1, spannableString.length(), 33);
                    textView.setEllipsize(null);
                    textView.setText(spannableString);
                } else {
                    efaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                    efaVar.b.setText(M0.title);
                }
                TextView textView2 = efaVar.c;
                if (se2.T(M0) && !M0.megagroup) {
                    str = "Subscribers";
                } else {
                    str = "Members";
                }
                textView2.setText(fg6.G(M0.participants_count, str, new Object[0]));
                efaVar.a.setAvatar(M0);
            }
            lta ltaVar = efaVar.a;
            if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
                z = false;
            }
            ltaVar.a(z, false);
            return;
        }
        TLRPC.User X1 = qh7Var.X1(Long.valueOf(j));
        if (X1 != null) {
            efaVar.b.setText(ijc.r(X1));
            efaVar.c.setText(fg6.M0(2131742943, null));
            efaVar.a.setAvatar(X1);
        }
        lta ltaVar2 = efaVar.a;
        if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
            z = false;
        }
        ltaVar2.a(z, false);
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        return new ef9(new efa(viewGroup.getContext(), this.c));
    }
}
