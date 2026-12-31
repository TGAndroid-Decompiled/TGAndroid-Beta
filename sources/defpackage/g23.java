package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
public final class g23 extends sz0 {
    public final boolean R1;
    public final nz5 S1;
    public h4c T1;
    public final boolean U1;
    public String V1;
    public String W1;
    public SpannableStringBuilder X1;
    public kgf Y1;
    public final boolean Z1;
    public t1 a2;

    public g23(e eVar, bnc bncVar, long j, boolean z, nz5 nz5Var) {
        super(eVar, false);
        boolean z2;
        int i;
        this.R1 = false;
        this.t1 = 0.26f;
        this.S1 = nz5Var;
        this.U1 = z;
        Context context = this.b.getContext();
        iqb O0 = gg7.w1(this.a).O0(Long.valueOf(-j));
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
        textView.setTypeface(pm.o());
        textView.setText(rf6.M0(2131742864, null));
        bwe.X(textView, ave.Bi, this.K0);
        int M = pm.M(8.0f);
        int i2 = ave.xi;
        int u0 = ave.u0(i2, this.K0);
        int i3 = ave.X5;
        int p = en2.p(ave.v0(null, i3, false), 120);
        rq9 h0 = ave.h0(M, M, M, M, u0, p, p);
        xve M2 = bwe.M(i2);
        xve g = bwe.g(i3, 120);
        wue wueVar = this.K0;
        textView.setBackground(h0);
        bwe.j(textView, h0, M2, g, wueVar);
        ViewGroup viewGroup = this.b;
        if (z2) {
            i = 52;
        } else {
            i = 0;
        }
        viewGroup.addView(textView, g2i.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, i + 12));
        textView.setOnClickListener(new sc1(this, bncVar, (byte) 25));
        if (z2) {
            k61 k61Var = new k61(this.K0, context, false);
            k61Var.setColor(ave.v0(null, ave.l7, false));
            k61Var.d.x(pm.o());
            k61Var.i(rf6.M0(2131748436, null), false, true);
            k61Var.setOnClickListener(new pp0(this, context, k61Var, j, (byte) 1));
            this.b.addView(k61Var, g2i.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
        }
        rb9 rb9Var = this.m1;
        int i4 = this.v0;
        rb9Var.setPadding(i4, 0, i4, pm.M((z2 ? 52 : 0) + 72));
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        this.m1.setItemAnimator(ad3Var);
        D();
        S0();
        ?? tLMethod = new TLMethod();
        tLMethod.peer = gg7.w1(this.a).n1(j);
        tLMethod.revoke = false;
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new hg(this, (byte) 16));
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        kgf kgfVar = new kgf(rb9Var, getContext(), this.a, 0, true, new z82(this, (byte) 15), this.K0);
        this.Y1 = kgfVar;
        return kgfVar;
    }

    @Override
    public final void C() {
        h4c h4cVar;
        super.C();
        nz5 nz5Var = this.S1;
        if (nz5Var != null && (h4cVar = this.T1) != null) {
            nz5Var.a(h4cVar, this.U1, false, true);
        }
    }

    @Override
    public final CharSequence E0() {
        return rf6.M0(2131743851, null);
    }

    public g23(Context context, int i, bke bkeVar, fsd fsdVar, li9 li9Var, j63 j63Var) {
        int i2;
        iqb O0;
        g23 sz0Var = new sz0(context, (e) null, false, false, (wue) j63Var);
        sz0Var.R1 = true;
        sz0Var.t1 = 0.126f;
        sz0Var.S1 = null;
        sz0Var.U1 = false;
        long m = nth.m(bkeVar.peer);
        boolean z = li9Var != null && (m >= 0 || ((O0 = gg7.w1(i).O0(Long.valueOf(-m))) != null && O0.creator));
        if (li9Var != null) {
            sz0Var.Z1 = true;
            k61 k61Var = new k61(j63Var, context, true);
            k61Var.i(rf6.M0(2131748438, null), false, true);
            sz0Var.b.addView(k61Var, g2i.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, (z ? 52 : 0) + 12));
            k61Var.setOnClickListener(new d81(sz0Var, li9Var, k61Var));
            if (z) {
                k61 k61Var2 = new k61(j63Var, context, false);
                k61Var2.setColor(ave.v0(null, ave.l7, false));
                k61Var2.d.x(pm.o());
                k61Var2.i(rf6.M0(2131748436, null), false, true);
                sz0Var = this;
                k61Var2.setOnClickListener(new bg(this, context, i, j63Var, k61Var2, bkeVar, (byte) 3));
                sz0Var.b.addView(k61Var2, g2i.d(-1, 48.0f, 80, 16.0f, 0.0f, 16.0f, 12.0f));
            }
        }
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        sz0Var.m1.setItemAnimator(ad3Var);
        rb9 rb9Var = sz0Var.m1;
        int i3 = sz0Var.v0;
        if (sz0Var.Z1) {
            i2 = pm.M(z ? 124.0f : 72.0f);
        } else {
            i2 = 0;
        }
        rb9Var.setPadding(i3, 0, i3, i2);
        sz0Var.D();
        sz0Var.S0();
        sz0Var.V1 = fsdVar.url;
        sz0Var.W1 = fsdVar.key;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sz0Var.W1);
        sz0Var.X1 = spannableStringBuilder;
        ?? obj = new Object();
        obj.a |= 256;
        obj.b = 0;
        obj.c = spannableStringBuilder.length();
        sz0Var.X1.setSpan(new rte(obj, 0), 0, sz0Var.X1.length(), 0);
        sz0Var.Y1.O(false);
    }
}
