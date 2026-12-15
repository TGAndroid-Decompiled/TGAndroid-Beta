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
public final class r43 extends wz0 {
    public final boolean O1;
    public final l26 P1;
    public TLRPC.InputPeer Q1;
    public final boolean R1;
    public String S1;
    public String T1;
    public SpannableStringBuilder U1;
    public rjc V1;
    public final boolean W1;
    public u1 X1;

    public r43(e eVar, TLRPC.Peer peer, long j, boolean z, l26 l26Var) {
        super(eVar, false);
        boolean z2;
        int i;
        this.O1 = false;
        this.q1 = 0.26f;
        this.P1 = l26Var;
        this.R1 = z;
        Context context = this.b.getContext();
        TLRPC.Chat M0 = lj7.s1(this.a).M0(Long.valueOf(-j));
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
        textView.setText(hi6.M0(2131743010, null));
        ezb.X(textView, cyb.Bi, this.H0);
        int M = bm.M(8.0f);
        int i2 = cyb.xi;
        int u0 = cyb.u0(i2, this.H0);
        int i3 = cyb.X5;
        int o = hp2.o(cyb.v0(null, i3, false), 120);
        wv9 g0 = cyb.g0(M, M, M, M, u0, o, o);
        azb M2 = ezb.M(i2);
        azb g = ezb.g(i3, 120);
        yxb yxbVar = this.H0;
        textView.setBackground(g0);
        ezb.j(textView, g0, M2, g, yxbVar);
        ViewGroup viewGroup = this.b;
        if (z2) {
            i = 52;
        } else {
            i = 0;
        }
        viewGroup.addView(textView, h3f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, i + 12));
        textView.setOnClickListener(new fd1(this, peer, (byte) 26));
        if (z2) {
            o61 o61Var = new o61(this.H0, context, false);
            o61Var.setColor(cyb.v0(null, cyb.l7, false));
            o61Var.d.x(bm.o());
            o61Var.i(hi6.M0(2131748518, null), false, true);
            o61Var.setOnClickListener(new hp0(this, context, o61Var, j, (byte) 1));
            this.b.addView(o61Var, h3f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
        }
        dg9 dg9Var = this.j1;
        int i4 = this.s0;
        dg9Var.setPadding(i4, 0, i4, bm.M((z2 ? 52 : 0) + 72));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        G();
        R0();
        TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
        getgroupcallstreamrtmpurl.peer = lj7.s1(this.a).j1(j);
        getgroupcallstreamrtmpurl.revoke = false;
        ConnectionsManager.getInstance(this.a).sendRequest(getgroupcallstreamrtmpurl, new tf(this, (byte) 16));
    }

    @Override
    public final cg9 B0(dg9 dg9Var) {
        rjc rjcVar = new rjc(dg9Var, getContext(), this.a, 0, true, new la2(this, (byte) 15), this.H0);
        this.V1 = rjcVar;
        return rjcVar;
    }

    @Override
    public final CharSequence E0() {
        return hi6.M0(2131743994, null);
    }

    @Override
    public final void F() {
        TLRPC.InputPeer inputPeer;
        super.F();
        l26 l26Var = this.P1;
        if (l26Var != null && (inputPeer = this.Q1) != null) {
            l26Var.a(inputPeer, this.R1, false, true);
        }
    }

    public r43(Context context, int i, TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl, TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl, to9 to9Var, s83 s83Var) {
        int i2;
        TLRPC.Chat M0;
        r43 wz0Var = new wz0(context, null, false, false, s83Var);
        wz0Var.O1 = true;
        wz0Var.q1 = 0.126f;
        wz0Var.P1 = null;
        wz0Var.R1 = false;
        long m = si3.m(getgroupcallstreamrtmpurl.peer);
        boolean z = to9Var != null && (m >= 0 || ((M0 = lj7.s1(i).M0(Long.valueOf(-m))) != null && M0.creator));
        if (to9Var != null) {
            wz0Var.W1 = true;
            o61 o61Var = new o61(s83Var, context, true);
            o61Var.i(hi6.M0(2131748520, null), false, true);
            wz0Var.b.addView(o61Var, h3f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z ? 52 : 0) + 12));
            o61Var.setOnClickListener(new x81(wz0Var, to9Var, o61Var));
            if (z) {
                o61 o61Var2 = new o61(s83Var, context, false);
                o61Var2.setColor(cyb.v0(null, cyb.l7, false));
                o61Var2.d.x(bm.o());
                o61Var2.i(hi6.M0(2131748518, null), false, true);
                wz0Var = this;
                o61Var2.setOnClickListener(new ve(this, context, s83Var, i, o61Var2, getgroupcallstreamrtmpurl, (byte) 3));
                wz0Var.b.addView(o61Var2, h3f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
            }
        }
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        wz0Var.j1.setItemAnimator(ve3Var);
        dg9 dg9Var = wz0Var.j1;
        int i3 = wz0Var.s0;
        if (wz0Var.W1) {
            i2 = bm.M(z ? 124.0f : 72.0f);
        } else {
            i2 = 0;
        }
        dg9Var.setPadding(i3, 0, i3, i2);
        wz0Var.G();
        wz0Var.R0();
        wz0Var.S1 = groupcallstreamrtmpurl.url;
        wz0Var.T1 = groupcallstreamrtmpurl.key;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wz0Var.T1);
        wz0Var.U1 = spannableStringBuilder;
        ?? obj = new Object();
        obj.a |= 256;
        obj.b = 0;
        obj.c = spannableStringBuilder.length();
        wz0Var.U1.setSpan(new wwb(obj, 0), 0, wz0Var.U1.length(), 0);
        wz0Var.V1.O(false);
    }
}
