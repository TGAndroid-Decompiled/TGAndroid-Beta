package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class u33 extends d01 {
    public final boolean R1;
    public final y26 S1;
    public g8c T1;
    public final boolean U1;
    public String V1;
    public String W1;
    public SpannableStringBuilder X1;
    public f8f Y1;
    public final boolean Z1;
    public t1 a2;

    public u33(e eVar, ukc ukcVar, long j, boolean z, y26 y26Var) {
        super(eVar, false);
        boolean z2;
        int i;
        this.R1 = false;
        this.t1 = 0.26f;
        this.S1 = y26Var;
        this.U1 = z;
        Context context = this.b.getContext();
        bxb O0 = mk7.w1(this.a).O0(Long.valueOf(-j));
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
        textView.setTypeface(nm.o());
        textView.setText(fj6.M0(2131742866, null));
        ane.X(textView, yle.Bi, this.K0);
        int M = nm.M(8.0f);
        int i2 = yle.xi;
        int u0 = yle.u0(i2, this.K0);
        int i3 = yle.X5;
        int p = so2.p(yle.v0(null, i3, false), 120);
        qw9 h0 = yle.h0(M, M, M, M, u0, p, p);
        wme M2 = ane.M(i2);
        wme g = ane.g(i3, 120);
        ule uleVar = this.K0;
        textView.setBackground(h0);
        ane.j(textView, h0, M2, g, uleVar);
        ViewGroup viewGroup = this.b;
        if (z2) {
            i = 52;
        } else {
            i = 0;
        }
        viewGroup.addView(textView, euh.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, i + 12));
        textView.setOnClickListener(new hd1(this, ukcVar, (byte) 26));
        if (z2) {
            w61 w61Var = new w61(this.K0, context, false);
            w61Var.setColor(yle.v0(null, yle.l7, false));
            w61Var.d.x(nm.o());
            w61Var.i(fj6.M0(2131748436, null), false, true);
            w61Var.setOnClickListener(new wp0(this, context, w61Var, j, (byte) 1));
            this.b.addView(w61Var, euh.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
        }
        ch9 ch9Var = this.m1;
        int i4 = this.v0;
        ch9Var.setPadding(i4, 0, i4, nm.M((z2 ? 52 : 0) + 72));
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        this.m1.setItemAnimator(re3Var);
        D();
        S0();
        ?? tLMethod = new TLMethod();
        tLMethod.peer = mk7.w1(this.a).n1(j);
        tLMethod.revoke = false;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new fg(this, (byte) 16));
    }

    @Override
    public final void C() {
        g8c g8cVar;
        super.C();
        y26 y26Var = this.S1;
        if (y26Var != null && (g8cVar = this.T1) != null) {
            y26Var.a(g8cVar, this.U1, false, true);
        }
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.a, 0, true, new ga2(this, (byte) 15), this.K0);
        this.Y1 = f8fVar;
        return f8fVar;
    }

    @Override
    public final CharSequence F0() {
        return fj6.M0(2131743853, null);
    }

    public u33(Context context, int i, abe abeVar, ljd ljdVar, yn9 yn9Var, y73 y73Var) {
        int i2;
        bxb O0;
        u33 d01Var = new d01(context, (e) null, false, false, (ule) y73Var);
        d01Var.R1 = true;
        d01Var.t1 = 0.126f;
        d01Var.S1 = null;
        d01Var.U1 = false;
        long m = gj3.m(abeVar.peer);
        boolean z = yn9Var != null && (m >= 0 || ((O0 = mk7.w1(i).O0(Long.valueOf(-m))) != null && O0.creator));
        if (yn9Var != null) {
            d01Var.Z1 = true;
            w61 w61Var = new w61(y73Var, context, true);
            w61Var.i(fj6.M0(2131748438, null), false, true);
            d01Var.b.addView(w61Var, euh.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z ? 52 : 0) + 12));
            w61Var.setOnClickListener(new p81(d01Var, yn9Var, w61Var));
            if (z) {
                w61 w61Var2 = new w61(y73Var, context, false);
                w61Var2.setColor(yle.v0(null, yle.l7, false));
                w61Var2.d.x(nm.o());
                w61Var2.i(fj6.M0(2131748436, null), false, true);
                d01Var = this;
                w61Var2.setOnClickListener(new zf(this, context, i, y73Var, w61Var2, abeVar, (byte) 3));
                d01Var.b.addView(w61Var2, euh.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
            }
        }
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        d01Var.m1.setItemAnimator(re3Var);
        ch9 ch9Var = d01Var.m1;
        int i3 = d01Var.v0;
        if (d01Var.Z1) {
            i2 = nm.M(z ? 124.0f : 72.0f);
        } else {
            i2 = 0;
        }
        ch9Var.setPadding(i3, 0, i3, i2);
        d01Var.D();
        d01Var.S0();
        d01Var.V1 = ljdVar.url;
        d01Var.W1 = ljdVar.key;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(d01Var.W1);
        d01Var.X1 = spannableStringBuilder;
        ?? obj = new Object();
        obj.a |= 256;
        obj.b = 0;
        obj.c = spannableStringBuilder.length();
        d01Var.X1.setSpan(new pke(obj, 0), 0, d01Var.X1.length(), 0);
        d01Var.Y1.O(false);
    }
}
