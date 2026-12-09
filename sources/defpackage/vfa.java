package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class vfa extends gf9 {
    public final iwb c;
    public final List d;
    public final xi7 e;
    public final int f;
    public final TLRPC.Peer h;

    public vfa(iwb iwbVar, List list, xi7 xi7Var, int i, TLRPC.Peer peer) {
        this.c = iwbVar;
        this.d = list;
        this.e = xi7Var;
        this.f = i;
        this.h = peer;
    }

    @Override
    public final boolean D(ig9 ig9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.size();
    }

    @Override
    public final void t(ig9 ig9Var, int i) {
        long j;
        String str;
        zfa zfaVar = (zfa) ig9Var.a;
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
        xi7 xi7Var = this.e;
        if (i2 < 0) {
            TLRPC.Chat M0 = xi7Var.M0(Long.valueOf(-j));
            if (M0 != null) {
                if (tL_sendAsPeer.premium_required) {
                    StringBuilder sb = new StringBuilder();
                    String str2 = M0.title;
                    TextView textView = zfaVar.b;
                    sb.append((Object) TextUtils.ellipsize(str2, textView.getPaint(), this.f - bm.M(100.0f), TextUtils.TruncateAt.END));
                    sb.append(" d");
                    SpannableString spannableString = new SpannableString(sb.toString());
                    wo2 wo2Var = new wo2(2131232255, 0);
                    wo2Var.n = 1;
                    wo2Var.c(bm.M(14.0f));
                    wo2Var.a(nwb.C6);
                    spannableString.setSpan(wo2Var, spannableString.length() - 1, spannableString.length(), 33);
                    textView.setEllipsize(null);
                    textView.setText(spannableString);
                } else {
                    zfaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                    zfaVar.b.setText(M0.title);
                }
                TextView textView2 = zfaVar.c;
                if (we2.T(M0) && !M0.megagroup) {
                    str = "Subscribers";
                } else {
                    str = "Members";
                }
                textView2.setText(kh6.G(M0.participants_count, str, new Object[0]));
                zfaVar.a.setAvatar(M0);
            }
            iua iuaVar = zfaVar.a;
            if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
                z = false;
            }
            iuaVar.a(z, false);
            return;
        }
        TLRPC.User X1 = xi7Var.X1(Long.valueOf(j));
        if (X1 != null) {
            zfaVar.b.setText(bkc.r(X1));
            zfaVar.c.setText(kh6.M0(2131742934, null));
            zfaVar.a.setAvatar(X1);
        }
        iua iuaVar2 = zfaVar.a;
        if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
            z = false;
        }
        iuaVar2.a(z, false);
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        return new ig9(new zfa(viewGroup.getContext(), this.c));
    }
}
