package defpackage;

import android.content.Context;
import android.text.Layout;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class r1b {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final nvb g;
    public final wd h;
    public final im5 i;
    public final TextView j;
    public yt0 k;
    public lf0 l;
    public TextView m;
    public FrameLayout n;
    public p11 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public dk t;
    public uk5 u;

    public r1b(Context context, nvb nvbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, p1b p1bVar, int i, long j, String str, boolean z, fkc fkcVar) {
        TLObject M0;
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        dk dkVar = p1bVar.a;
        this.t = dkVar;
        hashMap.put(dkVar, p1bVar);
        this.g = nvbVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        if (j >= 0) {
            M0 = qh7.s1(i).X1(Long.valueOf(j));
        } else {
            M0 = qh7.s1(i).M0(Long.valueOf(-j));
        }
        LinearLayout j2 = to9.j(context, 1);
        q1b q1bVar = new q1b(this, context);
        q1bVar.addView(j2, n0f.c(-2.0f, -1));
        if (!z2) {
            im5 im5Var = new im5(context, nvbVar);
            this.i = im5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(fg6.M0(2131750231, null));
            arrayList.add(fg6.M0(2131750230, null));
            im5Var.b(arrayList, new gg1(this, (byte) 6));
            j2.addView(im5Var, n0f.t(-2, -2, 1, 18, 0, 18, 12));
        } else {
            this.i = null;
            TextView textView = new TextView(context);
            qwb.X(textView, svb.y6, nvbVar);
            gu2.q(14.0f, 1, 2131750229, textView, null);
            textView.setGravity(17);
            j2.addView(textView, n0f.t(-2, -2, 17, 24, 4, 24, 4));
        }
        j2.addView(new n1b(context, tL_starGiftUnique, M0), n0f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        qwb.X(textView2, svb.j5, nvbVar);
        textView2.setTextSize(1, 16.0f);
        j2.addView(textView2, n0f.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            zqb zqbVar = new zqb(context, nvbVar);
            m2b.U0(zqbVar, x4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            m2b.U0(zqbVar, x4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            m2b.U0(zqbVar, x4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                gj0.h();
                zqbVar.g(fg6.M0(2131749355, null), f10.i("~", gj0.f(tL_starGiftUnique.value_currency, gj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            j2.addView(zqbVar, n0f.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nvbVar, context);
        alertDialog$Builder.n(q1bVar);
        alertDialog$Builder.j("_", new sg(this, context, i, nvbVar, fkcVar));
        alertDialog$Builder.g(fg6.M0(2131752563, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        boolean z2;
        p1b p1bVar;
        float f;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String a0;
        String K;
        boolean z7;
        String a02;
        uk5 uk5Var;
        int i;
        dk dkVar = this.t;
        yt0 yt0Var = this.k;
        dk dkVar2 = dk.b;
        if (yt0Var != null && dkVar == dkVar2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            p1bVar = null;
        } else {
            p1bVar = (p1b) this.r.get(dkVar);
        }
        TextView textView = this.j;
        ViewPropertyAnimator animate = textView.animate();
        if (p1bVar == null && !z2) {
            f = 0.25f;
        } else {
            f = 1.0f;
        }
        animate.alpha(f).start();
        if (p1bVar == null && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        textView.setEnabled(z3);
        TextView textView2 = this.m;
        if (p1bVar == null && !z2) {
            z4 = false;
        } else {
            z4 = true;
        }
        textView2.setEnabled(z4);
        lf0 lf0Var = this.l;
        if (this.k != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (lf0Var.n != z5) {
            lf0Var.n = z5;
            lf0Var.b();
        }
        lf0 lf0Var2 = this.l;
        if (lf0Var2.e != dkVar) {
            lf0Var2.e = dkVar;
            lf0Var2.b();
        }
        im5 im5Var = this.i;
        if (im5Var != null) {
            if (dkVar == dkVar2) {
                i = 1;
            } else {
                i = 0;
            }
            im5Var.a(i, z);
        }
        if (dkVar == dkVar2 && (uk5Var = this.u) != null && uk5Var.W) {
            uk5Var.f(true);
        }
        lf0 lf0Var3 = this.l;
        dk dkVar3 = dk.a;
        if (lf0Var3 != null) {
            if (dkVar == dkVar3) {
                lf0Var3.setOnClickListener(new mya(this, (byte) 3));
            } else {
                lf0Var3.setOnClickListener(new b20((byte) 1));
            }
        }
        p11 p11Var = this.o;
        if (p11Var != null) {
            p11Var.a(false);
            this.o = null;
        }
        int i2 = this.c;
        String str = this.e;
        long j = this.d;
        if (z2) {
            String d = this.a.getResellAmount(dkVar2).d();
            if (j == uic.h(i2).e()) {
                z7 = true;
            } else {
                z7 = false;
            }
            this.m.setText(c7b.V0(fg6.a0(null, null, 2131750234, d), true));
            if (z7) {
                a02 = fg6.a0(null, null, 2131750226, d, str);
            } else {
                a02 = fg6.a0(null, null, 2131750222, d, str, ai3.s(j));
            }
            textView.setText(ul.U2(a02));
        } else if (p1bVar != null) {
            dk dkVar4 = p1bVar.a;
            ck ckVar = p1bVar.c;
            if (j == uic.h(i2).e()) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (dkVar4 == dkVar3) {
                this.m.setText(c7b.T0(fg6.H(',', "Gift2BuyDoPrice2", (int) ckVar.a())));
                if (z6) {
                    K = fg6.K("Gift2BuyPriceSelfText", (int) ckVar.a(), ',', str);
                } else {
                    K = fg6.K("Gift2BuyPriceText", (int) ckVar.a(), ',', str, ai3.s(j));
                }
                textView.setText(ul.U2(K));
            }
            if (dkVar4 == dkVar2) {
                this.m.setText(c7b.V0(fg6.a0(null, null, 2131750234, ckVar.d()), true));
                if (z6) {
                    a0 = fg6.a0(null, null, 2131750226, ckVar.d(), str);
                } else {
                    a0 = fg6.a0(null, null, 2131750222, ckVar.d(), str, ai3.s(j));
                }
                textView.setText(ul.U2(a0));
            }
        } else {
            p11 j2 = this.h.j(-1, false, false);
            this.o = j2;
            j2.d();
            if (this.s.add(dkVar)) {
                x4b.u(i2, dkVar).E(this.a, this.d, this.p, this.q, new iy9(this, dkVar, (byte) 12));
            }
        }
    }

    public final void b() {
        wd wdVar = this.h;
        wdVar.V0 = true;
        wdVar.show();
        this.m = (TextView) wdVar.f(-1);
        this.l = wdVar.X0;
        this.n = wdVar.W0;
        im5 im5Var = this.i;
        if (im5Var != null && this.k == null) {
            im5Var.setVisibility(8);
            this.t = dk.a;
        }
        if (this.n != null && this.f && this.k != null) {
            uk5 uk5Var = new uk5(this.b, 3);
            uk5Var.q(true);
            uk5Var.L = Layout.Alignment.ALIGN_NORMAL;
            uk5Var.d = 5000L;
            uk5Var.u(fg6.M0(2131750228, null));
            uk5Var.w();
            this.u = uk5Var;
            uk5Var.setPadding(ul.M(7.33f), 0, ul.M(7.33f), 0);
            this.n.addView(this.u, n0f.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
