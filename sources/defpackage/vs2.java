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
public final class vs2 implements sr2 {
    public final Context a;
    public final f6c b;
    public final d51 c;
    public final int d;
    public final long e;
    public final TLRPC.Chat f;
    public us2 h;
    public ts2 i;
    public String k;
    public int l;
    public boolean m;
    public boolean n;
    public long o;
    public int p;
    public ee q;
    public int r;
    public final cu6 g = new cu6();
    public final ArrayList j = new ArrayList();

    public vs2(Context context, f6c f6cVar, d51 d51Var, int i, long j) {
        this.a = context;
        this.b = f6cVar;
        this.c = d51Var;
        this.d = i;
        this.e = j;
        this.f = ep7.s1(i).M0(Long.valueOf(j));
        this.o = ep7.s1(i).d4.getLong(ny6.l(j, "community_requests_last_view_time_"), 0L);
    }

    public final void a() {
        TL_communities.CommunityPeerRequest communityPeerRequest;
        this.p = 0;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!this.g.d(gl3.n(((TL_communities.CommunityPeerRequest) arrayList.get(i)).peer))) {
                if (communityPeerRequest.date <= this.o) {
                    return;
                }
                this.p++;
            }
        }
    }

    public final void b(qsc qscVar) {
        if (!this.m && !this.n && qscVar.j3.M0() + 10 > qscVar.k3.H.size()) {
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
                    long n = gl3.n(communityPeerRequest.peer);
                    if (!this.g.d(n)) {
                        TLRPC.User X1 = ep7.s1(this.d).X1(Long.valueOf(communityPeerRequest.requested_by));
                        boolean z2 = !communityPeerRequest.visible;
                        if (i < size - 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        int i2 = ur2.b;
                        zqc M = zqc.M(ur2.class);
                        M.H = new tr2(n, X1, z2);
                        M.I = this;
                        M.j = !z;
                        arrayList.add(M);
                    }
                }
            }
            if (!this.n) {
                arrayList.add(zqc.p(29));
            }
        }
    }

    public final void d() {
        if (!this.m && !this.n && dg2.y(27, this.f)) {
            this.m = true;
            ep7 s1 = ep7.s1(this.d);
            String str = this.k;
            ss2 ss2Var = new ss2(this, (byte) 1);
            TL_communities.TL_communities_getPeerLinkRequests tL_communities_getPeerLinkRequests = new TL_communities.TL_communities_getPeerLinkRequests();
            tL_communities_getPeerLinkRequests.community = s1.h1(this.e);
            tL_communities_getPeerLinkRequests.offset = str;
            tL_communities_getPeerLinkRequests.limit = 100;
            s1.getConnectionsManager().sendRequestTyped(tL_communities_getPeerLinkRequests, new tc((byte) 0), new tm7(s1, ss2Var, (byte) 0));
        }
    }

    public final void e() {
        int i = this.d;
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        this.o = currentTime;
        ep7.s1(i).d4.edit().putLong("community_requests_last_view_time_" + this.e, currentTime).apply();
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
                    i = 2131751942;
                } else {
                    i = 2131751894;
                }
                String M0 = on6.M0(i, null);
                if (z) {
                    str = "CommunityAddAllChatsMessage";
                } else {
                    str = "CommunityDeclineAllMessage";
                }
                SpannableStringBuilder V2 = cm.V2(on6.G(this.l, str, new Object[0]));
                if (z) {
                    i2 = 2131754479;
                } else {
                    i2 = 2131751563;
                }
                ee M = ek.M(this.a, this.b, M0, V2, on6.M0(i2, null), new ytc((byte) 13, this, z));
                M.show();
                if (!z && (textView = (TextView) M.d(-1)) != null) {
                    m7c.X(textView, j6c.k7, null);
                    return;
                }
                return;
            }
            ts2 ts2Var = this.i;
            if (ts2Var != null) {
                ts2Var.run();
            }
            this.i = null;
            ee eeVar = new ee(3, this.b, this.a);
            this.q = eeVar;
            eeVar.setOnCancelListener(new zt0(this, (byte) 8));
            this.q.r(500L);
            ep7 s1 = ep7.s1(this.d);
            ss2 ss2Var = new ss2(this, (byte) 0);
            TL_communities.TL_communities_toggleAllPeerLinkRequestApproval tL_communities_toggleAllPeerLinkRequestApproval = new TL_communities.TL_communities_toggleAllPeerLinkRequestApproval();
            long j = this.e;
            tL_communities_toggleAllPeerLinkRequestApproval.community = s1.h1(j);
            tL_communities_toggleAllPeerLinkRequestApproval.reject = !z;
            this.r = s1.getConnectionsManager().sendRequestTyped(tL_communities_toggleAllPeerLinkRequestApproval, new tc((byte) 0), new c45(s1, j, ss2Var, (byte) 2));
        }
    }

    public final void g(long j, boolean z) {
        int i;
        int i2;
        this.g.k(j, null);
        this.l--;
        a();
        us2 us2Var = this.h;
        if (us2Var != null) {
            us2Var.y();
        }
        if (z) {
            i = 2131751839;
        } else {
            i = 2131751838;
        }
        int i3 = this.d;
        SpannableStringBuilder V2 = cm.V2(on6.a0(null, null, i, gl3.r(i3, j)));
        ts2 ts2Var = this.i;
        if (ts2Var != null) {
            ts2Var.run();
        }
        this.i = new ts2(this, j, z, (byte) 0);
        f6c f6cVar = this.b;
        Context context = this.a;
        v41 v41Var = new v41(f6cVar, context, false);
        TLObject b2 = ep7.s1(i3).b2(j);
        de0 de0Var = v41Var.a;
        if (b2 != null) {
            de0Var.setCount(1);
            de0Var.b(0, ztc.w0, b2);
            i2 = 1;
        } else {
            i2 = 0;
        }
        de0Var.setTranslationX(cm.M(7.0f));
        de0Var.setScaleX(1.333f);
        de0Var.setScaleY(1.333f);
        de0Var.a(false);
        mi6 mi6Var = v41Var.b;
        mi6Var.setSingleLine(false);
        mi6Var.setMaxLines(2);
        mi6Var.setTextSize(1, 14.0f);
        mi6Var.setText(V2);
        if (mi6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = cm.M(74 - ((3 - i2) * 12));
            if (on6.a0) {
                ((ViewGroup.MarginLayoutParams) mi6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) mi6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (on6.a0) {
            de0Var.setTranslationX(cm.M(32 - ((i2 - 1) * 12)));
        }
        u41 u41Var = new u41(f6cVar, context, true, true);
        u41Var.e(on6.M0(2131743407, null));
        u41Var.b = new ju(this, j, (byte) 11);
        u41Var.c = this.i;
        v41Var.setButton(u41Var);
        this.c.b(v41Var, 5000).j();
    }
}
