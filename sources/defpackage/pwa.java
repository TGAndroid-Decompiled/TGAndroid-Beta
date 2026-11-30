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
public final class pwa {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final kqb g;
    public final hd h;
    public final yi5 i;
    public final TextView j;
    public us0 k;
    public ie0 l;
    public TextView m;
    public FrameLayout n;
    public m01 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public oj t;
    public jh5 u;

    public pwa(Context context, kqb kqbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, nwa nwaVar, int i, long j, String str, boolean z, zec zecVar) {
        TLObject M0;
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        oj ojVar = nwaVar.a;
        this.t = ojVar;
        hashMap.put(ojVar, nwaVar);
        this.g = kqbVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        if (j >= 0) {
            M0 = ce7.s1(i).X1(Long.valueOf(j));
        } else {
            M0 = ce7.s1(i).M0(Long.valueOf(-j));
        }
        LinearLayout j2 = ck9.j(context, 1);
        owa owaVar = new owa(this, context);
        owaVar.addView(j2, que.c(-2.0f, -1));
        if (!z2) {
            yi5 yi5Var = new yi5(context, kqbVar);
            this.i = yi5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(sc6.M0(2131750230, null));
            arrayList.add(sc6.M0(2131750229, null));
            yi5Var.b(arrayList, new bf1(this, (byte) 6));
            j2.addView(yi5Var, que.t(-2, -2, 1, 18, 0, 18, 12));
        } else {
            this.i = null;
            TextView textView = new TextView(context);
            nrb.X(textView, pqb.y6, kqbVar);
            ks2.r(14.0f, 1, 2131750228, textView, null);
            textView.setGravity(17);
            j2.addView(textView, que.t(-2, -2, 17, 24, 4, 24, 4));
        }
        j2.addView(new lwa(context, tL_starGiftUnique, M0), que.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        nrb.X(textView2, pqb.j5, kqbVar);
        textView2.setTextSize(1, 16.0f);
        j2.addView(textView2, que.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            xlb xlbVar = new xlb(context, kqbVar);
            kxa.a1(xlbVar, wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            kxa.a1(xlbVar, wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            kxa.a1(xlbVar, wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                di0.h();
                xlbVar.g(sc6.M0(2131749354, null), b00.i("~", di0.f(tL_starGiftUnique.value_currency, di0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            j2.addView(xlbVar, que.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        alertDialog$Builder.n(owaVar);
        alertDialog$Builder.j("_", new dg(this, context, i, kqbVar, zecVar));
        alertDialog$Builder.g(sc6.M0(2131752562, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        boolean z2;
        nwa nwaVar;
        float f;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        String a0;
        String K;
        boolean z8;
        String a02;
        jh5 jh5Var;
        int i;
        oj ojVar = this.t;
        us0 us0Var = this.k;
        oj ojVar2 = oj.b;
        if (us0Var != null && ojVar == ojVar2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            nwaVar = null;
        } else {
            nwaVar = (nwa) this.r.get(ojVar);
        }
        TextView textView = this.j;
        ViewPropertyAnimator animate = textView.animate();
        if (nwaVar == null && !z2) {
            f = 0.25f;
        } else {
            f = 1.0f;
        }
        animate.alpha(f).start();
        if (nwaVar == null && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        textView.setEnabled(z3);
        TextView textView2 = this.m;
        if (nwaVar == null && !z2) {
            z4 = false;
        } else {
            z4 = true;
        }
        textView2.setEnabled(z4);
        ie0 ie0Var = this.l;
        if (this.k != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (ie0Var.n != z5) {
            ie0Var.n = z5;
            ie0Var.b();
        }
        ie0 ie0Var2 = this.l;
        if (ie0Var2.e != ojVar) {
            ie0Var2.e = ojVar;
            ie0Var2.b();
        }
        yi5 yi5Var = this.i;
        if (yi5Var != null) {
            if (ojVar == ojVar2) {
                i = 1;
            } else {
                i = 0;
            }
            yi5Var.a(i, z);
        }
        if (ojVar == ojVar2 && (jh5Var = this.u) != null && jh5Var.W) {
            jh5Var.f(true);
        }
        ie0 ie0Var3 = this.l;
        oj ojVar3 = oj.a;
        if (ie0Var3 != null) {
            if (ojVar == ojVar3) {
                ie0Var3.setOnClickListener(new ava(this, (byte) 2));
            } else {
                ie0Var3.setOnClickListener(new x00((byte) 1));
            }
        }
        m01 m01Var = this.o;
        if (m01Var != null) {
            m01Var.a(false);
            this.o = null;
        }
        int i2 = this.c;
        String str = this.e;
        long j = this.d;
        if (z2) {
            String d = this.a.getResellAmount(ojVar2).d();
            if (j == pdc.h(i2).e()) {
                z8 = true;
            } else {
                z8 = false;
            }
            this.m.setText(b2b.U0(sc6.a0(null, null, 2131750233, d), true));
            if (z8) {
                a02 = sc6.a0(null, null, 2131750225, d, str);
            } else {
                a02 = sc6.a0(null, null, 2131750221, d, str, fg3.s(j));
            }
            textView.setText(gl.T2(a02));
        } else if (nwaVar != null) {
            oj ojVar4 = nwaVar.a;
            nj njVar = nwaVar.c;
            if (j == pdc.h(i2).e()) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (ojVar4 == ojVar3) {
                boolean z9 = z6;
                this.m.setText(b2b.S0(sc6.H(',', "Gift2BuyDoPrice2", (int) njVar.a())));
                z7 = z9;
                if (z9) {
                    K = sc6.K("Gift2BuyPriceSelfText", (int) njVar.a(), ',', str);
                } else {
                    K = sc6.K("Gift2BuyPriceText", (int) njVar.a(), ',', str, fg3.s(j));
                }
                textView.setText(gl.T2(K));
            } else {
                z7 = z6;
            }
            if (ojVar4 == ojVar2) {
                this.m.setText(b2b.U0(sc6.a0(null, null, 2131750233, njVar.d()), true));
                if (z7) {
                    a0 = sc6.a0(null, null, 2131750225, njVar.d(), str);
                } else {
                    a0 = sc6.a0(null, null, 2131750221, njVar.d(), str, fg3.s(j));
                }
                textView.setText(gl.T2(a0));
            }
        } else {
            m01 g = this.h.g(-1, false, false);
            this.o = g;
            g.d();
            if (this.s.add(ojVar)) {
                wza.u(i2, ojVar).E(this.a, this.d, this.p, this.q, new tw9(this, ojVar, (byte) 11));
            }
        }
    }

    public final void b() {
        hd hdVar = this.h;
        hdVar.Y0 = true;
        hdVar.show();
        this.m = (TextView) hdVar.c(-1);
        this.l = hdVar.a1;
        this.n = hdVar.Z0;
        yi5 yi5Var = this.i;
        if (yi5Var != null && this.k == null) {
            yi5Var.setVisibility(8);
            this.t = oj.a;
        }
        if (this.n != null && this.f && this.k != null) {
            jh5 jh5Var = new jh5(this.b, 3);
            jh5Var.q(true);
            jh5Var.L = Layout.Alignment.ALIGN_NORMAL;
            jh5Var.d = 5000L;
            jh5Var.u(sc6.M0(2131750227, null));
            jh5Var.w();
            this.u = jh5Var;
            jh5Var.setPadding(gl.M(7.33f), 0, gl.M(7.33f), 0);
            this.n.addView(this.u, que.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
