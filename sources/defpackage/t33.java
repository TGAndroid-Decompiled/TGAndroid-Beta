package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class t33 extends d01 {
    public final boolean R1;
    public final x26 S1;
    public p5c T1;
    public final boolean U1;
    public String V1;
    public String W1;
    public SpannableStringBuilder X1;
    public o4f Y1;
    public final boolean Z1;
    public t1 a2;

    public t33(e eVar, cic cicVar, long j, boolean z, x26 x26Var) {
        super(eVar, false);
        boolean z2;
        int i;
        this.R1 = false;
        this.t1 = 0.26f;
        this.S1 = x26Var;
        this.U1 = z;
        Context context = this.b.getContext();
        tub O0 = gj7.w1(this.a).O0(Long.valueOf(-j));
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
        textView.setText(ki6.M0(2131742901, null));
        cke.X(textView, aje.Bi, this.K0);
        int M = nm.M(8.0f);
        int i2 = aje.xi;
        int u0 = aje.u0(i2, this.K0);
        int i3 = aje.X5;
        int p = ro2.p(aje.v0(null, i3, false), 120);
        wu9 h0 = aje.h0(M, M, M, M, u0, p, p);
        yje M2 = cke.M(i2);
        yje g = cke.g(i3, 120);
        wie wieVar = this.K0;
        textView.setBackground(h0);
        cke.j(textView, h0, M2, g, wieVar);
        ViewGroup viewGroup = this.b;
        if (z2) {
            i = 52;
        } else {
            i = 0;
        }
        viewGroup.addView(textView, nqh.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, i + 12));
        textView.setOnClickListener(new gd1(this, cicVar, (byte) 26));
        if (z2) {
            v61 v61Var = new v61(this.K0, context, false);
            v61Var.setColor(aje.v0(null, aje.l7, false));
            v61Var.d.x(nm.o());
            v61Var.i(ki6.M0(2131748439, null), false, true);
            v61Var.setOnClickListener(new wp0(this, context, v61Var, j, (byte) 1));
            this.b.addView(v61Var, nqh.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
        }
        kf9 kf9Var = this.m1;
        int i4 = this.v0;
        kf9Var.setPadding(i4, 0, i4, nm.M((z2 ? 52 : 0) + 72));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63.h);
        qe3Var.n(350L);
        this.m1.setItemAnimator(qe3Var);
        D();
        S0();
        ?? tLMethod = new TLMethod();
        tLMethod.peer = gj7.w1(this.a).n1(j);
        tLMethod.revoke = false;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new fg(this, (byte) 16));
    }

    @Override
    public final void C() {
        p5c p5cVar;
        super.C();
        x26 x26Var = this.S1;
        if (x26Var != null && (p5cVar = this.T1) != null) {
            x26Var.a(p5cVar, this.U1, false, true);
        }
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.a, 0, true, new fa2(this, (byte) 15), this.K0);
        this.Y1 = o4fVar;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        return ki6.M0(2131743887, null);
    }

    public t33(Context context, int i, d8e d8eVar, rgd rgdVar, jl9 jl9Var, x73 x73Var) {
        int i2;
        tub O0;
        t33 d01Var = new d01(context, (e) null, false, false, (wie) x73Var);
        d01Var.R1 = true;
        d01Var.t1 = 0.126f;
        d01Var.S1 = null;
        d01Var.U1 = false;
        long m = fj3.m(d8eVar.peer);
        boolean z = jl9Var != null && (m >= 0 || ((O0 = gj7.w1(i).O0(Long.valueOf(-m))) != null && O0.creator));
        if (jl9Var != null) {
            d01Var.Z1 = true;
            v61 v61Var = new v61(x73Var, context, true);
            v61Var.i(ki6.M0(2131748441, null), false, true);
            d01Var.b.addView(v61Var, nqh.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z ? 52 : 0) + 12));
            v61Var.setOnClickListener(new o81(d01Var, jl9Var, v61Var));
            if (z) {
                v61 v61Var2 = new v61(x73Var, context, false);
                v61Var2.setColor(aje.v0(null, aje.l7, false));
                v61Var2.d.x(nm.o());
                v61Var2.i(ki6.M0(2131748439, null), false, true);
                d01Var = this;
                v61Var2.setOnClickListener(new zf(this, context, i, x73Var, v61Var2, d8eVar, (byte) 3));
                d01Var.b.addView(v61Var2, nqh.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
            }
        }
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63.h);
        qe3Var.n(350L);
        d01Var.m1.setItemAnimator(qe3Var);
        kf9 kf9Var = d01Var.m1;
        int i3 = d01Var.v0;
        if (d01Var.Z1) {
            i2 = nm.M(z ? 124.0f : 72.0f);
        } else {
            i2 = 0;
        }
        kf9Var.setPadding(i3, 0, i3, i2);
        d01Var.D();
        d01Var.S0();
        d01Var.V1 = rgdVar.url;
        d01Var.W1 = rgdVar.key;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(d01Var.W1);
        d01Var.X1 = spannableStringBuilder;
        ?? obj = new Object();
        obj.a |= 256;
        obj.b = 0;
        obj.c = spannableStringBuilder.length();
        d01Var.X1.setSpan(new the(obj, 0), 0, d01Var.X1.length(), 0);
        d01Var.Y1.O(false);
    }
}
