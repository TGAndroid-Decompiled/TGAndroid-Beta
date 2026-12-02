package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class tca extends tb9 {
    public final atb c;
    public final List d;
    public final fg7 e;
    public final int f;
    public final TLRPC.Peer h;

    public tca(atb atbVar, List list, fg7 fg7Var, int i, TLRPC.Peer peer) {
        this.c = atbVar;
        this.d = list;
        this.e = fg7Var;
        this.f = i;
        this.h = peer;
    }

    @Override
    public final boolean D(zc9 zc9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.size();
    }

    @Override
    public final void t(zc9 zc9Var, int i) {
        long j;
        String str;
        xca xcaVar = (xca) zc9Var.a;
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
                    TextView textView = xcaVar.b;
                    sb.append((Object) TextUtils.ellipsize(str2, textView.getPaint(), this.f - gl.M(100.0f), TextUtils.TruncateAt.END));
                    sb.append(" d");
                    SpannableString spannableString = new SpannableString(sb.toString());
                    zn2 zn2Var = new zn2(2131232253, 0);
                    zn2Var.n = 1;
                    zn2Var.c(gl.M(14.0f));
                    zn2Var.a(etb.C6);
                    spannableString.setSpan(zn2Var, spannableString.length() - 1, spannableString.length(), 33);
                    textView.setEllipsize(null);
                    textView.setText(spannableString);
                } else {
                    xcaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                    xcaVar.b.setText(M0.title);
                }
                TextView textView2 = xcaVar.c;
                if (ae2.T(M0) && !M0.megagroup) {
                    str = "Subscribers";
                } else {
                    str = "Members";
                }
                textView2.setText(ue6.G(M0.participants_count, str, new Object[0]));
                xcaVar.a.setAvatar(M0);
            }
            wqa wqaVar = xcaVar.a;
            if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
                z = false;
            }
            wqaVar.a(z, false);
            return;
        }
        TLRPC.User X1 = fg7Var.X1(Long.valueOf(j));
        if (X1 != null) {
            xcaVar.b.setText(rgc.r(X1));
            xcaVar.c.setText(ue6.M0(2131742988, null));
            xcaVar.a.setAvatar(X1);
        }
        wqa wqaVar2 = xcaVar.a;
        if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
            z = false;
        }
        wqaVar2.a(z, false);
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        return new zc9(new xca(viewGroup.getContext(), this.c));
    }
}
