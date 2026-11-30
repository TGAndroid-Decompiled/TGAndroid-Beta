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
public final class op2 implements lo2 {
    public final Context a;
    public final kqb b;
    public final e31 c;
    public final int d;
    public final long e;
    public final TLRPC.Chat f;
    public np2 h;
    public mp2 i;
    public String k;
    public int l;
    public boolean m;
    public boolean n;
    public long o;
    public int p;
    public hd q;
    public int r;
    public final ej6 g = new ej6();
    public final ArrayList j = new ArrayList();

    public op2(Context context, kqb kqbVar, e31 e31Var, int i, long j) {
        this.a = context;
        this.b = kqbVar;
        this.c = e31Var;
        this.d = i;
        this.e = j;
        this.f = ce7.s1(i).M0(Long.valueOf(j));
        this.o = ce7.s1(i).Y3.getLong(uv6.n(j, "community_requests_last_view_time_"), 0L);
    }

    public final void a() {
        TL_communities.CommunityPeerRequest communityPeerRequest;
        this.p = 0;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!this.g.d(fg3.n(((TL_communities.CommunityPeerRequest) arrayList.get(i)).peer))) {
                if (communityPeerRequest.date <= this.o) {
                    return;
                }
                this.p++;
            }
        }
    }

    public final void b(hcc hccVar) {
        if (!this.m && !this.n && hccVar.f3.M0() + 10 > hccVar.g3.E.size()) {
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
                    long n = fg3.n(communityPeerRequest.peer);
                    if (!this.g.d(n)) {
                        TLRPC.User X1 = ce7.s1(this.d).X1(Long.valueOf(communityPeerRequest.requested_by));
                        boolean z2 = !communityPeerRequest.visible;
                        if (i < size - 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        int i2 = no2.b;
                        tac K = tac.K(no2.class);
                        K.H = new mo2(n, X1, z2);
                        K.I = this;
                        K.j = !z;
                        arrayList.add(K);
                    }
                }
            }
            if (!this.n) {
                arrayList.add(tac.p(29));
            }
        }
    }

    public final void d() {
        if (!this.m && !this.n && fd2.y(27, this.f)) {
            this.m = true;
            ce7 s1 = ce7.s1(this.d);
            String str = this.k;
            lp2 lp2Var = new lp2(this, (byte) 1);
            TL_communities.TL_communities_getPeerLinkRequests tL_communities_getPeerLinkRequests = new TL_communities.TL_communities_getPeerLinkRequests();
            tL_communities_getPeerLinkRequests.community = s1.h1(this.e);
            tL_communities_getPeerLinkRequests.offset = str;
            tL_communities_getPeerLinkRequests.limit = 100;
            s1.getConnectionsManager().sendRequestTyped(tL_communities_getPeerLinkRequests, new hc((byte) 0), new qb7(s1, lp2Var, (byte) 1));
        }
    }

    public final void e() {
        int i = this.d;
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        this.o = currentTime;
        ce7.s1(i).Y3.edit().putLong("community_requests_last_view_time_" + this.e, currentTime).apply();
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
                    i = 2131751940;
                } else {
                    i = 2131751892;
                }
                String M0 = sc6.M0(i, null);
                if (z) {
                    str = "CommunityAddAllChatsMessage";
                } else {
                    str = "CommunityDeclineAllMessage";
                }
                SpannableStringBuilder T2 = gl.T2(sc6.G(this.l, str, new Object[0]));
                if (z) {
                    i2 = 2131754479;
                } else {
                    i2 = 2131751561;
                }
                hd M = ij.M(this.a, this.b, M0, T2, sc6.M0(i2, null), new odc((byte) 13, this, z));
                M.show();
                if (!z && (textView = (TextView) M.c(-1)) != null) {
                    nrb.X(textView, pqb.q7, null);
                    return;
                }
                return;
            }
            mp2 mp2Var = this.i;
            if (mp2Var != null) {
                mp2Var.run();
            }
            this.i = null;
            hd hdVar = new hd(3, this.b, this.a);
            this.q = hdVar;
            hdVar.setOnCancelListener(new cs0(this, (byte) 7));
            this.q.q(500L);
            ce7 s1 = ce7.s1(this.d);
            lp2 lp2Var = new lp2(this, (byte) 0);
            TL_communities.TL_communities_toggleAllPeerLinkRequestApproval tL_communities_toggleAllPeerLinkRequestApproval = new TL_communities.TL_communities_toggleAllPeerLinkRequestApproval();
            long j = this.e;
            tL_communities_toggleAllPeerLinkRequestApproval.community = s1.h1(j);
            tL_communities_toggleAllPeerLinkRequestApproval.reject = !z;
            this.r = s1.getConnectionsManager().sendRequestTyped(tL_communities_toggleAllPeerLinkRequestApproval, new hc((byte) 0), new fw4(s1, j, lp2Var, (byte) 2));
        }
    }

    public final void g(long j, boolean z) {
        int i;
        int i2;
        this.g.k(j, null);
        this.l--;
        a();
        np2 np2Var = this.h;
        if (np2Var != null) {
            np2Var.W();
        }
        if (z) {
            i = 2131751837;
        } else {
            i = 2131751836;
        }
        int i3 = this.d;
        SpannableStringBuilder T2 = gl.T2(sc6.a0(null, null, i, fg3.r(i3, j)));
        mp2 mp2Var = this.i;
        if (mp2Var != null) {
            mp2Var.run();
        }
        this.i = new mp2(this, j, z, (byte) 0);
        kqb kqbVar = this.b;
        Context context = this.a;
        v21 v21Var = new v21(kqbVar, context, false);
        TLObject b2 = ce7.s1(i3).b2(j);
        jc0 jc0Var = v21Var.a;
        if (b2 != null) {
            jc0Var.setCount(1);
            jc0Var.b(0, pdc.t0, b2);
            i2 = 1;
        } else {
            i2 = 0;
        }
        jc0Var.setTranslationX(gl.M(7.0f));
        jc0Var.setScaleX(1.333f);
        jc0Var.setScaleY(1.333f);
        jc0Var.a(false);
        s76 s76Var = v21Var.b;
        s76Var.setSingleLine(false);
        s76Var.setMaxLines(2);
        s76Var.setTextSize(1, 14.0f);
        s76Var.setText(T2);
        if (s76Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = gl.M(74 - ((3 - i2) * 12));
            if (sc6.a0) {
                ((ViewGroup.MarginLayoutParams) s76Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) s76Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (sc6.a0) {
            jc0Var.setTranslationX(gl.M(32 - ((i2 - 1) * 12)));
        }
        u21 u21Var = new u21(kqbVar, context, true, true);
        u21Var.e(sc6.M0(2131743532, null));
        u21Var.b = new jt(this, j, (byte) 11);
        u21Var.c = this.i;
        v21Var.setButton(u21Var);
        this.c.b(v21Var, 5000).j();
    }
}
