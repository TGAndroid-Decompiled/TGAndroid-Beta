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
public final class scb {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final z6c g;
    public final ef h;
    public final gu5 i;
    public final TextView j;
    public qv0 k;
    public dh0 l;
    public TextView m;
    public FrameLayout n;
    public j31 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public kl t;
    public ss5 u;

    public scb(Context context, z6c z6cVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, qcb qcbVar, int i, long j, String str, boolean z, vwc vwcVar) {
        TLObject O0;
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        kl klVar = qcbVar.a;
        this.t = klVar;
        hashMap.put(klVar, qcbVar);
        this.g = z6cVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        if (j >= 0) {
            O0 = cq7.w1(i).b2(Long.valueOf(j));
        } else {
            O0 = cq7.w1(i).O0(Long.valueOf(-j));
        }
        LinearLayout j2 = hd9.j(context, 1);
        rcb rcbVar = new rcb(this, context);
        rcbVar.addView(j2, eff.c(-2.0f, -1));
        if (!z2) {
            gu5 gu5Var = new gu5(context, z6cVar);
            this.i = gu5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(uo6.M0(2131750157, null));
            arrayList.add(uo6.M0(2131750156, null));
            gu5Var.b(arrayList, new ci1(this, (byte) 6));
            j2.addView(gu5Var, eff.t(-2, -2, 1, 18, 0, 18, 12));
        } else {
            this.i = null;
            TextView textView = new TextView(context);
            f8c.X(textView, d7c.s6, z6cVar);
            yw2.q(14.0f, 1, 2131750155, textView, null);
            textView.setGravity(17);
            j2.addView(textView, eff.t(-2, -2, 17, 24, 4, 24, 4));
        }
        j2.addView(new ocb(context, tL_starGiftUnique, O0), eff.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        f8c.X(textView2, d7c.d5, z6cVar);
        textView2.setTextSize(1, 16.0f);
        j2.addView(textView2, eff.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            l2c l2cVar = new l2c(context, z6cVar);
            ndb.W0(l2cVar, zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            ndb.W0(l2cVar, zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            ndb.W0(l2cVar, zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                yk0.h();
                l2cVar.g(uo6.M0(2131749251, null), y50.i("~", yk0.f(tL_starGiftUnique.value_currency, yk0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            j2.addView(l2cVar, eff.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, context);
        alertDialog$Builder.n(rcbVar);
        alertDialog$Builder.j("_", new zh(this, context, i, z6cVar, vwcVar));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        boolean z2;
        qcb qcbVar;
        float f;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String a0;
        String K;
        boolean z7;
        String a02;
        ss5 ss5Var;
        int i;
        kl klVar = this.t;
        qv0 qv0Var = this.k;
        kl klVar2 = kl.b;
        if (qv0Var != null && klVar == klVar2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            qcbVar = null;
        } else {
            qcbVar = (qcb) this.r.get(klVar);
        }
        TextView textView = this.j;
        ViewPropertyAnimator animate = textView.animate();
        if (qcbVar == null && !z2) {
            f = 0.25f;
        } else {
            f = 1.0f;
        }
        animate.alpha(f).start();
        if (qcbVar == null && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        textView.setEnabled(z3);
        TextView textView2 = this.m;
        if (qcbVar == null && !z2) {
            z4 = false;
        } else {
            z4 = true;
        }
        textView2.setEnabled(z4);
        dh0 dh0Var = this.l;
        if (this.k != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (dh0Var.n != z5) {
            dh0Var.n = z5;
            dh0Var.b();
        }
        dh0 dh0Var2 = this.l;
        if (dh0Var2.e != klVar) {
            dh0Var2.e = klVar;
            dh0Var2.b();
        }
        gu5 gu5Var = this.i;
        if (gu5Var != null) {
            if (klVar == klVar2) {
                i = 1;
            } else {
                i = 0;
            }
            gu5Var.a(i, z);
        }
        if (klVar == klVar2 && (ss5Var = this.u) != null && ss5Var.c0) {
            ss5Var.f(true);
        }
        dh0 dh0Var3 = this.l;
        kl klVar3 = kl.a;
        if (dh0Var3 != null) {
            if (klVar == klVar3) {
                dh0Var3.setOnClickListener(new usa(this, (byte) 11));
            } else {
                dh0Var3.setOnClickListener(new q30((byte) 1));
            }
        }
        j31 j31Var = this.o;
        if (j31Var != null) {
            j31Var.a(false);
            this.o = null;
        }
        int i2 = this.c;
        String str = this.e;
        long j = this.d;
        if (z2) {
            String d = this.a.getResellAmount(klVar2).d();
            if (j == yuc.h(i2).e()) {
                z7 = true;
            } else {
                z7 = false;
            }
            this.m.setText(eib.d1(uo6.a0(null, null, 2131750160, d), true));
            if (z7) {
                a02 = uo6.a0(null, null, 2131750152, d, str);
            } else {
                a02 = uo6.a0(null, null, 2131750148, d, str, im3.s(j));
            }
            textView.setText(cn.W2(a02));
        } else if (qcbVar != null) {
            kl klVar4 = qcbVar.a;
            jl jlVar = qcbVar.c;
            if (j == yuc.h(i2).e()) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (klVar4 == klVar3) {
                this.m.setText(eib.b1(uo6.H(',', "Gift2BuyDoPrice2", (int) jlVar.a())));
                if (z6) {
                    K = uo6.K("Gift2BuyPriceSelfText", (int) jlVar.a(), ',', str);
                } else {
                    K = uo6.K("Gift2BuyPriceText", (int) jlVar.a(), ',', str, im3.s(j));
                }
                textView.setText(cn.W2(K));
            }
            if (klVar4 == klVar2) {
                this.m.setText(eib.d1(uo6.a0(null, null, 2131750160, jlVar.d()), true));
                if (z6) {
                    a0 = uo6.a0(null, null, 2131750152, jlVar.d(), str);
                } else {
                    a0 = uo6.a0(null, null, 2131750148, jlVar.d(), str, im3.s(j));
                }
                textView.setText(cn.W2(a0));
            }
        } else {
            j31 h = this.h.h(-1, false, false);
            this.o = h;
            h.d();
            if (this.s.add(klVar)) {
                zfb.u(i2, klVar).E(this.a, this.d, this.p, this.q, new ut9(this, klVar, (byte) 20));
            }
        }
    }

    public final void b() {
        ef efVar = this.h;
        efVar.Y0 = true;
        efVar.show();
        this.m = (TextView) efVar.d(-1);
        this.l = efVar.a1;
        this.n = efVar.Z0;
        gu5 gu5Var = this.i;
        if (gu5Var != null && this.k == null) {
            gu5Var.setVisibility(8);
            this.t = kl.a;
        }
        if (this.n != null && this.f && this.k != null) {
            ss5 ss5Var = new ss5(this.b, 3);
            ss5Var.r(true);
            ss5Var.O = Layout.Alignment.ALIGN_NORMAL;
            ss5Var.d = 5000L;
            ss5Var.v(uo6.M0(2131750154, null));
            ss5Var.y();
            this.u = ss5Var;
            ss5Var.setPadding(cn.M(7.33f), 0, cn.M(7.33f), 0);
            this.n.addView(this.u, eff.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
