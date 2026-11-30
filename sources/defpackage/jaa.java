package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class jaa extends k99 {
    public final kqb c;
    public final List d;
    public final ce7 e;
    public final int f;
    public final TLRPC.Peer h;

    public jaa(kqb kqbVar, List list, ce7 ce7Var, int i, TLRPC.Peer peer) {
        this.c = kqbVar;
        this.d = list;
        this.e = ce7Var;
        this.f = i;
        this.h = peer;
    }

    @Override
    public final boolean D(na9 na9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.size();
    }

    @Override
    public final void t(na9 na9Var, int i) {
        long j;
        String str;
        naa naaVar = (naa) na9Var.a;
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
        ce7 ce7Var = this.e;
        if (i2 < 0) {
            TLRPC.Chat M0 = ce7Var.M0(Long.valueOf(-j));
            if (M0 != null) {
                if (tL_sendAsPeer.premium_required) {
                    StringBuilder sb = new StringBuilder();
                    String str2 = M0.title;
                    TextView textView = naaVar.b;
                    sb.append((Object) TextUtils.ellipsize(str2, textView.getPaint(), this.f - gl.M(100.0f), TextUtils.TruncateAt.END));
                    sb.append(" d");
                    SpannableString spannableString = new SpannableString(sb.toString());
                    fn2 fn2Var = new fn2(2131232253, 0);
                    fn2Var.n = 1;
                    fn2Var.c(gl.M(14.0f));
                    fn2Var.a(pqb.C6);
                    spannableString.setSpan(fn2Var, spannableString.length() - 1, spannableString.length(), 33);
                    textView.setEllipsize(null);
                    textView.setText(spannableString);
                } else {
                    naaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                    naaVar.b.setText(M0.title);
                }
                TextView textView2 = naaVar.c;
                if (fd2.T(M0) && !M0.megagroup) {
                    str = "Subscribers";
                } else {
                    str = "Members";
                }
                textView2.setText(sc6.G(M0.participants_count, str, new Object[0]));
                naaVar.a.setAvatar(M0);
            }
            ioa ioaVar = naaVar.a;
            if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
                z = false;
            }
            ioaVar.a(z, false);
            return;
        }
        TLRPC.User X1 = ce7Var.X1(Long.valueOf(j));
        if (X1 != null) {
            naaVar.b.setText(cec.r(X1));
            naaVar.c.setText(sc6.M0(2131742993, null));
            naaVar.a.setAvatar(X1);
        }
        ioa ioaVar2 = naaVar.a;
        if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
            z = false;
        }
        ioaVar2.a(z, false);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        return new na9(new naa(viewGroup.getContext(), this.c));
    }
}
