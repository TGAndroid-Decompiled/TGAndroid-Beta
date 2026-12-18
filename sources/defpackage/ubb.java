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
public final class ubb {
    public final TL_stars.TL_starGiftUnique a;
    public final Context b;
    public final int c;
    public final long d;
    public final String e;
    public final boolean f;
    public final f6c g;
    public final ee h;
    public final dt5 i;
    public final TextView j;
    public ru0 k;
    public cg0 l;
    public TextView m;
    public FrameLayout n;
    public k21 o;
    public TLRPC.TL_textWithEntities p;
    public boolean q = true;
    public final HashMap r;
    public final HashSet s;
    public kk t;
    public pr5 u;

    public ubb(Context context, f6c f6cVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, sbb sbbVar, int i, long j, String str, boolean z, rvc rvcVar) {
        TLObject M0;
        HashMap hashMap = new HashMap();
        this.r = hashMap;
        this.s = new HashSet();
        this.b = context;
        this.a = tL_starGiftUnique;
        this.d = j;
        this.c = i;
        kk kkVar = sbbVar.a;
        this.t = kkVar;
        hashMap.put(kkVar, sbbVar);
        this.g = f6cVar;
        this.e = str;
        boolean z2 = tL_starGiftUnique.resale_ton_only;
        this.f = !z2;
        if (j >= 0) {
            M0 = ep7.s1(i).X1(Long.valueOf(j));
        } else {
            M0 = ep7.s1(i).M0(Long.valueOf(-j));
        }
        LinearLayout k = le9.k(context, 1);
        tbb tbbVar = new tbb(this, context);
        tbbVar.addView(k, zdf.c(-2.0f, -1));
        if (!z2) {
            dt5 dt5Var = new dt5(context, f6cVar);
            this.i = dt5Var;
            ArrayList arrayList = new ArrayList();
            arrayList.add(on6.M0(2131750204, null));
            arrayList.add(on6.M0(2131750203, null));
            dt5Var.b(arrayList, new gh1(this, (byte) 6));
            k.addView(dt5Var, zdf.t(-2, -2, 1, 18, 0, 18, 12));
        } else {
            this.i = null;
            TextView textView = new TextView(context);
            m7c.X(textView, j6c.s6, f6cVar);
            xv2.q(14.0f, 1, 2131750202, textView, null);
            textView.setGravity(17);
            k.addView(textView, zdf.t(-2, -2, 17, 24, 4, 24, 4));
        }
        k.addView(new qbb(context, tL_starGiftUnique, M0), zdf.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView2 = new TextView(context);
        this.j = textView2;
        m7c.X(textView2, j6c.d5, f6cVar);
        textView2.setTextSize(1, 16.0f);
        k.addView(textView2, zdf.t(-1, -2, 48, 24, 4, 24, 4));
        if (z) {
            q1c q1cVar = new q1c(context, f6cVar);
            pcb.U0(q1cVar, afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeModel.class));
            pcb.U0(q1cVar, afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class));
            pcb.U0(q1cVar, afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class));
            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                yj0.h();
                q1cVar.g(on6.M0(2131749294, null), y40.i("~", yj0.f(tL_starGiftUnique.value_currency, yj0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, true)), null, null);
            }
            k.addView(q1cVar, zdf.t(-1, -2, 48, 23, 16, 23, 4));
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        alertDialog$Builder.n(tbbVar);
        alertDialog$Builder.j("_", new zg(this, context, i, f6cVar, rvcVar));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        this.h = alertDialog$Builder.a;
    }

    public final void a(boolean z) {
        boolean z2;
        sbb sbbVar;
        float f;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String a0;
        String K;
        boolean z7;
        String a02;
        pr5 pr5Var;
        int i;
        kk kkVar = this.t;
        ru0 ru0Var = this.k;
        kk kkVar2 = kk.b;
        if (ru0Var != null && kkVar == kkVar2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            sbbVar = null;
        } else {
            sbbVar = (sbb) this.r.get(kkVar);
        }
        TextView textView = this.j;
        ViewPropertyAnimator animate = textView.animate();
        if (sbbVar == null && !z2) {
            f = 0.25f;
        } else {
            f = 1.0f;
        }
        animate.alpha(f).start();
        if (sbbVar == null && !z2) {
            z3 = false;
        } else {
            z3 = true;
        }
        textView.setEnabled(z3);
        TextView textView2 = this.m;
        if (sbbVar == null && !z2) {
            z4 = false;
        } else {
            z4 = true;
        }
        textView2.setEnabled(z4);
        cg0 cg0Var = this.l;
        if (this.k != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (cg0Var.n != z5) {
            cg0Var.n = z5;
            cg0Var.b();
        }
        cg0 cg0Var2 = this.l;
        if (cg0Var2.e != kkVar) {
            cg0Var2.e = kkVar;
            cg0Var2.b();
        }
        dt5 dt5Var = this.i;
        if (dt5Var != null) {
            if (kkVar == kkVar2) {
                i = 1;
            } else {
                i = 0;
            }
            dt5Var.a(i, z);
        }
        if (kkVar == kkVar2 && (pr5Var = this.u) != null && pr5Var.c0) {
            pr5Var.f(true);
        }
        cg0 cg0Var3 = this.l;
        kk kkVar3 = kk.a;
        if (cg0Var3 != null) {
            if (kkVar == kkVar3) {
                cg0Var3.setOnClickListener(new wya(this, (byte) 8));
            } else {
                cg0Var3.setOnClickListener(new p20((byte) 1));
            }
        }
        k21 k21Var = this.o;
        if (k21Var != null) {
            k21Var.a(false);
            this.o = null;
        }
        int i2 = this.c;
        String str = this.e;
        long j = this.d;
        if (z2) {
            String d = this.a.getResellAmount(kkVar2).d();
            if (j == ztc.h(i2).e()) {
                z7 = true;
            } else {
                z7 = false;
            }
            this.m.setText(fhb.d1(on6.a0(null, null, 2131750207, d), true));
            if (z7) {
                a02 = on6.a0(null, null, 2131750199, d, str);
            } else {
                a02 = on6.a0(null, null, 2131750195, d, str, gl3.s(j));
            }
            textView.setText(cm.V2(a02));
        } else if (sbbVar != null) {
            kk kkVar4 = sbbVar.a;
            jk jkVar = sbbVar.c;
            if (j == ztc.h(i2).e()) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (kkVar4 == kkVar3) {
                this.m.setText(fhb.b1(on6.H(',', "Gift2BuyDoPrice2", (int) jkVar.a())));
                if (z6) {
                    K = on6.K("Gift2BuyPriceSelfText", (int) jkVar.a(), ',', str);
                } else {
                    K = on6.K("Gift2BuyPriceText", (int) jkVar.a(), ',', str, gl3.s(j));
                }
                textView.setText(cm.V2(K));
            }
            if (kkVar4 == kkVar2) {
                this.m.setText(fhb.d1(on6.a0(null, null, 2131750207, jkVar.d()), true));
                if (z6) {
                    a0 = on6.a0(null, null, 2131750199, jkVar.d(), str);
                } else {
                    a0 = on6.a0(null, null, 2131750195, jkVar.d(), str, gl3.s(j));
                }
                textView.setText(cm.V2(a0));
            }
        } else {
            k21 h = this.h.h(-1, false, false);
            this.o = h;
            h.d();
            if (this.s.add(kkVar)) {
                afb.u(i2, kkVar).E(this.a, this.d, this.p, this.q, new tv9(this, kkVar, (byte) 15));
            }
        }
    }

    public final void b() {
        ee eeVar = this.h;
        eeVar.Y0 = true;
        eeVar.show();
        this.m = (TextView) eeVar.d(-1);
        this.l = eeVar.a1;
        this.n = eeVar.Z0;
        dt5 dt5Var = this.i;
        if (dt5Var != null && this.k == null) {
            dt5Var.setVisibility(8);
            this.t = kk.a;
        }
        if (this.n != null && this.f && this.k != null) {
            pr5 pr5Var = new pr5(this.b, 3);
            pr5Var.r(true);
            pr5Var.O = Layout.Alignment.ALIGN_NORMAL;
            pr5Var.d = 5000L;
            pr5Var.v(on6.M0(2131750201, null));
            pr5Var.x();
            this.u = pr5Var;
            pr5Var.setPadding(cm.M(7.33f), 0, cm.M(7.33f), 0);
            this.n.addView(this.u, zdf.d(-2, 100.0f, 48, 0.0f, 26.0f, 0.0f, 0.0f));
        }
        a(false);
    }
}
