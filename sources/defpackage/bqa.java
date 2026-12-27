package defpackage;

import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.List;
import org.telegram.tgnet.TLRPC;
public final class bqa extends no9 {
    public final krd c;
    public final List d;
    public final kq7 e;
    public final int f;
    public final TLRPC.Peer h;

    public bqa(krd krdVar, List list, kq7 kq7Var, int i, TLRPC.Peer peer) {
        this.c = krdVar;
        this.d = list;
        this.e = kq7Var;
        this.f = i;
        this.h = peer;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        return true;
    }

    @Override
    public final int b() {
        return this.d.size();
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        long j;
        String str;
        fqa fqaVar = (fqa) pp9Var.a;
        s8c s8cVar = (s8c) this.d.get(i);
        TLRPC.Peer peer = s8cVar.peer;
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
        kq7 kq7Var = this.e;
        if (i2 < 0) {
            TLRPC.Chat O0 = kq7Var.O0(Long.valueOf(-j));
            if (O0 != null) {
                if (s8cVar.premium_required) {
                    StringBuilder sb = new StringBuilder();
                    String str2 = O0.title;
                    TextView textView = fqaVar.b;
                    sb.append((Object) TextUtils.ellipsize(str2, textView.getPaint(), this.f - an.M(100.0f), TextUtils.TruncateAt.END));
                    sb.append(" d");
                    SpannableString spannableString = new SpannableString(sb.toString());
                    hr2 hr2Var = new hr2(2131232260, 0);
                    hr2Var.n = 1;
                    hr2Var.c(an.M(14.0f));
                    hr2Var.a(ord.w6);
                    spannableString.setSpan(hr2Var, spannableString.length() - 1, spannableString.length(), 33);
                    textView.setEllipsize(null);
                    textView.setText(spannableString);
                } else {
                    fqaVar.b.setEllipsize(TextUtils.TruncateAt.END);
                    fqaVar.b.setText(O0.title);
                }
                TextView textView2 = fqaVar.c;
                if (yg2.T(O0) && !O0.megagroup) {
                    str = "Subscribers";
                } else {
                    str = "Members";
                }
                textView2.setText(qo6.G(O0.participants_count, str, new Object[0]));
                fqaVar.a.setAvatar(O0);
            }
            y4b y4bVar = fqaVar.a;
            if (peer2 == null ? i != 0 : peer2.channel_id != peer.channel_id) {
                z = false;
            }
            y4bVar.a(z, false);
            return;
        }
        TLRPC.User b2 = kq7Var.b2(Long.valueOf(j));
        if (b2 != null) {
            fqaVar.b.setText(zfe.r(b2));
            fqaVar.c.setText(qo6.M0(2131742794, null));
            fqaVar.a.setAvatar(b2);
        }
        y4b y4bVar2 = fqaVar.a;
        if (peer2 == null ? i != 0 : peer2.user_id != peer.user_id) {
            z = false;
        }
        y4bVar2.a(z, false);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        return new pp9(new fqa(viewGroup.getContext(), this.c));
    }
}
