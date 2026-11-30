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
public final class h23 extends oy0 {
    public final boolean S1;
    public final ax5 T1;
    public TLRPC.InputPeer U1;
    public final boolean V1;
    public String W1;
    public String X1;
    public SpannableStringBuilder Y1;
    public ccc Z1;
    public final boolean a2;
    public u1 b2;

    public h23(e eVar, TLRPC.Peer peer, long j, boolean z, ax5 ax5Var) {
        super(eVar, false);
        boolean z2;
        int i;
        this.S1 = false;
        this.u1 = 0.26f;
        this.T1 = ax5Var;
        this.V1 = z;
        Context context = this.b.getContext();
        TLRPC.Chat M0 = ce7.s1(this.a).M0(Long.valueOf(-j));
        if (M0 != null && M0.creator) {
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
        textView.setTypeface(gl.o());
        textView.setText(sc6.M0(2131743100, null));
        nrb.X(textView, pqb.Ji, this.J0);
        int M = gl.M(8.0f);
        int i2 = pqb.Fi;
        int v0 = pqb.v0(i2, this.J0);
        int i3 = pqb.d6;
        int o = en2.o(pqb.w0(null, i3, false), 120);
        hf0 i0 = pqb.i0(M, M, M, M, v0, o, o);
        jrb M2 = nrb.M(i2);
        jrb g = nrb.g(i3, 120);
        kqb kqbVar = this.J0;
        textView.setBackground(i0);
        nrb.j(textView, i0, M2, g, kqbVar);
        ViewGroup viewGroup = this.b;
        if (z2) {
            i = 52;
        } else {
            i = 0;
        }
        viewGroup.addView(textView, que.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, i + 12));
        textView.setOnClickListener(new ub1(this, peer, (byte) 26));
        if (z2) {
            d51 d51Var = new d51(this.J0, context, false);
            d51Var.setColor(pqb.w0(null, pqb.r7, false));
            d51Var.d.x(gl.o());
            d51Var.i(sc6.M0(2131748546, null), false, true);
            d51Var.setOnClickListener(new yn0(this, context, d51Var, j, (byte) 1));
            this.b.addView(d51Var, que.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
        }
        l99 l99Var = this.n1;
        int i4 = this.u0;
        l99Var.setPadding(i4, 0, i4, gl.M((z2 ? 52 : 0) + 72));
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        ic3Var.o(t43.h);
        ic3Var.n(350L);
        this.n1.setItemAnimator(ic3Var);
        J();
        X0();
        TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
        getgroupcallstreamrtmpurl.peer = ce7.s1(this.a).j1(j);
        getgroupcallstreamrtmpurl.revoke = false;
        ConnectionsManager.getInstance(this.a).sendRequest(getgroupcallstreamrtmpurl, new xe(this, (byte) 16));
    }

    @Override
    public final void H() {
        TLRPC.InputPeer inputPeer;
        super.H();
        ax5 ax5Var = this.T1;
        if (ax5Var != null && (inputPeer = this.U1) != null) {
            ax5Var.a(inputPeer, this.V1, false, true);
        }
    }

    @Override
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(l99Var, getContext(), this.a, 0, true, new t82(this, (byte) 15), this.J0);
        this.Z1 = cccVar;
        return cccVar;
    }

    @Override
    public final CharSequence K0() {
        return sc6.M0(2131744083, null);
    }

    public h23(Context context, int i, TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl, TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl, tw9 tw9Var, g63 g63Var) {
        int i2;
        TLRPC.Chat M0;
        h23 oy0Var = new oy0(context, null, false, false, g63Var);
        oy0Var.S1 = true;
        oy0Var.u1 = 0.126f;
        oy0Var.T1 = null;
        oy0Var.V1 = false;
        long m = fg3.m(getgroupcallstreamrtmpurl.peer);
        boolean z = tw9Var != null && (m >= 0 || ((M0 = ce7.s1(i).M0(Long.valueOf(-m))) != null && M0.creator));
        if (tw9Var != null) {
            oy0Var.a2 = true;
            d51 d51Var = new d51(g63Var, context, true);
            d51Var.i(sc6.M0(2131748548, null), false, true);
            oy0Var.b.addView(d51Var, que.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z ? 52 : 0) + 12));
            d51Var.setOnClickListener(new t81(oy0Var, tw9Var, d51Var));
            if (z) {
                d51 d51Var2 = new d51(g63Var, context, false);
                d51Var2.setColor(pqb.w0(null, pqb.r7, false));
                d51Var2.d.x(gl.o());
                d51Var2.i(sc6.M0(2131748546, null), false, true);
                oy0Var = this;
                d51Var2.setOnClickListener(new ae(this, context, g63Var, i, d51Var2, getgroupcallstreamrtmpurl, (byte) 3));
                oy0Var.b.addView(d51Var2, que.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
            }
        }
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        ic3Var.o(t43.h);
        ic3Var.n(350L);
        oy0Var.n1.setItemAnimator(ic3Var);
        l99 l99Var = oy0Var.n1;
        int i3 = oy0Var.u0;
        if (oy0Var.a2) {
            i2 = gl.M(z ? 124.0f : 72.0f);
        } else {
            i2 = 0;
        }
        l99Var.setPadding(i3, 0, i3, i2);
        oy0Var.J();
        oy0Var.X0();
        oy0Var.W1 = groupcallstreamrtmpurl.url;
        oy0Var.X1 = groupcallstreamrtmpurl.key;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oy0Var.X1);
        oy0Var.Y1 = spannableStringBuilder;
        ?? obj = new Object();
        obj.a |= 256;
        obj.b = 0;
        obj.c = spannableStringBuilder.length();
        oy0Var.Y1.setSpan(new ipb(obj, 0), 0, oy0Var.Y1.length(), 0);
        oy0Var.Z1.O(false);
    }
}
