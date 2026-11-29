package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class lq2 implements ip2 {
    public final Context a;
    public final wqb b;
    public final d41 c;
    public final int d;
    public final long e;
    public final TLRPC.Chat f;
    public kq2 h;
    public jq2 i;
    public String k;
    public int l;
    public boolean m;
    public boolean n;
    public long o;
    public int p;
    public ie q;
    public int r;
    public final zj6 g = new zj6();
    public final ArrayList j = new ArrayList();

    public lq2(Context context, wqb wqbVar, d41 d41Var, int i, long j) {
        this.a = context;
        this.b = wqbVar;
        this.c = d41Var;
        this.d = i;
        this.e = j;
        this.f = ye7.t1(i).N0(Long.valueOf(j));
        this.o = ye7.t1(i).Y3.getLong(ow6.n(j, "community_requests_last_view_time_"), 0L);
    }

    public final void a() {
        TL_communities.CommunityPeerRequest communityPeerRequest;
        this.p = 0;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!this.g.d(fh3.n(((TL_communities.CommunityPeerRequest) arrayList.get(i)).peer))) {
                if (communityPeerRequest.date <= this.o) {
                    return;
                }
                this.p++;
            }
        }
    }

    public final void b(scc sccVar) {
        if (!this.m && !this.n && sccVar.f3.M0() + 10 > sccVar.g3.E.size()) {
            d();
        }
    }

    public final void c(ArrayList arrayList) {
        boolean z;
        ArrayList arrayList2 = this.j;
        if (!arrayList2.isEmpty()) {
            if (!arrayList2.isEmpty()) {
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    TL_communities.CommunityPeerRequest communityPeerRequest = (TL_communities.CommunityPeerRequest) arrayList2.get(i);
                    long n = fh3.n(communityPeerRequest.peer);
                    if (!this.g.d(n)) {
                        TLRPC.User Y1 = ye7.t1(this.d).Y1(Long.valueOf(communityPeerRequest.requested_by));
                        boolean z2 = !communityPeerRequest.visible;
                        if (i < size - 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        int i2 = kp2.b;
                        ebc K = ebc.K(kp2.class);
                        K.H = new jp2(n, Y1, z2);
                        K.I = this;
                        K.j = !z;
                        arrayList.add(K);
                    }
                }
            }
            if (!this.n) {
                arrayList.add(ebc.p(29));
            }
        }
    }

    public final void d() {
        if (!this.m && !this.n && de2.y(27, this.f)) {
            this.m = true;
            ye7 t1 = ye7.t1(this.d);
            String str = this.k;
            iq2 iq2Var = new iq2(this, (byte) 1);
            TL_communities.TL_communities_getPeerLinkRequests tL_communities_getPeerLinkRequests = new TL_communities.TL_communities_getPeerLinkRequests();
            tL_communities_getPeerLinkRequests.community = t1.i1(this.e);
            tL_communities_getPeerLinkRequests.offset = str;
            tL_communities_getPeerLinkRequests.limit = 100;
            t1.getConnectionsManager().sendRequestTyped(tL_communities_getPeerLinkRequests, new lc((byte) 0), new yb7(t1, iq2Var, (byte) 3));
        }
    }

    public final void e() {
        int i = this.d;
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        this.o = currentTime;
        ye7.t1(i).Y3.edit().putLong("community_requests_last_view_time_" + this.e, currentTime).apply();
        a();
    }

    public final void f(boolean z, boolean z2) {
        int i;
        String str;
        int i2;
        TextView textView;
        if (this.q == null && this.r == 0) {
            if (z2) {
                if (z) {
                    i = 2131751916;
                } else {
                    i = 2131751868;
                }
                String M0 = nd6.M0(i, null);
                if (z) {
                    str = "CommunityAddAllChatsMessage";
                } else {
                    str = "CommunityDeclineAllMessage";
                }
                SpannableStringBuilder S2 = hm.S2(nd6.G(this.l, str, new Object[0]));
                if (z) {
                    i2 = 2131754479;
                } else {
                    i2 = 2131751537;
                }
                ie M = jk.M(this.a, this.b, M0, S2, nd6.M0(i2, null), new zdc((byte) 13, this, z));
                M.show();
                if (!z && (textView = (TextView) M.c(-1)) != null) {
                    asb.X(textView, brb.q7, null);
                    return;
                }
                return;
            }
            jq2 jq2Var = this.i;
            if (jq2Var != null) {
                jq2Var.run();
            }
            this.i = null;
            ie ieVar = new ie(3, this.b, this.a);
            this.q = ieVar;
            ieVar.setOnCancelListener(new dt0(this, (byte) 7));
            this.q.q(500L);
            ye7 t1 = ye7.t1(this.d);
            iq2 iq2Var = new iq2(this, (byte) 0);
            TL_communities.TL_communities_toggleAllPeerLinkRequestApproval tL_communities_toggleAllPeerLinkRequestApproval = new TL_communities.TL_communities_toggleAllPeerLinkRequestApproval();
            long j = this.e;
            tL_communities_toggleAllPeerLinkRequestApproval.community = t1.i1(j);
            tL_communities_toggleAllPeerLinkRequestApproval.reject = !z;
            this.r = t1.getConnectionsManager().sendRequestTyped(tL_communities_toggleAllPeerLinkRequestApproval, new lc((byte) 0), new ax4(t1, j, iq2Var, (byte) 2));
        }
    }

    public final void g(long j, boolean z) {
        int i;
        int i2;
        this.g.k(j, null);
        this.l--;
        a();
        kq2 kq2Var = this.h;
        if (kq2Var != null) {
            kq2Var.V();
        }
        if (z) {
            i = 2131751813;
        } else {
            i = 2131751812;
        }
        int i3 = this.d;
        SpannableStringBuilder S2 = hm.S2(nd6.a0(null, null, i, fh3.r(i3, j)));
        jq2 jq2Var = this.i;
        if (jq2Var != null) {
            jq2Var.run();
        }
        this.i = new jq2(this, j, z, (byte) 0);
        wqb wqbVar = this.b;
        Context context = this.a;
        u31 u31Var = new u31(wqbVar, context, false);
        TLObject c2 = ye7.t1(i3).c2(j);
        jd0 jd0Var = u31Var.a;
        if (c2 != null) {
            jd0Var.setCount(1);
            jd0Var.b(0, aec.t0, c2);
            i2 = 1;
        } else {
            i2 = 0;
        }
        jd0Var.setTranslationX(hm.L(7.0f));
        jd0Var.setScaleX(1.333f);
        jd0Var.setScaleY(1.333f);
        jd0Var.a(false);
        n86 n86Var = u31Var.b;
        n86Var.setSingleLine(false);
        n86Var.setMaxLines(2);
        n86Var.setTextSize(1, 14.0f);
        n86Var.setText(S2);
        if (n86Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int L = hm.L(74 - ((3 - i2) * 12));
            if (nd6.a0) {
                ((ViewGroup.MarginLayoutParams) n86Var.getLayoutParams()).rightMargin = L;
            } else {
                ((ViewGroup.MarginLayoutParams) n86Var.getLayoutParams()).leftMargin = L;
            }
        }
        if (nd6.a0) {
            jd0Var.setTranslationX(hm.L(32 - ((i2 - 1) * 12)));
        }
        t31 t31Var = new t31(wqbVar, context, true, true);
        t31Var.e(nd6.M0(2131743508, null));
        t31Var.b = new ju(this, j, (byte) 11);
        t31Var.c = this.i;
        u31Var.setButton(t31Var);
        this.c.b(u31Var, 5000).j();
    }
}
