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
public final class ar2 implements xp2 {
    public final Context a;
    public final nvb b;
    public final h41 c;
    public final int d;
    public final long e;
    public final TLRPC.Chat f;
    public zq2 h;
    public yq2 i;
    public String k;
    public int l;
    public boolean m;
    public boolean n;
    public long o;
    public int p;
    public wd q;
    public int r;
    public final qm6 g = new qm6();
    public final ArrayList j = new ArrayList();

    public ar2(Context context, nvb nvbVar, h41 h41Var, int i, long j) {
        this.a = context;
        this.b = nvbVar;
        this.c = h41Var;
        this.d = i;
        this.e = j;
        this.f = qh7.s1(i).M0(Long.valueOf(j));
        this.o = qh7.s1(i).a4.getLong(ez6.n(j, "community_requests_last_view_time_"), 0L);
    }

    public final void a() {
        TL_communities.CommunityPeerRequest communityPeerRequest;
        this.p = 0;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!this.g.d(ai3.n(((TL_communities.CommunityPeerRequest) arrayList.get(i)).peer))) {
                if (communityPeerRequest.date <= this.o) {
                    return;
                }
                this.p++;
            }
        }
    }

    public final void b(mhc mhcVar) {
        if (!this.m && !this.n && mhcVar.g3.M0() + 10 > mhcVar.h3.E.size()) {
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
                    long n = ai3.n(communityPeerRequest.peer);
                    if (!this.g.d(n)) {
                        TLRPC.User X1 = qh7.s1(this.d).X1(Long.valueOf(communityPeerRequest.requested_by));
                        boolean z2 = !communityPeerRequest.visible;
                        if (i < size - 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        int i2 = zp2.b;
                        yfc L = yfc.L(zp2.class);
                        L.H = new yp2(n, X1, z2);
                        L.I = this;
                        L.j = !z;
                        arrayList.add(L);
                    }
                }
            }
            if (!this.n) {
                arrayList.add(yfc.p(29));
            }
        }
    }

    public final void d() {
        if (!this.m && !this.n && se2.y(27, this.f)) {
            this.m = true;
            qh7 s1 = qh7.s1(this.d);
            String str = this.k;
            xq2 xq2Var = new xq2(this, (byte) 1);
            TL_communities.TL_communities_getPeerLinkRequests tL_communities_getPeerLinkRequests = new TL_communities.TL_communities_getPeerLinkRequests();
            tL_communities_getPeerLinkRequests.community = s1.h1(this.e);
            tL_communities_getPeerLinkRequests.offset = str;
            tL_communities_getPeerLinkRequests.limit = 100;
            s1.getConnectionsManager().sendRequestTyped(tL_communities_getPeerLinkRequests, new sc((byte) 0), new ff7(s1, xq2Var, (byte) 1));
        }
    }

    public final void e() {
        int i = this.d;
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        this.o = currentTime;
        qh7.s1(i).a4.edit().putLong("community_requests_last_view_time_" + this.e, currentTime).apply();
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
                    i = 2131751941;
                } else {
                    i = 2131751893;
                }
                String M0 = fg6.M0(i, null);
                if (z) {
                    str = "CommunityAddAllChatsMessage";
                } else {
                    str = "CommunityDeclineAllMessage";
                }
                SpannableStringBuilder U2 = ul.U2(fg6.G(this.l, str, new Object[0]));
                if (z) {
                    i2 = 2131754479;
                } else {
                    i2 = 2131751562;
                }
                wd M = xj.M(this.a, this.b, M0, U2, fg6.M0(i2, null), new tic((byte) 13, this, z));
                M.show();
                if (!z && (textView = (TextView) M.f(-1)) != null) {
                    qwb.X(textView, svb.q7, null);
                    return;
                }
                return;
            }
            yq2 yq2Var = this.i;
            if (yq2Var != null) {
                yq2Var.run();
            }
            this.i = null;
            wd wdVar = new wd(3, this.b, this.a);
            this.q = wdVar;
            wdVar.setOnCancelListener(new gt0(this, (byte) 8));
            this.q.t(500L);
            qh7 s1 = qh7.s1(this.d);
            xq2 xq2Var = new xq2(this, (byte) 0);
            TL_communities.TL_communities_toggleAllPeerLinkRequestApproval tL_communities_toggleAllPeerLinkRequestApproval = new TL_communities.TL_communities_toggleAllPeerLinkRequestApproval();
            long j = this.e;
            tL_communities_toggleAllPeerLinkRequestApproval.community = s1.h1(j);
            tL_communities_toggleAllPeerLinkRequestApproval.reject = !z;
            this.r = s1.getConnectionsManager().sendRequestTyped(tL_communities_toggleAllPeerLinkRequestApproval, new sc((byte) 0), new gz4(s1, j, xq2Var, (byte) 2));
        }
    }

    public final void g(long j, boolean z) {
        int i;
        int i2;
        this.g.k(j, null);
        this.l--;
        a();
        zq2 zq2Var = this.h;
        if (zq2Var != null) {
            zq2Var.b0();
        }
        if (z) {
            i = 2131751838;
        } else {
            i = 2131751837;
        }
        int i3 = this.d;
        SpannableStringBuilder U2 = ul.U2(fg6.a0(null, null, i, ai3.r(i3, j)));
        yq2 yq2Var = this.i;
        if (yq2Var != null) {
            yq2Var.run();
        }
        this.i = new yq2(this, j, z, (byte) 0);
        nvb nvbVar = this.b;
        Context context = this.a;
        y31 y31Var = new y31(nvbVar, context, false);
        TLObject b2 = qh7.s1(i3).b2(j);
        md0 md0Var = y31Var.a;
        if (b2 != null) {
            md0Var.setCount(1);
            md0Var.b(0, uic.t0, b2);
            i2 = 1;
        } else {
            i2 = 0;
        }
        md0Var.setTranslationX(ul.M(7.0f));
        md0Var.setScaleX(1.333f);
        md0Var.setScaleY(1.333f);
        md0Var.a(false);
        db6 db6Var = y31Var.b;
        db6Var.setSingleLine(false);
        db6Var.setMaxLines(2);
        db6Var.setTextSize(1, 14.0f);
        db6Var.setText(U2);
        if (db6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = ul.M(74 - ((3 - i2) * 12));
            if (fg6.a0) {
                ((ViewGroup.MarginLayoutParams) db6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) db6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (fg6.a0) {
            md0Var.setTranslationX(ul.M(32 - ((i2 - 1) * 12)));
        }
        x31 x31Var = new x31(nvbVar, context, true, true);
        x31Var.e(fg6.M0(2131743482, null));
        x31Var.b = new bu(this, j, (byte) 11);
        x31Var.c = this.i;
        y31Var.setButton(x31Var);
        this.c.b(y31Var, 5000).j();
    }
}
