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
public final class a43 extends rz0 {
    public final boolean O1;
    public final l06 P1;
    public TLRPC.InputPeer Q1;
    public final boolean R1;
    public String S1;
    public String T1;
    public SpannableStringBuilder U1;
    public hhc V1;
    public final boolean W1;
    public u1 X1;

    public a43(e eVar, TLRPC.Peer peer, long j, boolean z, l06 l06Var) {
        super(eVar, false);
        boolean z2;
        int i;
        this.O1 = false;
        this.q1 = 0.26f;
        this.P1 = l06Var;
        this.R1 = z;
        Context context = this.b.getContext();
        TLRPC.Chat M0 = qh7.s1(this.a).M0(Long.valueOf(-j));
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
        textView.setTypeface(ul.o());
        textView.setText(fg6.M0(2131743050, null));
        qwb.X(textView, svb.Hi, this.H0);
        int M = ul.M(8.0f);
        int i2 = svb.Di;
        int w0 = svb.w0(i2, this.H0);
        int i3 = svb.d6;
        int o = qo2.o(svb.x0(null, i3, false), 120);
        kg0 i0 = svb.i0(M, M, M, M, w0, o, o);
        mwb M2 = qwb.M(i2);
        mwb g = qwb.g(i3, 120);
        nvb nvbVar = this.H0;
        textView.setBackground(i0);
        qwb.j(textView, i0, M2, g, nvbVar);
        ViewGroup viewGroup = this.b;
        if (z2) {
            i = 52;
        } else {
            i = 0;
        }
        viewGroup.addView(textView, n0f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, i + 12));
        textView.setOnClickListener(new xc1(this, peer, (byte) 26));
        if (z2) {
            g61 g61Var = new g61(this.H0, context, false);
            g61Var.setColor(svb.x0(null, svb.r7, false));
            g61Var.d.x(ul.o());
            g61Var.i(fg6.M0(2131748544, null), false, true);
            g61Var.setOnClickListener(new bp0(this, context, g61Var, j, (byte) 1));
            this.b.addView(g61Var, n0f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
        }
        ce9 ce9Var = this.j1;
        int i4 = this.s0;
        ce9Var.setPadding(i4, 0, i4, ul.M((z2 ? 52 : 0) + 72));
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63.h);
        ee3Var.n(350L);
        this.j1.setItemAnimator(ee3Var);
        F();
        R0();
        TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
        getgroupcallstreamrtmpurl.peer = qh7.s1(this.a).j1(j);
        getgroupcallstreamrtmpurl.revoke = false;
        ConnectionsManager.getInstance(this.a).sendRequest(getgroupcallstreamrtmpurl, new nf(this, (byte) 16));
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(ce9Var, getContext(), this.a, 0, true, new ga2(this, (byte) 15), this.H0);
        this.V1 = hhcVar;
        return hhcVar;
    }

    @Override
    public final void E() {
        TLRPC.InputPeer inputPeer;
        super.E();
        l06 l06Var = this.P1;
        if (l06Var != null && (inputPeer = this.Q1) != null) {
            l06Var.a(inputPeer, this.R1, false, true);
        }
    }

    @Override
    public final CharSequence E0() {
        return fg6.M0(2131744033, null);
    }

    public a43(Context context, int i, TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl, TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl, iy9 iy9Var, b83 b83Var) {
        int i2;
        TLRPC.Chat M0;
        a43 rz0Var = new rz0(context, null, false, false, b83Var);
        rz0Var.O1 = true;
        rz0Var.q1 = 0.126f;
        rz0Var.P1 = null;
        rz0Var.R1 = false;
        long m = ai3.m(getgroupcallstreamrtmpurl.peer);
        boolean z = iy9Var != null && (m >= 0 || ((M0 = qh7.s1(i).M0(Long.valueOf(-m))) != null && M0.creator));
        if (iy9Var != null) {
            rz0Var.W1 = true;
            g61 g61Var = new g61(b83Var, context, true);
            g61Var.i(fg6.M0(2131748546, null), false, true);
            rz0Var.b.addView(g61Var, n0f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z ? 52 : 0) + 12));
            g61Var.setOnClickListener(new x91(rz0Var, iy9Var, g61Var));
            if (z) {
                g61 g61Var2 = new g61(b83Var, context, false);
                g61Var2.setColor(svb.x0(null, svb.r7, false));
                g61Var2.d.x(ul.o());
                g61Var2.i(fg6.M0(2131748544, null), false, true);
                rz0Var = this;
                g61Var2.setOnClickListener(new pe(this, context, b83Var, i, g61Var2, getgroupcallstreamrtmpurl, (byte) 3));
                rz0Var.b.addView(g61Var2, n0f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
            }
        }
        ee3 ee3Var = new ee3();
        ee3Var.m = false;
        ee3Var.C = false;
        ee3Var.o(n63.h);
        ee3Var.n(350L);
        rz0Var.j1.setItemAnimator(ee3Var);
        ce9 ce9Var = rz0Var.j1;
        int i3 = rz0Var.s0;
        if (rz0Var.W1) {
            i2 = ul.M(z ? 124.0f : 72.0f);
        } else {
            i2 = 0;
        }
        ce9Var.setPadding(i3, 0, i3, i2);
        rz0Var.F();
        rz0Var.R0();
        rz0Var.S1 = groupcallstreamrtmpurl.url;
        rz0Var.T1 = groupcallstreamrtmpurl.key;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rz0Var.T1);
        rz0Var.U1 = spannableStringBuilder;
        ?? obj = new Object();
        obj.a |= 256;
        obj.b = 0;
        obj.c = spannableStringBuilder.length();
        rz0Var.U1.setSpan(new kub(obj, 0), 0, rz0Var.U1.length(), 0);
        rz0Var.V1.O(false);
    }
}
