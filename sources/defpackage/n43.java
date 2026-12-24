package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tlgen.TLMethod_phone_getGroupCallStreamRtmpUrl;
import org.telegram.ui.ActionBar.e;
public final class n43 extends sz0 {
    public final boolean O1;
    public final z26 P1;
    public TLRPC.InputPeer Q1;
    public final boolean R1;
    public String S1;
    public String T1;
    public SpannableStringBuilder U1;
    public jmc V1;
    public final boolean W1;
    public u1 X1;

    public n43(e eVar, TLRPC.Peer peer, long j, boolean z, z26 z26Var) {
        super(eVar, false);
        boolean z2;
        int i;
        this.O1 = false;
        this.q1 = 0.26f;
        this.P1 = z26Var;
        this.R1 = z;
        Context context = this.b.getContext();
        TLRPC.Chat M0 = pk7.u1(this.a).M0(Long.valueOf(-j));
        if (M0 != null && M0.creator) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.W1 = true;
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setText(wi6.M0(2131742929, null));
        r1c.X(textView, p0c.Bi, this.H0);
        int M = bm.M(8.0f);
        int i2 = p0c.xi;
        int u0 = p0c.u0(i2, this.H0);
        int i3 = p0c.X5;
        int p = fp2.p(p0c.v0(null, i3, false), 120);
        tx9 h0 = p0c.h0(M, M, M, M, u0, p, p);
        n1c M2 = r1c.M(i2);
        n1c g = r1c.g(i3, 120);
        k0c k0cVar = this.H0;
        textView.setBackground(h0);
        r1c.j(textView, h0, M2, g, k0cVar);
        ViewGroup viewGroup = this.b;
        if (z2) {
            i = 52;
        } else {
            i = 0;
        }
        viewGroup.addView(textView, n6f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, i + 12));
        textView.setOnClickListener(new cd1(this, peer, (byte) 26));
        if (z2) {
            l61 l61Var = new l61(this.H0, context, false);
            l61Var.setColor(p0c.v0(null, p0c.l7, false));
            l61Var.d.x(bm.o());
            l61Var.i(wi6.M0(2131748469, null), false, true);
            l61Var.setOnClickListener(new fp0(this, context, l61Var, j, (byte) 1));
            this.b.addView(l61Var, n6f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
        }
        bi9 bi9Var = this.j1;
        int i4 = this.s0;
        bi9Var.setPadding(i4, 0, i4, bm.M((z2 ? 52 : 0) + 72));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(a73.h);
        qe3Var.n(350L);
        this.j1.setItemAnimator(qe3Var);
        F();
        S0();
        TLMethod_phone_getGroupCallStreamRtmpUrl tLMethod_phone_getGroupCallStreamRtmpUrl = new TLMethod_phone_getGroupCallStreamRtmpUrl();
        tLMethod_phone_getGroupCallStreamRtmpUrl.peer = pk7.u1(this.a).l1(j);
        tLMethod_phone_getGroupCallStreamRtmpUrl.revoke = false;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_phone_getGroupCallStreamRtmpUrl, new tf(this, (byte) 16));
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(bi9Var, getContext(), this.a, 0, true, new ka2(this, (byte) 15), this.H0);
        this.V1 = jmcVar;
        return jmcVar;
    }

    @Override
    public final void E() {
        TLRPC.InputPeer inputPeer;
        super.E();
        z26 z26Var = this.P1;
        if (z26Var != null && (inputPeer = this.Q1) != null) {
            z26Var.a(inputPeer, this.R1, false, true);
        }
    }

    @Override
    public final CharSequence F0() {
        return wi6.M0(2131743915, null);
    }

    public n43(Context context, int i, TLMethod_phone_getGroupCallStreamRtmpUrl tLMethod_phone_getGroupCallStreamRtmpUrl, TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl, co9 co9Var, n83 n83Var) {
        int i2;
        TLRPC.Chat M0;
        n43 sz0Var = new sz0(context, (e) null, false, false, (k0c) n83Var);
        sz0Var.O1 = true;
        sz0Var.q1 = 0.126f;
        sz0Var.P1 = null;
        sz0Var.R1 = false;
        long m = qi3.m(tLMethod_phone_getGroupCallStreamRtmpUrl.peer);
        boolean z = co9Var != null && (m >= 0 || ((M0 = pk7.u1(i).M0(Long.valueOf(-m))) != null && M0.creator));
        if (co9Var != null) {
            sz0Var.W1 = true;
            l61 l61Var = new l61(n83Var, context, true);
            l61Var.i(wi6.M0(2131748471, null), false, true);
            sz0Var.b.addView(l61Var, n6f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z ? 52 : 0) + 12));
            l61Var.setOnClickListener(new u81(sz0Var, co9Var, l61Var));
            if (z) {
                l61 l61Var2 = new l61(n83Var, context, false);
                l61Var2.setColor(p0c.v0(null, p0c.l7, false));
                l61Var2.d.x(bm.o());
                l61Var2.i(wi6.M0(2131748469, null), false, true);
                sz0Var = this;
                l61Var2.setOnClickListener(new ve(this, context, i, n83Var, l61Var2, tLMethod_phone_getGroupCallStreamRtmpUrl, (byte) 3));
                sz0Var.b.addView(l61Var2, n6f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
            }
        }
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(a73.h);
        qe3Var.n(350L);
        sz0Var.j1.setItemAnimator(qe3Var);
        bi9 bi9Var = sz0Var.j1;
        int i3 = sz0Var.s0;
        if (sz0Var.W1) {
            i2 = bm.M(z ? 124.0f : 72.0f);
        } else {
            i2 = 0;
        }
        bi9Var.setPadding(i3, 0, i3, i2);
        sz0Var.F();
        sz0Var.S0();
        sz0Var.S1 = groupcallstreamrtmpurl.url;
        sz0Var.T1 = groupcallstreamrtmpurl.key;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sz0Var.T1);
        sz0Var.U1 = spannableStringBuilder;
        ?? obj = new Object();
        obj.a |= 256;
        obj.b = 0;
        obj.c = spannableStringBuilder.length();
        sz0Var.U1.setSpan(new hzb(obj, 0), 0, sz0Var.U1.length(), 0);
        sz0Var.V1.O(false);
    }
}
