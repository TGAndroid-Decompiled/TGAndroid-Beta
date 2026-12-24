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
import org.telegram.tlgen.TLMethod_communities_getPeerLinkRequests;
import org.telegram.tlgen.TLMethod_communities_toggleAllPeerLinkRequestApproval;
public final class or2 implements lq2 {
    public final Context a;
    public final k0c b;
    public final j41 c;
    public final int d;
    public final long e;
    public final TLRPC.Chat f;
    public nr2 h;
    public mr2 i;
    public String k;
    public int l;
    public boolean m;
    public boolean n;
    public long o;
    public int p;
    public de q;
    public int r;
    public final kp6 g = new kp6();
    public final ArrayList j = new ArrayList();

    public or2(Context context, k0c k0cVar, j41 j41Var, int i, long j) {
        this.a = context;
        this.b = k0cVar;
        this.c = j41Var;
        this.d = i;
        this.e = j;
        this.f = pk7.u1(i).M0(Long.valueOf(j));
        this.o = pk7.u1(i).a4.getLong(j47.n(j, "community_requests_last_view_time_"), 0L);
    }

    public final void a() {
        TL_communities.CommunityPeerRequest communityPeerRequest;
        this.p = 0;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!this.g.d(qi3.n(((TL_communities.CommunityPeerRequest) arrayList.get(i)).peer))) {
                if (communityPeerRequest.date <= this.o) {
                    return;
                }
                this.p++;
            }
        }
    }

    public final void b(pmc pmcVar) {
        if (!this.m && !this.n && pmcVar.f3.M0() + 10 > pmcVar.g3.E.size()) {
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
                    long n = qi3.n(communityPeerRequest.peer);
                    if (!this.g.d(n)) {
                        TLRPC.User Z1 = pk7.u1(this.d).Z1(Long.valueOf(communityPeerRequest.requested_by));
                        boolean z2 = !communityPeerRequest.visible;
                        if (i < size - 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        int i2 = nq2.b;
                        ykc M = ykc.M(nq2.class);
                        M.H = new mq2(n, Z1, z2);
                        M.I = this;
                        M.j = !z;
                        arrayList.add(M);
                    }
                }
            }
            if (!this.n) {
                arrayList.add(ykc.p(29));
            }
        }
    }

    public final void d() {
        if (!this.m && !this.n && bf2.y(27, this.f)) {
            this.m = true;
            pk7 u1 = pk7.u1(this.d);
            String str = this.k;
            lr2 lr2Var = new lr2(this, (byte) 1);
            TLMethod_communities_getPeerLinkRequests tLMethod_communities_getPeerLinkRequests = new TLMethod_communities_getPeerLinkRequests();
            tLMethod_communities_getPeerLinkRequests.community = u1.h1(this.e);
            tLMethod_communities_getPeerLinkRequests.offset = str;
            tLMethod_communities_getPeerLinkRequests.limit = 100;
            u1.getConnectionsManager().sendRequestTyped(tLMethod_communities_getPeerLinkRequests, new tc((byte) 0), new ji7(u1, lr2Var, (byte) 0));
        }
    }

    public final void e() {
        int i = this.d;
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        this.o = currentTime;
        pk7.u1(i).a4.edit().putLong("community_requests_last_view_time_" + this.e, currentTime).apply();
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
                    i = 2131751939;
                } else {
                    i = 2131751891;
                }
                String M0 = wi6.M0(i, null);
                if (z) {
                    str = "CommunityAddAllChatsMessage";
                } else {
                    str = "CommunityDeclineAllMessage";
                }
                SpannableStringBuilder W2 = bm.W2(wi6.G(this.l, str, new Object[0]));
                if (z) {
                    i2 = 2131754479;
                } else {
                    i2 = 2131751560;
                }
                de M = dk.M(this.a, this.b, M0, W2, wi6.M0(i2, null), new ync((byte) 13, this, z));
                M.show();
                if (!z && (textView = (TextView) M.d(-1)) != null) {
                    r1c.X(textView, p0c.k7, null);
                    return;
                }
                return;
            }
            mr2 mr2Var = this.i;
            if (mr2Var != null) {
                mr2Var.run();
            }
            this.i = null;
            de deVar = new de(3, this.b, this.a);
            this.q = deVar;
            deVar.setOnCancelListener(new ht0(this, (byte) 8));
            this.q.r(500L);
            pk7 u1 = pk7.u1(this.d);
            lr2 lr2Var = new lr2(this, (byte) 0);
            TLMethod_communities_toggleAllPeerLinkRequestApproval tLMethod_communities_toggleAllPeerLinkRequestApproval = new TLMethod_communities_toggleAllPeerLinkRequestApproval();
            long j = this.e;
            tLMethod_communities_toggleAllPeerLinkRequestApproval.community = u1.h1(j);
            tLMethod_communities_toggleAllPeerLinkRequestApproval.reject = !z;
            this.r = u1.getConnectionsManager().sendRequestTyped(tLMethod_communities_toggleAllPeerLinkRequestApproval, new tc((byte) 0), new f05(u1, j, lr2Var, (byte) 2));
        }
    }

    public final void g(long j, boolean z) {
        int i;
        int i2;
        this.g.k(j, null);
        this.l--;
        a();
        nr2 nr2Var = this.h;
        if (nr2Var != null) {
            nr2Var.C();
        }
        if (z) {
            i = 2131751836;
        } else {
            i = 2131751835;
        }
        int i3 = this.d;
        SpannableStringBuilder W2 = bm.W2(wi6.a0(null, null, i, qi3.r(i3, j)));
        mr2 mr2Var = this.i;
        if (mr2Var != null) {
            mr2Var.run();
        }
        this.i = new mr2(this, j, z, (byte) 0);
        k0c k0cVar = this.b;
        Context context = this.a;
        a41 a41Var = new a41(k0cVar, context, false);
        TLObject d2 = pk7.u1(i3).d2(j);
        sd0 sd0Var = a41Var.a;
        if (d2 != null) {
            sd0Var.setCount(1);
            sd0Var.b(0, znc.t0, d2);
            i2 = 1;
        } else {
            i2 = 0;
        }
        sd0Var.setTranslationX(bm.M(7.0f));
        sd0Var.setScaleX(1.333f);
        sd0Var.setScaleY(1.333f);
        sd0Var.a(false);
        ud6 ud6Var = a41Var.b;
        ud6Var.setSingleLine(false);
        ud6Var.setMaxLines(2);
        ud6Var.setTextSize(1, 14.0f);
        ud6Var.setText(W2);
        if (ud6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = bm.M(74 - ((3 - i2) * 12));
            if (wi6.a0) {
                ((ViewGroup.MarginLayoutParams) ud6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) ud6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (wi6.a0) {
            sd0Var.setTranslationX(bm.M(32 - ((i2 - 1) * 12)));
        }
        z31 z31Var = new z31(k0cVar, context, true, true);
        z31Var.e(wi6.M0(2131743362, null));
        z31Var.b = new hu(this, j, (byte) 11);
        z31Var.c = this.i;
        a41Var.setButton(z31Var);
        this.c.b(a41Var, 5000).j();
    }
}
