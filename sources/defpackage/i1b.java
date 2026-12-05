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
public final class i1b {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final hvb g;
    public final qd h;
    public final cm5 i;
    public final TextView j;
    public tt0 k;
    public gf0 l;
    public TextView m;
    public FrameLayout n;
    public k11 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public xj t;
    public ok5 u;

    public i1b(Context context, hvb hvbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, g1b g1bVar, int i, long j, String str, boolean z, yjc yjcVar) {
        TLObject M0;
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        xj xjVar = g1bVar.a;
        this.t = xjVar;
        hashMap.put(xjVar, g1bVar);
        this.g = hvbVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        if (j >= 0) {
            M0 = kh7.s1(i).X1(Long.valueOf(j));
        } else {
            M0 = kh7.s1(i).M0(Long.valueOf(-j));
        }
        LinearLayout i2 = io9.i(context, 1);
        h1b h1bVar = new h1b(this, context);
        h1bVar.addView(i2, j0f.c(-2.0f, -1));
        if (!z2) {
            cm5 cm5Var = new cm5(context, hvbVar);
            this.i = cm5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(ag6.M0(2131750230, null));
            arrayList.add(ag6.M0(2131750229, null));
            cm5Var.b(arrayList, new ag1(this, (byte) 6));
            i2.addView(cm5Var, j0f.t(-2, -2, 1, 18, 0, 18, 12));
        } else {
            this.i = null;
            TextView textView = new TextView(context);
            jwb.X(textView, lvb.y6, hvbVar);
            zt2.q(14.0f, 1, 2131750228, textView, null);
            textView.setGravity(17);
            i2.addView(textView, j0f.t(-2, -2, 17, 24, 4, 24, 4));
        }
        i2.addView(new e1b(context, tL_starGiftUnique, M0), j0f.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        jwb.X(textView2, lvb.j5, hvbVar);
        textView2.setTextSize(1, 16.0f);
        i2.addView(textView2, j0f.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            rqb rqbVar = new rqb(context, hvbVar);
            d2b.U0(rqbVar, o4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            d2b.U0(rqbVar, o4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            d2b.U0(rqbVar, o4b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                bj0.h();
                rqbVar.g(ag6.M0(2131749354, null), a10.i("~", bj0.f(tL_starGiftUnique.value_currency, bj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            i2.addView(rqbVar, j0f.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hvbVar, context);
        alertDialog$Builder.n(h1bVar);
        alertDialog$Builder.j("_", new mg(this, context, i, hvbVar, yjcVar));
        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        boolean z2;
        g1b g1bVar;
        float f;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String a0;
        String K;
        boolean z7;
        String a02;
        ok5 ok5Var;
        int i;
        xj xjVar = this.t;
        tt0 tt0Var = this.k;
        xj xjVar2 = xj.b;
        if (tt0Var != null && xjVar == xjVar2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            g1bVar = null;
        } else {
            g1bVar = (g1b) this.r.get(xjVar);
        }
        TextView textView = this.j;
        ViewPropertyAnimator animate = textView.animate();
        if (g1bVar == null && !z2) {
            f = 0.25f;
        } else {
            f = 1.0f;
        }
        animate.alpha(f).start();
        if (g1bVar == null && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        textView.setEnabled(z3);
        TextView textView2 = this.m;
        if (g1bVar == null && !z2) {
            z4 = false;
        } else {
            z4 = true;
        }
        textView2.setEnabled(z4);
        gf0 gf0Var = this.l;
        if (this.k != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (gf0Var.n != z5) {
            gf0Var.n = z5;
            gf0Var.b();
        }
        gf0 gf0Var2 = this.l;
        if (gf0Var2.e != xjVar) {
            gf0Var2.e = xjVar;
            gf0Var2.b();
        }
        cm5 cm5Var = this.i;
        if (cm5Var != null) {
            if (xjVar == xjVar2) {
                i = 1;
            } else {
                i = 0;
            }
            cm5Var.a(i, z);
        }
        if (xjVar == xjVar2 && (ok5Var = this.u) != null && ok5Var.W) {
            ok5Var.f(true);
        }
        gf0 gf0Var3 = this.l;
        xj xjVar3 = xj.a;
        if (gf0Var3 != null) {
            if (xjVar == xjVar3) {
                gf0Var3.setOnClickListener(new dya(this, (byte) 3));
            } else {
                gf0Var3.setOnClickListener(new w10((byte) 1));
            }
        }
        k11 k11Var = this.o;
        if (k11Var != null) {
            k11Var.a(false);
            this.o = null;
        }
        int i2 = this.c;
        String str = this.e;
        long j = this.d;
        if (z2) {
            String d = this.a.getResellAmount(xjVar2).d();
            if (j == nic.h(i2).e()) {
                z7 = true;
            } else {
                z7 = false;
            }
            this.m.setText(t6b.V0(ag6.a0(null, null, 2131750233, d), true));
            if (z7) {
                a02 = ag6.a0(null, null, 2131750225, d, str);
            } else {
                a02 = ag6.a0(null, null, 2131750221, d, str, uh3.s(j));
            }
            textView.setText(pl.U2(a02));
        } else if (g1bVar != null) {
            xj xjVar4 = g1bVar.a;
            wj wjVar = g1bVar.c;
            if (j == nic.h(i2).e()) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (xjVar4 == xjVar3) {
                this.m.setText(t6b.T0(ag6.H(',', "Gift2BuyDoPrice2", (int) wjVar.a())));
                if (z6) {
                    K = ag6.K("Gift2BuyPriceSelfText", (int) wjVar.a(), ',', str);
                } else {
                    K = ag6.K("Gift2BuyPriceText", (int) wjVar.a(), ',', str, uh3.s(j));
                }
                textView.setText(pl.U2(K));
            }
            if (xjVar4 == xjVar2) {
                this.m.setText(t6b.V0(ag6.a0(null, null, 2131750233, wjVar.d()), true));
                if (z6) {
                    a0 = ag6.a0(null, null, 2131750225, wjVar.d(), str);
                } else {
                    a0 = ag6.a0(null, null, 2131750221, wjVar.d(), str, uh3.s(j));
                }
                textView.setText(pl.U2(a0));
            }
        } else {
            k11 g = this.h.g(-1, false, false);
            this.o = g;
            g.d();
            if (this.s.add(xjVar)) {
                o4b.u(i2, xjVar).E(this.a, this.d, this.p, this.q, new xx9(this, xjVar, (byte) 12));
            }
        }
    }

    public final void b() {
        qd qdVar = this.h;
        qdVar.Y0 = true;
        qdVar.show();
        this.m = (TextView) qdVar.c(-1);
        this.l = qdVar.a1;
        this.n = qdVar.Z0;
        cm5 cm5Var = this.i;
        if (cm5Var != null && this.k == null) {
            cm5Var.setVisibility(8);
            this.t = xj.a;
        }
        if (this.n != null && this.f && this.k != null) {
            ok5 ok5Var = new ok5(this.b, 3);
            ok5Var.q(true);
            ok5Var.L = Layout.Alignment.ALIGN_NORMAL;
            ok5Var.d = 5000L;
            ok5Var.u(ag6.M0(2131750227, null));
            ok5Var.w();
            this.u = ok5Var;
            ok5Var.setPadding(pl.M(7.33f), 0, pl.M(7.33f), 0);
            this.n.addView(this.u, j0f.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
