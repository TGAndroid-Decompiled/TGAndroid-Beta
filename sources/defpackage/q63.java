package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class q63 extends e11 {
    public final boolean R1;
    public final t86 S1;
    public TLRPC.InputPeer T1;
    public final boolean U1;
    public String V1;
    public String W1;
    public SpannableStringBuilder X1;
    public wde Y1;
    public final boolean Z1;
    public t1 a2;

    public q63(e eVar, TLRPC.Peer peer, long j, boolean z, t86 t86Var) {
        super(eVar, false);
        boolean z2;
        int i;
        this.R1 = false;
        this.t1 = 0.26f;
        this.S1 = t86Var;
        this.U1 = z;
        Context context = this.b.getContext();
        TLRPC.Chat O0 = kq7.w1(this.a).O0(Long.valueOf(-j));
        if (O0 != null && O0.creator) {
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
        textView.setTypeface(an.o());
        textView.setText(qo6.M0(2131742901, null));
        qsd.X(textView, ord.Bi, this.K0);
        int M = an.M(8.0f);
        int i2 = ord.xi;
        int u0 = ord.u0(i2, this.K0);
        int i3 = ord.X5;
        int p = gr2.p(ord.v0(null, i3, false), 120);
        e4a h0 = ord.h0(M, M, M, M, u0, p, p);
        msd M2 = qsd.M(i2);
        msd g = qsd.g(i3, 120);
        krd krdVar = this.K0;
        textView.setBackground(h0);
        qsd.j(textView, h0, M2, g, krdVar);
        ViewGroup viewGroup = this.b;
        if (z2) {
            i = 52;
        } else {
            i = 0;
        }
        viewGroup.addView(textView, tzg.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, i + 12));
        textView.setOnClickListener(new pe1(this, peer, (byte) 26));
        if (z2) {
            z71 z71Var = new z71(this.K0, context, false);
            z71Var.setColor(ord.v0(null, ord.l7, false));
            z71Var.d.x(an.o());
            z71Var.i(qo6.M0(2131748439, null), false, true);
            z71Var.setOnClickListener(new tq0(this, context, z71Var, j, (byte) 1));
            this.b.addView(z71Var, tzg.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
        }
        oo9 oo9Var = this.m1;
        int i4 = this.v0;
        oo9Var.setPadding(i4, 0, i4, an.M((z2 ? 52 : 0) + 72));
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93.h);
        lh3Var.n(350L);
        this.m1.setItemAnimator(lh3Var);
        D();
        S0();
        ?? tLMethod = new TLMethod();
        tLMethod.peer = kq7.w1(this.a).n1(j);
        tLMethod.revoke = false;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new sg(this, (byte) 16));
    }

    @Override
    public final void C() {
        TLRPC.InputPeer inputPeer;
        super.C();
        t86 t86Var = this.S1;
        if (t86Var != null && (inputPeer = this.T1) != null) {
            t86Var.a(inputPeer, this.U1, false, true);
        }
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.a, 0, true, new hc2(this, (byte) 15), this.K0);
        this.Y1 = wdeVar;
        return wdeVar;
    }

    @Override
    public final CharSequence F0() {
        return qo6.M0(2131743887, null);
    }

    public q63(Context context, int i, fgd fgdVar, ipc ipcVar, pu9 pu9Var, ua3 ua3Var) {
        int i2;
        TLRPC.Chat O0;
        q63 e11Var = new e11(context, (e) null, false, false, (krd) ua3Var);
        e11Var.R1 = true;
        e11Var.t1 = 0.126f;
        e11Var.S1 = null;
        e11Var.U1 = false;
        long m = dm3.m(fgdVar.peer);
        boolean z = pu9Var != null && (m >= 0 || ((O0 = kq7.w1(i).O0(Long.valueOf(-m))) != null && O0.creator));
        if (pu9Var != null) {
            e11Var.Z1 = true;
            z71 z71Var = new z71(ua3Var, context, true);
            z71Var.i(qo6.M0(2131748441, null), false, true);
            e11Var.b.addView(z71Var, tzg.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z ? 52 : 0) + 12));
            z71Var.setOnClickListener(new t91(e11Var, pu9Var, z71Var));
            if (z) {
                z71 z71Var2 = new z71(ua3Var, context, false);
                z71Var2.setColor(ord.v0(null, ord.l7, false));
                z71Var2.d.x(an.o());
                z71Var2.i(qo6.M0(2131748439, null), false, true);
                e11Var = this;
                z71Var2.setOnClickListener(new wf(this, context, i, ua3Var, z71Var2, fgdVar, (byte) 3));
                e11Var.b.addView(z71Var2, tzg.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
            }
        }
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93.h);
        lh3Var.n(350L);
        e11Var.m1.setItemAnimator(lh3Var);
        oo9 oo9Var = e11Var.m1;
        int i3 = e11Var.v0;
        if (e11Var.Z1) {
            i2 = an.M(z ? 124.0f : 72.0f);
        } else {
            i2 = 0;
        }
        oo9Var.setPadding(i3, 0, i3, i2);
        e11Var.D();
        e11Var.S0();
        e11Var.V1 = ipcVar.url;
        e11Var.W1 = ipcVar.key;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(e11Var.W1);
        e11Var.X1 = spannableStringBuilder;
        ?? obj = new Object();
        obj.a |= 256;
        obj.b = 0;
        obj.c = spannableStringBuilder.length();
        e11Var.X1.setSpan(new hqd(obj, 0), 0, e11Var.X1.length(), 0);
        e11Var.Y1.O(false);
    }
}
