package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class paa extends t99 {
    public final wqb c;
    public final List d;
    public final ye7 e;
    public final int f;
    public final TLRPC.Peer h;

    public paa(wqb wqbVar, List list, ye7 ye7Var, int i, TLRPC.Peer peer) {
        this.c = wqbVar;
        this.d = list;
        this.e = ye7Var;
        this.f = i;
        this.h = peer;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.size();
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        long j;
        String str;
        taa taaVar = (taa) xa9Var.a;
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
        ye7 ye7Var = this.e;
        if (i2 < 0) {
            TLRPC.Chat N0 = ye7Var.N0(Long.valueOf(-j));
            if (N0 != null) {
                if (tL_sendAsPeer.premium_required) {
                    StringBuilder sb = new StringBuilder();
                    String str2 = N0.title;
                    TextView textView = taaVar.b;
                    sb.append((Object) TextUtils.ellipsize(str2, textView.getPaint(), this.f - hm.L(100.0f), TextUtils.TruncateAt.END));
                    sb.append(" d");
                    SpannableString spannableString = new SpannableString(sb.toString());
                    do2 do2Var = new do2(2131232251, 0);
                    do2Var.n = 1;
                    do2Var.c(hm.L(14.0f));
                    do2Var.a(brb.C6);
                    spannableString.setSpan(do2Var, spannableString.length() - 1, spannableString.length(), 33);
                    textView.setEllipsize(null);
                    textView.setText(spannableString);
                } else {
                    taaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                    taaVar.b.setText(N0.title);
                }
                TextView textView2 = taaVar.c;
                if (de2.T(N0) && !N0.megagroup) {
                    str = "Subscribers";
                } else {
                    str = "Members";
                }
                textView2.setText(nd6.G(N0.participants_count, str, new Object[0]));
                taaVar.a.setAvatar(N0);
            }
            qoa qoaVar = taaVar.a;
            if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
                z = false;
            }
            qoaVar.a(z, false);
            return;
        }
        TLRPC.User Y1 = ye7Var.Y1(Long.valueOf(j));
        if (Y1 != null) {
            taaVar.b.setText(nec.r(Y1));
            taaVar.c.setText(nd6.M0(2131742969, null));
            taaVar.a.setAvatar(Y1);
        }
        qoa qoaVar2 = taaVar.a;
        if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
            z = false;
        }
        qoaVar2.a(z, false);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        return new xa9(new taa(viewGroup.getContext(), this.c));
    }
}
