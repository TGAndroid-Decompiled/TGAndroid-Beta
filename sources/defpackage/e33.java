package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
public final class e33 extends nz0 {
    public final boolean S1;
    public final vx5 T1;
    public TLRPC.InputPeer U1;
    public final boolean V1;
    public String W1;
    public String X1;
    public SpannableStringBuilder Y1;
    public ncc Z1;
    public final boolean a2;
    public u1 b2;

    public e33(e eVar, TLRPC.Peer peer, long j, boolean z, vx5 vx5Var) {
        super(eVar, false);
        boolean z2;
        int i;
        this.S1 = false;
        this.u1 = 0.26f;
        this.T1 = vx5Var;
        this.V1 = z;
        Context context = this.b.getContext();
        TLRPC.Chat N0 = ye7.t1(this.a).N0(Long.valueOf(-j));
        if (N0 != null && N0.creator) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.a2 = true;
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hm.o());
        textView.setText(nd6.M0(2131743076, null));
        asb.X(textView, brb.Ji, this.J0);
        int L = hm.L(8.0f);
        int i2 = brb.Fi;
        int v0 = brb.v0(i2, this.J0);
        int i3 = brb.d6;
        int p = co2.p(brb.w0(null, i3, false), 120);
        hg0 i0 = brb.i0(L, L, L, L, v0, p, p);
        wrb M = asb.M(i2);
        wrb g = asb.g(i3, 120);
        wqb wqbVar = this.J0;
        textView.setBackground(i0);
        asb.j(textView, i0, M, g, wqbVar);
        ViewGroup viewGroup = this.b;
        if (z2) {
            i = 52;
        } else {
            i = 0;
        }
        viewGroup.addView(textView, dve.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, i + 12));
        textView.setOnClickListener(new tc1(this, peer, (byte) 26));
        if (z2) {
            c61 c61Var = new c61(this.J0, context, false);
            c61Var.setColor(brb.w0(null, brb.r7, false));
            c61Var.d.x(hm.o());
            c61Var.i(nd6.M0(2131748522, null), false, true);
            c61Var.setOnClickListener(new yo0(this, context, c61Var, j, (byte) 1));
            this.b.addView(c61Var, dve.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
        }
        u99 u99Var = this.n1;
        int i4 = this.u0;
        u99Var.setPadding(i4, 0, i4, hm.L((z2 ? 52 : 0) + 72));
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        hd3Var.o(r53.h);
        hd3Var.n(350L);
        this.n1.setItemAnimator(hd3Var);
        J();
        X0();
        TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
        getgroupcallstreamrtmpurl.peer = ye7.t1(this.a).k1(j);
        getgroupcallstreamrtmpurl.revoke = false;
        ConnectionsManager.getInstance(this.a).sendRequest(getgroupcallstreamrtmpurl, new zf(this, (byte) 16));
    }

    @Override
    public final void H() {
        TLRPC.InputPeer inputPeer;
        super.H();
        vx5 vx5Var = this.T1;
        if (vx5Var != null && (inputPeer = this.U1) != null) {
            vx5Var.a(inputPeer, this.V1, false, true);
        }
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(u99Var, getContext(), this.a, 0, true, new q92(this, (byte) 15), this.J0);
        this.Z1 = nccVar;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        return nd6.M0(2131744059, null);
    }

    public e33(Context context, int i, TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl, TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl, xt9 xt9Var, f73 f73Var) {
        int i2;
        TLRPC.Chat N0;
        e33 nz0Var = new nz0(context, null, false, false, f73Var);
        nz0Var.S1 = true;
        nz0Var.u1 = 0.126f;
        nz0Var.T1 = null;
        nz0Var.V1 = false;
        long m = fh3.m(getgroupcallstreamrtmpurl.peer);
        boolean z = xt9Var != null && (m >= 0 || ((N0 = ye7.t1(i).N0(Long.valueOf(-m))) != null && N0.creator));
        if (xt9Var != null) {
            nz0Var.a2 = true;
            c61 c61Var = new c61(f73Var, context, true);
            c61Var.i(nd6.M0(2131748524, null), false, true);
            nz0Var.b.addView(c61Var, dve.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z ? 52 : 0) + 12));
            c61Var.setOnClickListener(new l81(nz0Var, xt9Var, c61Var));
            if (z) {
                c61 c61Var2 = new c61(f73Var, context, false);
                c61Var2.setColor(brb.w0(null, brb.r7, false));
                c61Var2.d.x(hm.o());
                c61Var2.i(nd6.M0(2131748522, null), false, true);
                nz0Var = this;
                c61Var2.setOnClickListener(new bf(this, context, f73Var, i, c61Var2, getgroupcallstreamrtmpurl, (byte) 3));
                nz0Var.b.addView(c61Var2, dve.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
            }
        }
        hd3 hd3Var = new hd3();
        hd3Var.m = false;
        hd3Var.C = false;
        hd3Var.o(r53.h);
        hd3Var.n(350L);
        nz0Var.n1.setItemAnimator(hd3Var);
        u99 u99Var = nz0Var.n1;
        int i3 = nz0Var.u0;
        if (nz0Var.a2) {
            i2 = hm.L(z ? 124.0f : 72.0f);
        } else {
            i2 = 0;
        }
        u99Var.setPadding(i3, 0, i3, i2);
        nz0Var.J();
        nz0Var.X0();
        nz0Var.W1 = groupcallstreamrtmpurl.url;
        nz0Var.X1 = groupcallstreamrtmpurl.key;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nz0Var.X1);
        nz0Var.Y1 = spannableStringBuilder;
        ?? obj = new Object();
        obj.a |= 256;
        obj.b = 0;
        obj.c = spannableStringBuilder.length();
        nz0Var.Y1.setSpan(new tpb(obj, 0), 0, nz0Var.Y1.length(), 0);
        nz0Var.Z1.O(false);
    }
}
