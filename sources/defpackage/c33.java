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
public final class c33 extends zy0 {
    public final boolean O1;
    public final cz5 P1;
    public TLRPC.InputPeer Q1;
    public final boolean R1;
    public String S1;
    public String T1;
    public SpannableStringBuilder U1;
    public oec V1;
    public final boolean W1;
    public u1 X1;

    public c33(e eVar, TLRPC.Peer peer, long j, boolean z, cz5 cz5Var) {
        super(eVar, false);
        boolean z2;
        int i;
        this.O1 = false;
        this.q1 = 0.26f;
        this.P1 = cz5Var;
        this.R1 = z;
        Context context = this.b.getContext();
        TLRPC.Chat M0 = fg7.s1(this.a).M0(Long.valueOf(-j));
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
        textView.setTypeface(gl.o());
        textView.setText(ve6.M0(2131743100, null));
        aub.X(textView, ctb.Ji, this.H0);
        int M = gl.M(8.0f);
        int i2 = ctb.Fi;
        int v0 = ctb.v0(i2, this.H0);
        int i3 = ctb.d6;
        int o = yn2.o(ctb.w0(null, i3, false), 120);
        rf0 i0 = ctb.i0(M, M, M, M, v0, o, o);
        wtb M2 = aub.M(i2);
        wtb g = aub.g(i3, 120);
        ysb ysbVar = this.H0;
        textView.setBackground(i0);
        aub.j(textView, i0, M2, g, ysbVar);
        ViewGroup viewGroup = this.b;
        if (z2) {
            i = 52;
        } else {
            i = 0;
        }
        viewGroup.addView(textView, uxe.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, i + 12));
        textView.setOnClickListener(new fc1(this, peer, (byte) 26));
        if (z2) {
            o51 o51Var = new o51(this.H0, context, false);
            o51Var.setColor(ctb.w0(null, ctb.r7, false));
            o51Var.d.x(gl.o());
            o51Var.i(ve6.M0(2131748546, null), false, true);
            o51Var.setOnClickListener(new jo0(this, context, o51Var, j, (byte) 1));
            this.b.addView(o51Var, uxe.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
        }
        tb9 tb9Var = this.j1;
        int i4 = this.s0;
        tb9Var.setPadding(i4, 0, i4, gl.M((z2 ? 52 : 0) + 72));
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.j1.setItemAnimator(fd3Var);
        G();
        R0();
        TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
        getgroupcallstreamrtmpurl.peer = fg7.s1(this.a).j1(j);
        getgroupcallstreamrtmpurl.revoke = false;
        ConnectionsManager.getInstance(this.a).sendRequest(getgroupcallstreamrtmpurl, new xe(this, (byte) 16));
    }

    @Override
    public final sb9 B0(tb9 tb9Var) {
        oec oecVar = new oec(tb9Var, getContext(), this.a, 0, true, new o92(this, (byte) 15), this.H0);
        this.V1 = oecVar;
        return oecVar;
    }

    @Override
    public final CharSequence E0() {
        return ve6.M0(2131744083, null);
    }

    @Override
    public final void F() {
        TLRPC.InputPeer inputPeer;
        super.F();
        cz5 cz5Var = this.P1;
        if (cz5Var != null && (inputPeer = this.Q1) != null) {
            cz5Var.a(inputPeer, this.R1, false, true);
        }
    }

    public c33(Context context, int i, TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl, TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl, yv9 yv9Var, d73 d73Var) {
        int i2;
        TLRPC.Chat M0;
        c33 zy0Var = new zy0(context, null, false, false, d73Var);
        zy0Var.O1 = true;
        zy0Var.q1 = 0.126f;
        zy0Var.P1 = null;
        zy0Var.R1 = false;
        long m = bh3.m(getgroupcallstreamrtmpurl.peer);
        boolean z = yv9Var != null && (m >= 0 || ((M0 = fg7.s1(i).M0(Long.valueOf(-m))) != null && M0.creator));
        if (yv9Var != null) {
            zy0Var.W1 = true;
            o51 o51Var = new o51(d73Var, context, true);
            o51Var.i(ve6.M0(2131748548, null), false, true);
            zy0Var.b.addView(o51Var, uxe.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z ? 52 : 0) + 12));
            o51Var.setOnClickListener(new f91(zy0Var, yv9Var, o51Var));
            if (z) {
                o51 o51Var2 = new o51(d73Var, context, false);
                o51Var2.setColor(ctb.w0(null, ctb.r7, false));
                o51Var2.d.x(gl.o());
                o51Var2.i(ve6.M0(2131748546, null), false, true);
                zy0Var = this;
                o51Var2.setOnClickListener(new ae(this, context, d73Var, i, o51Var2, getgroupcallstreamrtmpurl, (byte) 3));
                zy0Var.b.addView(o51Var2, uxe.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
            }
        }
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        zy0Var.j1.setItemAnimator(fd3Var);
        tb9 tb9Var = zy0Var.j1;
        int i3 = zy0Var.s0;
        if (zy0Var.W1) {
            i2 = gl.M(z ? 124.0f : 72.0f);
        } else {
            i2 = 0;
        }
        tb9Var.setPadding(i3, 0, i3, i2);
        zy0Var.G();
        zy0Var.R0();
        zy0Var.S1 = groupcallstreamrtmpurl.url;
        zy0Var.T1 = groupcallstreamrtmpurl.key;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(zy0Var.T1);
        zy0Var.U1 = spannableStringBuilder;
        ?? obj = new Object();
        obj.a |= 256;
        obj.b = 0;
        obj.c = spannableStringBuilder.length();
        zy0Var.U1.setSpan(new vrb(obj, 0), 0, zy0Var.U1.length(), 0);
        zy0Var.V1.O(false);
    }
}
