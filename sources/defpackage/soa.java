package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class soa extends an9 {
    public final f6c c;
    public final List d;
    public final ep7 e;
    public final int f;
    public final TLRPC.Peer h;

    public soa(f6c f6cVar, List list, ep7 ep7Var, int i, TLRPC.Peer peer) {
        this.c = f6cVar;
        this.d = list;
        this.e = ep7Var;
        this.f = i;
        this.h = peer;
    }

    @Override
    public final boolean D(co9 co9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.size();
    }

    @Override
    public final void t(co9 co9Var, int i) {
        long j;
        String str;
        woa woaVar = (woa) co9Var.a;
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
        ep7 ep7Var = this.e;
        if (i2 < 0) {
            TLRPC.Chat M0 = ep7Var.M0(Long.valueOf(-j));
            if (M0 != null) {
                if (tL_sendAsPeer.premium_required) {
                    StringBuilder sb = new StringBuilder();
                    String str2 = M0.title;
                    TextView textView = woaVar.b;
                    sb.append((Object) TextUtils.ellipsize(str2, textView.getPaint(), this.f - cm.M(100.0f), TextUtils.TruncateAt.END));
                    sb.append(" d");
                    SpannableString spannableString = new SpannableString(sb.toString());
                    mq2 mq2Var = new mq2(2131232259, 0);
                    mq2Var.n = 1;
                    mq2Var.c(cm.M(14.0f));
                    mq2Var.a(j6c.w6);
                    spannableString.setSpan(mq2Var, spannableString.length() - 1, spannableString.length(), 33);
                    textView.setEllipsize(null);
                    textView.setText(spannableString);
                } else {
                    woaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                    woaVar.b.setText(M0.title);
                }
                TextView textView2 = woaVar.c;
                if (dg2.T(M0) && !M0.megagroup) {
                    str = "Subscribers";
                } else {
                    str = "Members";
                }
                textView2.setText(on6.G(M0.participants_count, str, new Object[0]));
                woaVar.a.setAvatar(M0);
            }
            k3b k3bVar = woaVar.a;
            if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
                z = false;
            }
            k3bVar.a(z, false);
            return;
        }
        TLRPC.User X1 = ep7Var.X1(Long.valueOf(j));
        if (X1 != null) {
            woaVar.b.setText(muc.r(X1));
            woaVar.c.setText(on6.M0(2131742867, null));
            woaVar.a.setAvatar(X1);
        }
        k3b k3bVar2 = woaVar.a;
        if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
            z = false;
        }
        k3bVar2.a(z, false);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        return new co9(new woa(viewGroup.getContext(), this.c));
    }
}
