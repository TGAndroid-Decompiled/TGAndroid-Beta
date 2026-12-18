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
public final class v53 extends k01 {
    public final boolean R1;
    public final t76 S1;
    public TLRPC.InputPeer T1;
    public final boolean U1;
    public String V1;
    public String W1;
    public SpannableStringBuilder X1;
    public ksc Y1;
    public final boolean Z1;
    public t1 a2;

    public v53(e eVar, TLRPC.Peer peer, long j, boolean z, t76 t76Var) {
        super(eVar, false);
        boolean z2;
        int i;
        this.R1 = false;
        this.t1 = 0.26f;
        this.S1 = t76Var;
        this.U1 = z;
        Context context = this.b.getContext();
        TLRPC.Chat M0 = ep7.s1(this.a).M0(Long.valueOf(-j));
        if (M0 != null && M0.creator) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.Z1 = true;
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine(true);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cm.o());
        textView.setText(on6.M0(2131742974, null));
        m7c.X(textView, j6c.Bi, this.K0);
        int M = cm.M(8.0f);
        int i2 = j6c.xi;
        int u0 = j6c.u0(i2, this.K0);
        int i3 = j6c.X5;
        int o = lq2.o(j6c.v0(null, i3, false), 120);
        w2a g0 = j6c.g0(M, M, M, M, u0, o, o);
        i7c M2 = m7c.M(i2);
        i7c g = m7c.g(i3, 120);
        f6c f6cVar = this.K0;
        textView.setBackground(g0);
        m7c.j(textView, g0, M2, g, f6cVar);
        ViewGroup viewGroup = this.b;
        if (z2) {
            i = 52;
        } else {
            i = 0;
        }
        viewGroup.addView(textView, zdf.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, i + 12));
        textView.setOnClickListener(new wd1(this, peer, (byte) 26));
        if (z2) {
            f71 f71Var = new f71(this.K0, context, false);
            f71Var.setColor(j6c.v0(null, j6c.l7, false));
            f71Var.d.x(cm.o());
            f71Var.i(on6.M0(2131748482, null), false, true);
            f71Var.setOnClickListener(new xp0(this, context, f71Var, j, (byte) 1));
            this.b.addView(f71Var, zdf.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
        }
        bn9 bn9Var = this.m1;
        int i4 = this.v0;
        bn9Var.setPadding(i4, 0, i4, cm.M((z2 ? 52 : 0) + 72));
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83.h);
        pg3Var.n(350L);
        this.m1.setItemAnimator(pg3Var);
        D();
        R0();
        TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl = new TL_phone.getGroupCallStreamRtmpUrl();
        getgroupcallstreamrtmpurl.peer = ep7.s1(this.a).j1(j);
        getgroupcallstreamrtmpurl.revoke = false;
        ConnectionsManager.getInstance(this.a).sendRequest(getgroupcallstreamrtmpurl, new uf(this, (byte) 16));
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(bn9Var, getContext(), this.a, 0, true, new ob2(this, (byte) 15), this.K0);
        this.Y1 = kscVar;
        return kscVar;
    }

    @Override
    public final void C() {
        TLRPC.InputPeer inputPeer;
        super.C();
        t76 t76Var = this.S1;
        if (t76Var != null && (inputPeer = this.T1) != null) {
            t76Var.a(inputPeer, this.U1, false, true);
        }
    }

    @Override
    public final CharSequence E0() {
        return on6.M0(2131743958, null);
    }

    public v53(Context context, int i, TL_phone.getGroupCallStreamRtmpUrl getgroupcallstreamrtmpurl, TL_phone.groupCallStreamRtmpUrl groupcallstreamrtmpurl, tv9 tv9Var, y93 y93Var) {
        int i2;
        TLRPC.Chat M0;
        v53 k01Var = new k01(context, null, false, false, y93Var);
        k01Var.R1 = true;
        k01Var.t1 = 0.126f;
        k01Var.S1 = null;
        k01Var.U1 = false;
        long m = gl3.m(getgroupcallstreamrtmpurl.peer);
        boolean z = tv9Var != null && (m >= 0 || ((M0 = ep7.s1(i).M0(Long.valueOf(-m))) != null && M0.creator));
        if (tv9Var != null) {
            k01Var.Z1 = true;
            f71 f71Var = new f71(y93Var, context, true);
            f71Var.i(on6.M0(2131748484, null), false, true);
            k01Var.b.addView(f71Var, zdf.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z ? 52 : 0) + 12));
            f71Var.setOnClickListener(new o91(k01Var, tv9Var, f71Var));
            if (z) {
                f71 f71Var2 = new f71(y93Var, context, false);
                f71Var2.setColor(j6c.v0(null, j6c.l7, false));
                f71Var2.d.x(cm.o());
                f71Var2.i(on6.M0(2131748482, null), false, true);
                k01Var = this;
                f71Var2.setOnClickListener(new we(this, context, y93Var, i, f71Var2, getgroupcallstreamrtmpurl, (byte) 3));
                k01Var.b.addView(f71Var2, zdf.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
            }
        }
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83.h);
        pg3Var.n(350L);
        k01Var.m1.setItemAnimator(pg3Var);
        bn9 bn9Var = k01Var.m1;
        int i3 = k01Var.v0;
        if (k01Var.Z1) {
            i2 = cm.M(z ? 124.0f : 72.0f);
        } else {
            i2 = 0;
        }
        bn9Var.setPadding(i3, 0, i3, i2);
        k01Var.D();
        k01Var.R0();
        k01Var.V1 = groupcallstreamrtmpurl.url;
        k01Var.W1 = groupcallstreamrtmpurl.key;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(k01Var.W1);
        k01Var.X1 = spannableStringBuilder;
        ?? obj = new Object();
        obj.a |= 256;
        obj.b = 0;
        obj.c = spannableStringBuilder.length();
        k01Var.X1.setSpan(new b5c(obj, 0), 0, k01Var.X1.length(), 0);
        k01Var.Y1.O(false);
    }
}
