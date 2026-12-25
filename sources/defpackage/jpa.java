package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class jpa extends tn9 {
    public final z6c c;
    public final List d;
    public final cq7 e;
    public final int f;
    public final TLRPC.Peer h;

    public jpa(z6c z6cVar, List list, cq7 cq7Var, int i, TLRPC.Peer peer) {
        this.c = z6cVar;
        this.d = list;
        this.e = cq7Var;
        this.f = i;
        this.h = peer;
    }

    @Override
    public final boolean D(vo9 vo9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.size();
    }

    @Override
    public final void t(vo9 vo9Var, int i) {
        long j;
        String str;
        npa npaVar = (npa) vo9Var.a;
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
        cq7 cq7Var = this.e;
        if (i2 < 0) {
            TLRPC.Chat O0 = cq7Var.O0(Long.valueOf(-j));
            if (O0 != null) {
                if (tL_sendAsPeer.premium_required) {
                    StringBuilder sb = new StringBuilder();
                    String str2 = O0.title;
                    TextView textView = npaVar.b;
                    sb.append((Object) TextUtils.ellipsize(str2, textView.getPaint(), this.f - cn.M(100.0f), TextUtils.TruncateAt.END));
                    sb.append(" d");
                    SpannableString spannableString = new SpannableString(sb.toString());
                    nr2 nr2Var = new nr2(2131232260, 0);
                    nr2Var.n = 1;
                    nr2Var.c(cn.M(14.0f));
                    nr2Var.a(d7c.w6);
                    spannableString.setSpan(nr2Var, spannableString.length() - 1, spannableString.length(), 33);
                    textView.setEllipsize(null);
                    textView.setText(spannableString);
                } else {
                    npaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                    npaVar.b.setText(O0.title);
                }
                TextView textView2 = npaVar.c;
                if (fh2.T(O0) && !O0.megagroup) {
                    str = "Subscribers";
                } else {
                    str = "Members";
                }
                textView2.setText(uo6.G(O0.participants_count, str, new Object[0]));
                npaVar.a.setAvatar(O0);
            }
            g4b g4bVar = npaVar.a;
            if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
                z = false;
            }
            g4bVar.a(z, false);
            return;
        }
        TLRPC.User b2 = cq7Var.b2(Long.valueOf(j));
        if (b2 != null) {
            npaVar.b.setText(lvc.r(b2));
            npaVar.c.setText(uo6.M0(2131742794, null));
            npaVar.a.setAvatar(b2);
        }
        g4b g4bVar2 = npaVar.a;
        if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
            z = false;
        }
        g4bVar2.a(z, false);
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        return new vo9(new npa(viewGroup.getContext(), this.c));
    }
}
