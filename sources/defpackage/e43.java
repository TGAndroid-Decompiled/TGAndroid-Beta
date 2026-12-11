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
public final class e43 extends wz0 {
    public final boolean O1;
    public final n16 P1;
    public TLRPC.InputPeer Q1;
    public final boolean R1;
    public String S1;
    public String T1;
    public SpannableStringBuilder U1;
    public rhc V1;
    public final boolean W1;
    public u1 X1;

    public e43(e eVar, TLRPC.Peer peer, long j, boolean z, n16 n16Var) {
        super(eVar, false);
        boolean z2;
        int i;
        this.O1 = false;
        this.q1 = 0.26f;
        this.P1 = n16Var;
        this.R1 = z;
        Context context = this.b.getContext();
        TLRPC.Chat M0 = li7.s1(this.a).M0(Long.valueOf(-j));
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
        textView.setTypeface(am.o());
        textView.setText(jh6.M0(2131743027, null));
        hxb.X(textView, jwb.Hi, this.H0);
        int M = am.M(8.0f);
        int i2 = jwb.Di;
        int w0 = jwb.w0(i2, this.H0);
        int i3 = jwb.d6;
        int o = vo2.o(jwb.x0(null, i3, false), 120);
        pg0 i0 = jwb.i0(M, M, M, M, w0, o, o);
        dxb M2 = hxb.M(i2);
        dxb g = hxb.g(i3, 120);
        ewb ewbVar = this.H0;
        textView.setBackground(i0);
        hxb.j(textView, i0, M2, g, ewbVar);
        ViewGroup viewGroup = this.b;
        if (z2) {
            i = 52;
        } else {
            i = 0;
        }
        viewGroup.addView(textView, b1f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, i + 12));
        textView.setOnClickListener(new cd1(this, peer, (byte) 26));
        if (z2) {
            l61 l61Var = new l61(this.H0, context, false);
            l61Var.setColor(jwb.x0(null, jwb.r7, false));
            l61Var.d.x(am.o());
            l61Var.i(jh6.M0(2131748527, null), false, true);
            l61Var.setOnClickListener(new hp0(this, context, l61Var, j, (byte) 1));
            this.b.addView(l61Var, b1f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
        }
        ye9 ye9Var = this.j1;
        int i4 = this.s0;
        ye9Var.setPadding(i4, 0, i4, am.M((z2 ? 52 : 0) + 72));
        he3 he3Var = new he3();
        he3Var.m = false;
        he3Var.C = false;
        he3Var.o(r63.h);
        he3Var.n(350L);
        this.j1.setItemAnimator(he3Var);
        F();
        R0();
        TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
        getgroupcallstreamrtmpurl.peer = li7.s1(this.a).j1(j);
        getgroupcallstreamrtmpurl.revoke = false;
        ConnectionsManager.getInstance(this.a).sendRequest(getgroupcallstreamrtmpurl, new sf(this, (byte) 16));
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(ye9Var, getContext(), this.a, 0, true, new ia2(this, (byte) 15), this.H0);
        this.V1 = rhcVar;
        return rhcVar;
    }

    @Override
    public final void E() {
        TLRPC.InputPeer inputPeer;
        super.E();
        n16 n16Var = this.P1;
        if (n16Var != null && (inputPeer = this.Q1) != null) {
            n16Var.a(inputPeer, this.R1, false, true);
        }
    }

    @Override
    public final CharSequence E0() {
        return jh6.M0(2131744010, null);
    }

    public e43(Context context, int i, TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl, TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl, yn9 yn9Var, e83 e83Var) {
        int i2;
        TLRPC.Chat M0;
        e43 wz0Var = new wz0(context, null, false, false, e83Var);
        wz0Var.O1 = true;
        wz0Var.q1 = 0.126f;
        wz0Var.P1 = null;
        wz0Var.R1 = false;
        long m = fi3.m(getgroupcallstreamrtmpurl.peer);
        boolean z = yn9Var != null && (m >= 0 || ((M0 = li7.s1(i).M0(Long.valueOf(-m))) != null && M0.creator));
        if (yn9Var != null) {
            wz0Var.W1 = true;
            l61 l61Var = new l61(e83Var, context, true);
            l61Var.i(jh6.M0(2131748529, null), false, true);
            wz0Var.b.addView(l61Var, b1f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z ? 52 : 0) + 12));
            l61Var.setOnClickListener(new u81(wz0Var, yn9Var, l61Var));
            if (z) {
                l61 l61Var2 = new l61(e83Var, context, false);
                l61Var2.setColor(jwb.x0(null, jwb.r7, false));
                l61Var2.d.x(am.o());
                l61Var2.i(jh6.M0(2131748527, null), false, true);
                wz0Var = this;
                l61Var2.setOnClickListener(new ue(this, context, e83Var, i, l61Var2, getgroupcallstreamrtmpurl, (byte) 3));
                wz0Var.b.addView(l61Var2, b1f.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
            }
        }
        he3 he3Var = new he3();
        he3Var.m = false;
        he3Var.C = false;
        he3Var.o(r63.h);
        he3Var.n(350L);
        wz0Var.j1.setItemAnimator(he3Var);
        ye9 ye9Var = wz0Var.j1;
        int i3 = wz0Var.s0;
        if (wz0Var.W1) {
            i2 = am.M(z ? 124.0f : 72.0f);
        } else {
            i2 = 0;
        }
        ye9Var.setPadding(i3, 0, i3, i2);
        wz0Var.F();
        wz0Var.R0();
        wz0Var.S1 = groupcallstreamrtmpurl.url;
        wz0Var.T1 = groupcallstreamrtmpurl.key;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wz0Var.T1);
        wz0Var.U1 = spannableStringBuilder;
        ?? obj = new Object();
        obj.a |= 256;
        obj.b = 0;
        obj.c = spannableStringBuilder.length();
        wz0Var.U1.setSpan(new cvb(obj, 0), 0, wz0Var.U1.length(), 0);
        wz0Var.V1.O(false);
    }
}
