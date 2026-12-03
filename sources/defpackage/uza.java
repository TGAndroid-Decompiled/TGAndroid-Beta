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
public final class uza {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final rtb g;
    public final pd h;
    public final tl5 i;
    public final TextView j;
    public st0 k;
    public ff0 l;
    public TextView m;
    public FrameLayout n;
    public j11 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public wj t;
    public ek5 u;

    public uza(Context context, rtb rtbVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, sza szaVar, int i, long j, String str, boolean z, iic iicVar) {
        TLObject M0;
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        wj wjVar = szaVar.a;
        this.t = wjVar;
        hashMap.put(wjVar, szaVar);
        this.g = rtbVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        if (j >= 0) {
            M0 = yg7.s1(i).X1(Long.valueOf(j));
        } else {
            M0 = yg7.s1(i).M0(Long.valueOf(-j));
        }
        LinearLayout j2 = cn9.j(context, 1);
        tza tzaVar = new tza(this, context);
        tzaVar.addView(j2, sye.c(-2.0f, -1));
        if (!z2) {
            tl5 tl5Var = new tl5(context, rtbVar);
            this.i = tl5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(of6.M0(2131750230, null));
            arrayList.add(of6.M0(2131750229, null));
            tl5Var.b(arrayList, new ag1(this, (byte) 6));
            j2.addView(tl5Var, sye.t(-2, -2, 1, 18, 0, 18, 12));
        } else {
            this.i = null;
            TextView textView = new TextView(context);
            uub.X(textView, wtb.y6, rtbVar);
            wt2.r(14.0f, 1, 2131750228, textView, null);
            textView.setGravity(17);
            j2.addView(textView, sye.t(-2, -2, 17, 24, 4, 24, 4));
        }
        j2.addView(new qza(context, tL_starGiftUnique, M0), sye.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        uub.X(textView2, wtb.j5, rtbVar);
        textView2.setTextSize(1, 16.0f);
        j2.addView(textView2, sye.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            dpb dpbVar = new dpb(context, rtbVar);
            p0b.U0(dpbVar, b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            p0b.U0(dpbVar, b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            p0b.U0(dpbVar, b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                aj0.h();
                dpbVar.g(of6.M0(2131749354, null), z00.i("~", aj0.f(tL_starGiftUnique.value_currency, aj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            j2.addView(dpbVar, sye.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, rtbVar, context);
        alertDialog$Builder.n(tzaVar);
        alertDialog$Builder.j("_", new lg(this, context, i, rtbVar, iicVar));
        alertDialog$Builder.g(of6.M0(2131752562, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        boolean z2;
        sza szaVar;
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
        ek5 ek5Var;
        int i;
        wj wjVar = this.t;
        st0 st0Var = this.k;
        wj wjVar2 = wj.b;
        if (st0Var != null && wjVar == wjVar2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            szaVar = null;
        } else {
            szaVar = (sza) this.r.get(wjVar);
        }
        TextView textView = this.j;
        ViewPropertyAnimator animate = textView.animate();
        if (szaVar == null && !z2) {
            f = 0.25f;
        } else {
            f = 1.0f;
        }
        animate.alpha(f).start();
        if (szaVar == null && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        textView.setEnabled(z3);
        TextView textView2 = this.m;
        if (szaVar == null && !z2) {
            z4 = false;
        } else {
            z4 = true;
        }
        textView2.setEnabled(z4);
        ff0 ff0Var = this.l;
        if (this.k != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (ff0Var.n != z5) {
            ff0Var.n = z5;
            ff0Var.b();
        }
        ff0 ff0Var2 = this.l;
        if (ff0Var2.e != wjVar) {
            ff0Var2.e = wjVar;
            ff0Var2.b();
        }
        tl5 tl5Var = this.i;
        if (tl5Var != null) {
            if (wjVar == wjVar2) {
                i = 1;
            } else {
                i = 0;
            }
            tl5Var.a(i, z);
        }
        if (wjVar == wjVar2 && (ek5Var = this.u) != null && ek5Var.W) {
            ek5Var.f(true);
        }
        ff0 ff0Var3 = this.l;
        wj wjVar3 = wj.a;
        if (ff0Var3 != null) {
            if (wjVar == wjVar3) {
                ff0Var3.setOnClickListener(new fya(this, (byte) 2));
            } else {
                ff0Var3.setOnClickListener(new v10((byte) 1));
            }
        }
        j11 j11Var = this.o;
        if (j11Var != null) {
            j11Var.a(false);
            this.o = null;
        }
        int i2 = this.c;
        String str = this.e;
        long j = this.d;
        if (z2) {
            String d = this.a.getResellAmount(wjVar2).d();
            if (j == xgc.h(i2).e()) {
                z8 = true;
            } else {
                z8 = false;
            }
            this.m.setText(e5b.V0(of6.a0(null, null, 2131750233, d), true));
            if (z8) {
                a02 = of6.a0(null, null, 2131750225, d, str);
            } else {
                a02 = of6.a0(null, null, 2131750221, d, str, uh3.s(j));
            }
            textView.setText(ol.T2(a02));
        } else if (szaVar != null) {
            wj wjVar4 = szaVar.a;
            vj vjVar = szaVar.c;
            if (j == xgc.h(i2).e()) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (wjVar4 == wjVar3) {
                boolean z9 = z6;
                this.m.setText(e5b.T0(of6.H(',', "Gift2BuyDoPrice2", (int) vjVar.a())));
                z7 = z9;
                if (z9) {
                    K = of6.K("Gift2BuyPriceSelfText", (int) vjVar.a(), ',', str);
                } else {
                    K = of6.K("Gift2BuyPriceText", (int) vjVar.a(), ',', str, uh3.s(j));
                }
                textView.setText(ol.T2(K));
            } else {
                z7 = z6;
            }
            if (wjVar4 == wjVar2) {
                this.m.setText(e5b.V0(of6.a0(null, null, 2131750233, vjVar.d()), true));
                if (z7) {
                    a0 = of6.a0(null, null, 2131750225, vjVar.d(), str);
                } else {
                    a0 = of6.a0(null, null, 2131750221, vjVar.d(), str, uh3.s(j));
                }
                textView.setText(ol.T2(a0));
            }
        } else {
            j11 g = this.h.g(-1, false, false);
            this.o = g;
            g.d();
            if (this.s.add(wjVar)) {
                b3b.u(i2, wjVar).E(this.a, this.d, this.p, this.q, new ow9(this, wjVar, (byte) 12));
            }
        }
    }

    public final void b() {
        pd pdVar = this.h;
        pdVar.Y0 = true;
        pdVar.show();
        this.m = (TextView) pdVar.c(-1);
        this.l = pdVar.a1;
        this.n = pdVar.Z0;
        tl5 tl5Var = this.i;
        if (tl5Var != null && this.k == null) {
            tl5Var.setVisibility(8);
            this.t = wj.a;
        }
        if (this.n != null && this.f && this.k != null) {
            ek5 ek5Var = new ek5(this.b, 3);
            ek5Var.q(true);
            ek5Var.L = Layout.Alignment.ALIGN_NORMAL;
            ek5Var.d = 5000L;
            ek5Var.u(of6.M0(2131750227, null));
            ek5Var.w();
            this.u = ek5Var;
            ek5Var.setPadding(ol.M(7.33f), 0, ol.M(7.33f), 0);
            this.n.addView(this.u, sye.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
