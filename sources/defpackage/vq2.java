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
public final class vq2 implements sp2 {
    public final Context a;
    public final stb b;
    public final b41 c;
    public final int d;
    public final long e;
    public final TLRPC.Chat f;
    public uq2 h;
    public tq2 i;
    public String k;
    public int l;
    public boolean m;
    public boolean n;
    public long o;
    public int p;
    public pd q;
    public int r;
    public final am6 g = new am6();
    public final ArrayList j = new ArrayList();

    public vq2(Context context, stb stbVar, b41 b41Var, int i, long j) {
        this.a = context;
        this.b = stbVar;
        this.c = b41Var;
        this.d = i;
        this.e = j;
        this.f = zg7.s1(i).M0(Long.valueOf(j));
        this.o = zg7.s1(i).Y3.getLong(ny6.n(j, "community_requests_last_view_time_"), 0L);
    }

    public final void a() {
        TL_communities.CommunityPeerRequest communityPeerRequest;
        this.p = 0;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!this.g.d(uh3.n(((TL_communities.CommunityPeerRequest) arrayList.get(i)).peer))) {
                if (communityPeerRequest.date <= this.o) {
                    return;
                }
                this.p++;
            }
        }
    }

    public final void b(qfc qfcVar) {
        if (!this.m && !this.n && qfcVar.f3.M0() + 10 > qfcVar.g3.E.size()) {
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
                    long n = uh3.n(communityPeerRequest.peer);
                    if (!this.g.d(n)) {
                        TLRPC.User X1 = zg7.s1(this.d).X1(Long.valueOf(communityPeerRequest.requested_by));
                        boolean z2 = !communityPeerRequest.visible;
                        if (i < size - 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        int i2 = up2.b;
                        cec L = cec.L(up2.class);
                        L.H = new tp2(n, X1, z2);
                        L.I = this;
                        L.j = !z;
                        arrayList.add(L);
                    }
                }
            }
            if (!this.n) {
                arrayList.add(cec.p(29));
            }
        }
    }

    public final void d() {
        if (!this.m && !this.n && ne2.y(27, this.f)) {
            this.m = true;
            zg7 s1 = zg7.s1(this.d);
            String str = this.k;
            sq2 sq2Var = new sq2(this, (byte) 1);
            TL_communities.TL_communities_getPeerLinkRequests tL_communities_getPeerLinkRequests = new TL_communities.TL_communities_getPeerLinkRequests();
            tL_communities_getPeerLinkRequests.community = s1.h1(this.e);
            tL_communities_getPeerLinkRequests.offset = str;
            tL_communities_getPeerLinkRequests.limit = 100;
            s1.getConnectionsManager().sendRequestTyped(tL_communities_getPeerLinkRequests, new pc((byte) 0), new me7(s1, sq2Var, (byte) 1));
        }
    }

    public final void e() {
        int i = this.d;
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        this.o = currentTime;
        zg7.s1(i).Y3.edit().putLong("community_requests_last_view_time_" + this.e, currentTime).apply();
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
                String M0 = pf6.M0(i, null);
                if (z) {
                    str = "CommunityAddAllChatsMessage";
                } else {
                    str = "CommunityDeclineAllMessage";
                }
                SpannableStringBuilder T2 = ol.T2(pf6.G(this.l, str, new Object[0]));
                if (z) {
                    i2 = 2131754479;
                } else {
                    i2 = 2131751561;
                }
                pd M = qj.M(this.a, this.b, M0, T2, pf6.M0(i2, null), new xgc((byte) 13, this, z));
                M.show();
                if (!z && (textView = (TextView) M.c(-1)) != null) {
                    vub.X(textView, xtb.q7, null);
                    return;
                }
                return;
            }
            tq2 tq2Var = this.i;
            if (tq2Var != null) {
                tq2Var.run();
            }
            this.i = null;
            pd pdVar = new pd(3, this.b, this.a);
            this.q = pdVar;
            pdVar.setOnCancelListener(new at0(this, (byte) 8));
            this.q.q(500L);
            zg7 s1 = zg7.s1(this.d);
            sq2 sq2Var = new sq2(this, (byte) 0);
            TL_communities.TL_communities_toggleAllPeerLinkRequestApproval tL_communities_toggleAllPeerLinkRequestApproval = new TL_communities.TL_communities_toggleAllPeerLinkRequestApproval();
            long j = this.e;
            tL_communities_toggleAllPeerLinkRequestApproval.community = s1.h1(j);
            tL_communities_toggleAllPeerLinkRequestApproval.reject = !z;
            this.r = s1.getConnectionsManager().sendRequestTyped(tL_communities_toggleAllPeerLinkRequestApproval, new pc((byte) 0), new ry4(s1, j, sq2Var, (byte) 2));
        }
    }

    public final void g(long j, boolean z) {
        int i;
        int i2;
        this.g.k(j, null);
        this.l--;
        a();
        uq2 uq2Var = this.h;
        if (uq2Var != null) {
            uq2Var.U();
        }
        if (z) {
            i = 2131751837;
        } else {
            i = 2131751836;
        }
        int i3 = this.d;
        SpannableStringBuilder T2 = ol.T2(pf6.a0(null, null, i, uh3.r(i3, j)));
        tq2 tq2Var = this.i;
        if (tq2Var != null) {
            tq2Var.run();
        }
        this.i = new tq2(this, j, z, (byte) 0);
        stb stbVar = this.b;
        Context context = this.a;
        s31 s31Var = new s31(stbVar, context, false);
        TLObject b2 = zg7.s1(i3).b2(j);
        gd0 gd0Var = s31Var.a;
        if (b2 != null) {
            gd0Var.setCount(1);
            gd0Var.b(0, ygc.t0, b2);
            i2 = 1;
        } else {
            i2 = 0;
        }
        gd0Var.setTranslationX(ol.M(7.0f));
        gd0Var.setScaleX(1.333f);
        gd0Var.setScaleY(1.333f);
        gd0Var.a(false);
        na6 na6Var = s31Var.b;
        na6Var.setSingleLine(false);
        na6Var.setMaxLines(2);
        na6Var.setTextSize(1, 14.0f);
        na6Var.setText(T2);
        if (na6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = ol.M(74 - ((3 - i2) * 12));
            if (pf6.a0) {
                ((ViewGroup.MarginLayoutParams) na6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) na6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (pf6.a0) {
            gd0Var.setTranslationX(ol.M(32 - ((i2 - 1) * 12)));
        }
        r31 r31Var = new r31(stbVar, context, true, true);
        r31Var.e(pf6.M0(2131743526, null));
        r31Var.b = new vt(this, j, (byte) 11);
        r31Var.c = this.i;
        s31Var.setButton(r31Var);
        this.c.b(s31Var, 5000).j();
    }
}
