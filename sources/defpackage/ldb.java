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
public final class ldb {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final krd g;
    public final df h;
    public final bu5 i;
    public final TextView j;
    public mv0 k;
    public ah0 l;
    public TextView m;
    public FrameLayout n;
    public f31 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public il t;
    public ns5 u;

    public ldb(Context context, krd krdVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, jdb jdbVar, int i, long j, String str, boolean z, jhe jheVar) {
        TLObject O0;
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        il ilVar = jdbVar.a;
        this.t = ilVar;
        hashMap.put(ilVar, jdbVar);
        this.g = krdVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        if (j >= 0) {
            O0 = kq7.w1(i).b2(Long.valueOf(j));
        } else {
            O0 = kq7.w1(i).O0(Long.valueOf(-j));
        }
        LinearLayout j2 = de9.j(context, 1);
        kdb kdbVar = new kdb(this, context);
        kdbVar.addView(j2, tzg.c(-2.0f, -1));
        if (!z2) {
            bu5 bu5Var = new bu5(context, krdVar);
            this.i = bu5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(qo6.M0(2131750157, null));
            arrayList.add(qo6.M0(2131750156, null));
            bu5Var.b(arrayList, new yh1(this, (byte) 6));
            j2.addView(bu5Var, tzg.t(-2, -2, 1, 18, 0, 18, 12));
        } else {
            this.i = null;
            TextView textView = new TextView(context);
            qsd.X(textView, ord.s6, krdVar);
            sw2.q(14.0f, 1, 2131750155, textView, null);
            textView.setGravity(17);
            j2.addView(textView, tzg.t(-2, -2, 17, 24, 4, 24, 4));
        }
        j2.addView(new hdb(context, tL_starGiftUnique, O0), tzg.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        qsd.X(textView2, ord.d5, krdVar);
        textView2.setTextSize(1, 16.0f);
        j2.addView(textView2, tzg.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            wmd wmdVar = new wmd(context, krdVar);
            geb.W0(wmdVar, sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            geb.W0(wmdVar, sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            geb.W0(wmdVar, sgb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                vk0.h();
                wmdVar.g(qo6.M0(2131749251, null), w50.i("~", vk0.f(tL_starGiftUnique.value_currency, vk0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            j2.addView(wmdVar, tzg.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, krdVar, context);
        alertDialog$Builder.n(kdbVar);
        alertDialog$Builder.j("_", new yh(this, context, i, krdVar, jheVar));
        alertDialog$Builder.g(qo6.M0(2131752532, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        boolean z2;
        jdb jdbVar;
        float f;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String a0;
        String K;
        boolean z7;
        String a02;
        ns5 ns5Var;
        int i;
        il ilVar = this.t;
        mv0 mv0Var = this.k;
        il ilVar2 = il.b;
        if (mv0Var != null && ilVar == ilVar2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            jdbVar = null;
        } else {
            jdbVar = (jdb) this.r.get(ilVar);
        }
        TextView textView = this.j;
        ViewPropertyAnimator animate = textView.animate();
        if (jdbVar == null && !z2) {
            f = 0.25f;
        } else {
            f = 1.0f;
        }
        animate.alpha(f).start();
        if (jdbVar == null && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        textView.setEnabled(z3);
        TextView textView2 = this.m;
        if (jdbVar == null && !z2) {
            z4 = false;
        } else {
            z4 = true;
        }
        textView2.setEnabled(z4);
        ah0 ah0Var = this.l;
        if (this.k != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (ah0Var.n != z5) {
            ah0Var.n = z5;
            ah0Var.b();
        }
        ah0 ah0Var2 = this.l;
        if (ah0Var2.e != ilVar) {
            ah0Var2.e = ilVar;
            ah0Var2.b();
        }
        bu5 bu5Var = this.i;
        if (bu5Var != null) {
            if (ilVar == ilVar2) {
                i = 1;
            } else {
                i = 0;
            }
            bu5Var.a(i, z);
        }
        if (ilVar == ilVar2 && (ns5Var = this.u) != null && ns5Var.c0) {
            ns5Var.f(true);
        }
        ah0 ah0Var3 = this.l;
        il ilVar3 = il.a;
        if (ah0Var3 != null) {
            if (ilVar == ilVar3) {
                ah0Var3.setOnClickListener(new nta(this, (byte) 11));
            } else {
                ah0Var3.setOnClickListener(new o30((byte) 1));
            }
        }
        f31 f31Var = this.o;
        if (f31Var != null) {
            f31Var.a(false);
            this.o = null;
        }
        int i2 = this.c;
        String str = this.e;
        long j = this.d;
        if (z2) {
            String d = this.a.getResellAmount(ilVar2).d();
            if (j == mfe.h(i2).e()) {
                z7 = true;
            } else {
                z7 = false;
            }
            this.m.setText(wib.d1(qo6.a0(null, null, 2131750160, d), true));
            if (z7) {
                a02 = qo6.a0(null, null, 2131750152, d, str);
            } else {
                a02 = qo6.a0(null, null, 2131750148, d, str, dm3.s(j));
            }
            textView.setText(an.X2(a02));
        } else if (jdbVar != null) {
            il ilVar4 = jdbVar.a;
            hl hlVar = jdbVar.c;
            if (j == mfe.h(i2).e()) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (ilVar4 == ilVar3) {
                this.m.setText(wib.b1(qo6.H(',', "Gift2BuyDoPrice2", (int) hlVar.a())));
                if (z6) {
                    K = qo6.K("Gift2BuyPriceSelfText", (int) hlVar.a(), ',', str);
                } else {
                    K = qo6.K("Gift2BuyPriceText", (int) hlVar.a(), ',', str, dm3.s(j));
                }
                textView.setText(an.X2(K));
            }
            if (ilVar4 == ilVar2) {
                this.m.setText(wib.d1(qo6.a0(null, null, 2131750160, hlVar.d()), true));
                if (z6) {
                    a0 = qo6.a0(null, null, 2131750152, hlVar.d(), str);
                } else {
                    a0 = qo6.a0(null, null, 2131750148, hlVar.d(), str, dm3.s(j));
                }
                textView.setText(an.X2(a0));
            }
        } else {
            f31 h = this.h.h(-1, false, false);
            this.o = h;
            h.d();
            if (this.s.add(ilVar)) {
                sgb.u(i2, ilVar).E(this.a, this.d, this.p, this.q, new pu9(this, ilVar, (byte) 20));
            }
        }
    }

    public final void b() {
        df dfVar = this.h;
        dfVar.Y0 = true;
        dfVar.show();
        this.m = (TextView) dfVar.d(-1);
        this.l = dfVar.a1;
        this.n = dfVar.Z0;
        bu5 bu5Var = this.i;
        if (bu5Var != null && this.k == null) {
            bu5Var.setVisibility(8);
            this.t = il.a;
        }
        if (this.n != null && this.f && this.k != null) {
            ns5 ns5Var = new ns5(this.b, 3);
            ns5Var.r(true);
            ns5Var.O = Layout.Alignment.ALIGN_NORMAL;
            ns5Var.d = 5000L;
            ns5Var.v(qo6.M0(2131750154, null));
            ns5Var.y();
            this.u = ns5Var;
            ns5Var.setPadding(an.M(7.33f), 0, an.M(7.33f), 0);
            this.n.addView(this.u, tzg.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
