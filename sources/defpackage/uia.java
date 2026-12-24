package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class uia extends ai9 {
    public final k0c c;
    public final List d;
    public final pk7 e;
    public final int f;
    public final TLRPC.Peer h;

    public uia(k0c k0cVar, List list, pk7 pk7Var, int i, TLRPC.Peer peer) {
        this.c = k0cVar;
        this.d = list;
        this.e = pk7Var;
        this.f = i;
        this.h = peer;
    }

    @Override
    public final boolean D(cj9 cj9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.size();
    }

    @Override
    public final void t(cj9 cj9Var, int i) {
        long j;
        String str;
        yia yiaVar = (yia) cj9Var.a;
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
        pk7 pk7Var = this.e;
        if (i2 < 0) {
            TLRPC.Chat M0 = pk7Var.M0(Long.valueOf(-j));
            if (M0 != null) {
                if (tL_sendAsPeer.premium_required) {
                    StringBuilder sb = new StringBuilder();
                    String str2 = M0.title;
                    TextView textView = yiaVar.b;
                    sb.append((Object) TextUtils.ellipsize(str2, textView.getPaint(), this.f - bm.M(100.0f), TextUtils.TruncateAt.END));
                    sb.append(" d");
                    SpannableString spannableString = new SpannableString(sb.toString());
                    gp2 gp2Var = new gp2(2131232259, 0);
                    gp2Var.n = 1;
                    gp2Var.c(bm.M(14.0f));
                    gp2Var.a(p0c.w6);
                    spannableString.setSpan(gp2Var, spannableString.length() - 1, spannableString.length(), 33);
                    textView.setEllipsize(null);
                    textView.setText(spannableString);
                } else {
                    yiaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                    yiaVar.b.setText(M0.title);
                }
                TextView textView2 = yiaVar.c;
                if (bf2.T(M0) && !M0.megagroup) {
                    str = "Subscribers";
                } else {
                    str = "Members";
                }
                textView2.setText(wi6.G(M0.participants_count, str, new Object[0]));
                yiaVar.a.setAvatar(M0);
            }
            oxa oxaVar = yiaVar.a;
            if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
                z = false;
            }
            oxaVar.a(z, false);
            return;
        }
        TLRPC.User Z1 = pk7Var.Z1(Long.valueOf(j));
        if (Z1 != null) {
            yiaVar.b.setText(moc.r(Z1));
            yiaVar.c.setText(wi6.M0(2131742822, null));
            yiaVar.a.setAvatar(Z1);
        }
        oxa oxaVar2 = yiaVar.a;
        if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
            z = false;
        }
        oxaVar2.a(z, false);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        return new cj9(new yia(viewGroup.getContext(), this.c));
    }
}
