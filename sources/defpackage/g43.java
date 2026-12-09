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
public final class g43 extends wz0 {
    public final boolean O1;
    public final p16 P1;
    public TLRPC.InputPeer Q1;
    public final boolean R1;
    public String S1;
    public String T1;
    public SpannableStringBuilder U1;
    public bic V1;
    public final boolean W1;
    public u1 X1;

    public g43(e eVar, TLRPC.Peer peer, long j, boolean z, p16 p16Var) {
        super(eVar, false);
        boolean z2;
        int i;
        this.O1 = false;
        this.q1 = 0.26f;
        this.P1 = p16Var;
        this.R1 = z;
        Context context = this.b.getContext();
        TLRPC.Chat M0 = xi7.s1(this.a).M0(Long.valueOf(-j));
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
        textView.setText(kh6.M0(2131743041, null));
        lxb.X(textView, nwb.Hi, this.H0);
        int M = bm.M(8.0f);
        int i2 = nwb.Di;
        int w0 = nwb.w0(i2, this.H0);
        int i3 = nwb.d6;
        int o = vo2.o(nwb.x0(null, i3, false), 120);
        pg0 i0 = nwb.i0(M, M, M, M, w0, o, o);
        hxb M2 = lxb.M(i2);
        hxb g = lxb.g(i3, 120);
        iwb iwbVar = this.H0;
        textView.setBackground(i0);
        lxb.j(textView, i0, M2, g, iwbVar);
        ViewGroup viewGroup = this.b;
        if (z2) {
            i = 52;
        } else {
            i = 0;
        }
        viewGroup.addView(textView, k1f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, i + 12));
        textView.setOnClickListener(new cd1(this, peer, (byte) 26));
        if (z2) {
            l61 l61Var = new l61(this.H0, context, false);
            l61Var.setColor(nwb.x0(null, nwb.r7, false));
            l61Var.d.x(bm.o());
            l61Var.i(kh6.M0(2131748535, null), false, true);
            l61Var.setOnClickListener(new gp0(this, context, l61Var, j, (byte) 1));
            this.b.addView(l61Var, k1f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
        }
        hf9 hf9Var = this.j1;
        int i4 = this.s0;
        hf9Var.setPadding(i4, 0, i4, bm.M((z2 ? 52 : 0) + 72));
        je3 je3Var = new je3();
        je3Var.m = false;
        je3Var.C = false;
        je3Var.o(t63.h);
        je3Var.n(350L);
        this.j1.setItemAnimator(je3Var);
        G();
        R0();
        TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
        getgroupcallstreamrtmpurl.peer = xi7.s1(this.a).j1(j);
        getgroupcallstreamrtmpurl.revoke = false;
        ConnectionsManager.getInstance(this.a).sendRequest(getgroupcallstreamrtmpurl, new tf(this, (byte) 16));
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(hf9Var, getContext(), this.a, 0, true, new ka2(this, (byte) 15), this.H0);
        this.V1 = bicVar;
        return bicVar;
    }

    @Override
    public final CharSequence E0() {
        return kh6.M0(2131744024, null);
    }

    @Override
    public final void F() {
        TLRPC.InputPeer inputPeer;
        super.F();
        p16 p16Var = this.P1;
        if (p16Var != null && (inputPeer = this.Q1) != null) {
            p16Var.a(inputPeer, this.R1, false, true);
        }
    }

    public g43(Context context, int i, TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl, TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl, jp9 jp9Var, g83 g83Var) {
        int i2;
        TLRPC.Chat M0;
        g43 wz0Var = new wz0(context, null, false, false, g83Var);
        wz0Var.O1 = true;
        wz0Var.q1 = 0.126f;
        wz0Var.P1 = null;
        wz0Var.R1 = false;
        long m = gi3.m(getgroupcallstreamrtmpurl.peer);
        boolean z = jp9Var != null && (m >= 0 || ((M0 = xi7.s1(i).M0(Long.valueOf(-m))) != null && M0.creator));
        if (jp9Var != null) {
            wz0Var.W1 = true;
            l61 l61Var = new l61(g83Var, context, true);
            l61Var.i(kh6.M0(2131748537, null), false, true);
            wz0Var.b.addView(l61Var, k1f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z ? 52 : 0) + 12));
            l61Var.setOnClickListener(new u81(wz0Var, jp9Var, l61Var));
            if (z) {
                l61 l61Var2 = new l61(g83Var, context, false);
                l61Var2.setColor(nwb.x0(null, nwb.r7, false));
                l61Var2.d.x(bm.o());
                l61Var2.i(kh6.M0(2131748535, null), false, true);
                wz0Var = this;
                l61Var2.setOnClickListener(new ve(this, context, g83Var, i, l61Var2, getgroupcallstreamrtmpurl, (byte) 3));
                wz0Var.b.addView(l61Var2, k1f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
            }
        }
        je3 je3Var = new je3();
        je3Var.m = false;
        je3Var.C = false;
        je3Var.o(t63.h);
        je3Var.n(350L);
        wz0Var.j1.setItemAnimator(je3Var);
        hf9 hf9Var = wz0Var.j1;
        int i3 = wz0Var.s0;
        if (wz0Var.W1) {
            i2 = bm.M(z ? 124.0f : 72.0f);
        } else {
            i2 = 0;
        }
        hf9Var.setPadding(i3, 0, i3, i2);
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
        wz0Var.U1.setSpan(new gvb(obj, 0), 0, wz0Var.U1.length(), 0);
        wz0Var.V1.O(false);
    }
}
